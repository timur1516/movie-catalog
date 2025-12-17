package ru.timur.moviehub.platform.cache.infinispan;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class CacheLog {

    public static void usageHit(Class<?> entityClass, Object id, ProceedingJoinPoint pjp) {
        log("HIT", simpleName(entityClass), id, source(pjp));
    }

    public static void usageMiss(Class<?> entityClass, Object id, ProceedingJoinPoint pjp) {
        log("MISS", simpleName(entityClass), id, source(pjp));
    }

    public static void usageSkip(Class<?> entityClass, ProceedingJoinPoint pjp, String reason) {
        log(
                "SKIP",
                entityClass != null ? simpleName(entityClass) : "-",
                "-",
                source(pjp) + " reason=" + reason
        );
    }

    public static void cachePut(String cacheName, Object key) {
        log("PUT", entityFromCacheName(cacheName), idFromKey(key), "listener");
    }

    public static void cacheRemove(String cacheName, Object key) {
        log("REMOVE", entityFromCacheName(cacheName), idFromKey(key), "listener");
    }

    public static void cacheUpdate(String cacheName, Object key) {
        log("UPDATE", entityFromCacheName(cacheName), idFromKey(key), "listener");
    }

    public static void cacheVisit(String cacheName, Object key) {
        log("VISIT", entityFromCacheName(cacheName), idFromKey(key), "listener");
    }

    private static void log(String event, Object entity, Object id, Object source) {
        log.info("[L2][{}] entity={} id={} source={}", event, entity, id, source);
    }

    private static String simpleName(Class<?> entityClass) {
        return entityClass == null ? "-" : entityClass.getSimpleName();
    }

    private static String entityFromCacheName(String cacheName) {
        if (cacheName == null) return "-";
        int i = cacheName.lastIndexOf('.');
        return (i >= 0 && i < cacheName.length() - 1) ? cacheName.substring(i + 1) : cacheName;
    }

    private static String idFromKey(Object key) {
        if (key == null) return "-";
        String s = key.toString();
        int idx = s.indexOf('#');
        return (idx >= 0 && idx < s.length() - 1) ? s.substring(idx + 1) : s;
    }

    private static String source(ProceedingJoinPoint pjp) {
        String cls = (pjp.getTarget() != null) ? pjp.getTarget().getClass().getSimpleName() : "?";
        String method = pjp.getSignature().getName();
        return cls + "." + method;
    }
}
