package ru.timur.moviehub.shared.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import ru.timur.moviehub.shared.dto.exception.ErrorCode;
import ru.timur.moviehub.shared.dto.exception.ProblemDetail;

import java.util.List;

@Getter
public class ImportDataValidationException extends BusinessException {

    private final List<ValidationError> errors;

    public ImportDataValidationException(List<ValidationError> errors) {
        super(
                HttpStatus.BAD_REQUEST,
                "Import data validation failed",
                ErrorCode.IMPORT_DATA_VALIDATION,
                "Validation failed for " + errors.size() + " field(s)"
        );
        this.errors = List.copyOf(errors);
    }

    @Override
    protected void enrichProblemDetail(ProblemDetail problemDetail) {
        problemDetail.setProperty("errors", errors);
    }

    public record ValidationError(
            long index,
            String objectName,
            String propertyPath,
            String message,
            Object invalidValue
    ) {
    }
}
