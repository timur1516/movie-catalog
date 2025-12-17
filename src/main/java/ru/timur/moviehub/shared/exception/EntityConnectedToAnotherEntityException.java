package ru.timur.moviehub.shared.exception;

import org.springframework.http.HttpStatus;
import ru.timur.moviehub.shared.dto.exception.ErrorCode;

public class EntityConnectedToAnotherEntityException extends BusinessException {
    public EntityConnectedToAnotherEntityException(String message, Throwable cause) {
        super(
                HttpStatus.CONFLICT,
                "Entity connected to another entity",
                ErrorCode.ENTITY_CONNECTED,
                message,
                cause
        );
    }
}
