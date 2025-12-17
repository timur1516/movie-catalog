package ru.timur.moviehub.shared.exception;

import org.springframework.http.HttpStatus;
import ru.timur.moviehub.shared.dto.exception.ErrorCode;

public class FileImportException extends BusinessException {
    public FileImportException(String message) {
        super(
                HttpStatus.BAD_REQUEST,
                "File import error",
                ErrorCode.FILE_IMPORT_ERROR,
                message
        );
    }

    public FileImportException(String message, Throwable cause) {
        super(
                HttpStatus.BAD_REQUEST,
                "File import error",
                ErrorCode.FILE_IMPORT_ERROR,
                message,
                cause
        );
    }
}
