package ru.timur.moviehub.shared.exception;

import org.springframework.http.HttpStatus;
import ru.timur.moviehub.shared.dto.exception.ErrorCode;

public class EntityAlreadyExistsException extends BusinessException {
    public EntityAlreadyExistsException(String message) {
        super(
                HttpStatus.CONFLICT,
                "Entity already exists",
                ErrorCode.ENTITY_ALREADY_EXISTS,
                message
        );
    }

    public EntityAlreadyExistsException(String message, Throwable cause) {
        super(
                HttpStatus.CONFLICT,
                "Entity already exists",
                ErrorCode.ENTITY_ALREADY_EXISTS,
                message,
                cause
        );
    }
}
