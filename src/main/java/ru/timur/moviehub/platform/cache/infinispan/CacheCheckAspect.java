package ru.timur.moviehub.platform.cache.infinispan;

import jakarta.persistence.EntityManager;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class CacheCheckAspect {

    private final EntityManager em;

    public CacheCheckAspect(EntityManager em) {
        this.em = em;
    }

    private static Class<?> resolveEntityClassFromTarget(Object target) {
        Class<?> cls = target.getClass();
        while (cls != null) {
            try {
                var field = cls.getDeclaredField("entityClass");
                field.setAccessible(true);
                Object val = field.get(target);
                if (val instanceof Class<?> c) {
                    return c;
                }
            } catch (NoSuchFieldException ignored) {
            } catch (IllegalAccessException ignored) {
                break;
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    @Around("@annotation(ru.timur.moviehub.platform.cache.infinispan.CacheLogged) || " +
            "@within(ru.timur.moviehub.platform.cache.infinispan.CacheLogged)")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        CacheLogged ann = resolveAnnotation(pjp);
        if (ann == null) {
            return pjp.proceed();
        }

        Class<?> entityClass = ann.entity() == Object.class
                ? resolveEntityClassFromTarget(pjp.getTarget())
                : ann.entity();

        Object[] args = pjp.getArgs();
        Object id = (args == null || args.length == 0) ? null : args[0];

        if (entityClass == null || id == null) {
            CacheLog.usageSkip(entityClass, pjp, "no-id");
            return pjp.proceed();
        }

        Session session = em.unwrap(Session.class);
        SessionFactory sf = session.getSessionFactory();
        org.hibernate.Cache cache = sf.getCache();

        boolean inL2 = cache.containsEntity(entityClass, id);

        if (inL2) {
            CacheLog.usageHit(entityClass, id, pjp);
        } else {
            CacheLog.usageMiss(entityClass, id, pjp);
        }

        return pjp.proceed();
    }

    private CacheLogged resolveAnnotation(ProceedingJoinPoint pjp) {
        // 1) аннотация на методе интерфейса/прокси (Spring AOP)
        var sig = (org.aspectj.lang.reflect.MethodSignature) pjp.getSignature();
        var method = sig.getMethod();

        CacheLogged ann = AnnotationUtils.findAnnotation(method, CacheLogged.class);
        if (ann != null) return ann;

        // 2) аннотация на "реальном" методе реализации
        try {
            var targetMethod = pjp.getTarget().getClass()
                    .getMethod(method.getName(), method.getParameterTypes());
            ann = AnnotationUtils.findAnnotation(targetMethod, CacheLogged.class);
            if (ann != null) return ann;
        } catch (NoSuchMethodException ignored) {
        }

        // 3) аннотация на классе/родителях
        return AnnotationUtils.findAnnotation(pjp.getTarget().getClass(), CacheLogged.class);
    }
}
