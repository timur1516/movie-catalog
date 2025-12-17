package ru.timur.moviehub.shared.exception;

import org.springframework.http.HttpStatus;
import ru.timur.moviehub.shared.dto.exception.ErrorCode;

public class InvalidJsonException extends BusinessException {
    public InvalidJsonException(String message, Throwable cause) {
        super(
                HttpStatus.BAD_REQUEST,
                "Invalid JSON",
                ErrorCode.INVALID_JSON,
                message,
                cause
        );
    }
}
