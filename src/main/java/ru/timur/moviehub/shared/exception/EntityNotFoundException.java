package ru.timur.moviehub.shared.exception;

import org.springframework.http.HttpStatus;
import ru.timur.moviehub.shared.dto.exception.ErrorCode;

public class EntityNotFoundException extends BusinessException {
    public EntityNotFoundException(String message) {
        super(
                HttpStatus.NOT_FOUND,
                "Entity not found",
                ErrorCode.NOT_FOUND,
                message
        );
    }
}
