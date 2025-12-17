package ru.timur.moviehub.shared.exception;

import org.springframework.http.HttpStatus;
import ru.timur.moviehub.shared.dto.exception.ErrorCode;

public class ConcurrentModificationException extends BusinessException {
    public ConcurrentModificationException(String message, Throwable cause) {
        super(
                HttpStatus.CONFLICT,
                "Concurrent modification",
                ErrorCode.CONCURRENT_MODIFICATION,
                message,
                cause
        );
    }
}
