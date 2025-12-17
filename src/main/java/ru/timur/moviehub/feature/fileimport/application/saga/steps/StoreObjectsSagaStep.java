package ru.timur.moviehub.feature.fileimport.application.saga.steps;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ru.timur.moviehub.feature.fileimport.application.ImportOperationService;
import ru.timur.moviehub.feature.fileimport.application.saga.SagaContext;
import ru.timur.moviehub.feature.fileimport.application.saga.SagaStep;
import ru.timur.moviehub.feature.fileimport.infrastructure.parser.ImportFileParserFactory;
import ru.timur.moviehub.feature.movie.api.dto.MovieRequestDto;
import ru.timur.moviehub.feature.movie.application.MovieService;
import ru.timur.moviehub.platform.db.exception.annotation.TranslatePersistenceExceptions;
import ru.timur.moviehub.shared.exception.ImportDataValidationException;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

@Component
@RequiredArgsConstructor
public class StoreObjectsSagaStep implements SagaStep {

    private final ImportFileParserFactory importFileParserFactory;
    private final MovieService movieService;
    private final ImportOperationService importOperationService;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW, isolation = Isolation.SERIALIZABLE)
    @TranslatePersistenceExceptions
    public void execute(SagaContext context) {
        List<MovieRequestDto> importDto = importFileParserFactory
                .getParser(context.getFileExtension())
                .parse(new ByteArrayInputStream(context.getContent()));

        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();

        List<ImportDataValidationException.ValidationError> errors =
                IntStream.range(0, importDto.size())
                        .boxed()
                        .flatMap(i -> validator
                                .validate(importDto.get(i))
                                .stream()
                                .map(cv -> new ImportDataValidationException.ValidationError(
                                        i,
                                        importDto.get(i).getClass().getName(),
                                        cv.getPropertyPath().toString(),
                                        cv.getMessage(),
                                        cv.getInvalidValue()
                                ))
                        )
                        .toList();
        factory.close();

        if (!errors.isEmpty())
            throw new ImportDataValidationException(errors);

        List<Long> savedObjects = new ArrayList<>();
        importDto.forEach(m -> {
            Long savedId = movieService.create(m).getId();
            savedObjects.add(savedId);
        });
        context.setImportedCount(importDto.size());
        context.setSavedObjectsIndexes(savedObjects);

        context.getImportOperation().setImportedCnt((long) importDto.size());
        context.setImportOperation(
                importOperationService.saveImportOperation(context.getImportOperation())
        );
    }

    @Override
    public void compensate(SagaContext context) {
        context.getSavedObjectsIndexes().forEach(movieService::delete);
        context.getImportOperation().setImportedCnt(null);
        context.setImportOperation(
                importOperationService.saveImportOperation(context.getImportOperation())
        );
    }
}
