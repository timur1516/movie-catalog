package ru.timur.moviehub.platform.db.exception.aspect;

import jakarta.persistence.OptimisticLockException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import ru.timur.moviehub.shared.exception.BusinessException;
import ru.timur.moviehub.shared.exception.ConcurrentModificationException;
import ru.timur.moviehub.shared.exception.EntityAlreadyExistsException;
import ru.timur.moviehub.shared.exception.EntityConnectedToAnotherEntityException;

import java.sql.SQLException;

@Aspect
@Component
@Order(Ordered.HIGHEST_PRECEDENCE) // аналог "PLATFORM_BEFORE"
public class PersistenceExceptionAspect {

    @Around("@within(ru.timur.moviehub.platform.db.exception.annotation.TranslatePersistenceExceptions) || " +
            "@annotation(ru.timur.moviehub.platform.db.exception.annotation.TranslatePersistenceExceptions)")
    public Object handle(ProceedingJoinPoint pjp) throws Throwable {
        try {
            return pjp.proceed();
        } catch (Throwable ex) {
            BusinessException be = translateToBusiness(ex);
            if (be != null) {
                throw be;
            }
            throw ex;
        }
    }

    private BusinessException translateToBusiness(Throwable ex) {
        Throwable cause = ex;

        while (cause != null) {

            if (cause instanceof BusinessException be) {
                return be;
            }

            if (cause instanceof OptimisticLockException ole) {
                return new ConcurrentModificationException(
                        "Entity has already been modified by another user",
                        ole
                );
            }

            if (cause instanceof SQLException sql) {
                BusinessException fromSql = mapSqlState(sql, ex);
                if (fromSql != null) {
                    return fromSql;
                }
            }

            cause = cause.getCause();
        }

        return null;
    }

    private BusinessException mapSqlState(SQLException sql, Throwable original) {
        String state = sql.getSQLState();

        if ("23503".equals(state)) {
            return new EntityConnectedToAnotherEntityException(
                    "Operation violates foreign key constraints",
                    original
            );
        }

        if ("23505".equals(state)) {
            return new EntityAlreadyExistsException(
                    "Entity with given unique value already exists",
                    original
            );
        }

        if ("40001".equals(state)) {
            return new ConcurrentModificationException(
                    "Concurrent modification detected (serialization failure)",
                    original
            );
        }

        return null;
    }
}
