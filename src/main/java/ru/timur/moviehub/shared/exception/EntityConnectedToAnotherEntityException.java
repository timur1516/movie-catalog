package ru.timur.moviehub.shared.exception;

import jakarta.ws.rs.core.Response;
import ru.timur.moviehub.shared.dto.exception.ErrorCode;

public class EntityConnectedToAnotherEntityException extends BusinessException {
    public EntityConnectedToAnotherEntityException(String message, Throwable cause) {
        super(
                Response.Status.CONFLICT,
                "Entity connected to another entity",
                ErrorCode.ENTITY_CONNECTED,
                message,
                cause
        );
    }
}
