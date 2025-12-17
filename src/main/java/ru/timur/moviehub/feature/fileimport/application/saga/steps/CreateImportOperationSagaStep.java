package ru.timur.moviehub.feature.fileimport.application.saga.steps;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ru.timur.moviehub.feature.fileimport.application.ImportOperationService;
import ru.timur.moviehub.feature.fileimport.application.saga.SagaContext;
import ru.timur.moviehub.feature.fileimport.application.saga.SagaStep;
import ru.timur.moviehub.feature.fileimport.domain.ImportOperation;
import ru.timur.moviehub.feature.fileimport.domain.value.ImportOperationStatus;

import java.time.ZonedDateTime;

@Component
@RequiredArgsConstructor
public class CreateImportOperationSagaStep implements SagaStep {

    private final ImportOperationService importOperationService;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void execute(SagaContext context) {
        ImportOperation importOperation = new ImportOperation();
        importOperation.setStartDt(ZonedDateTime.now());
        importOperation.setStatus(ImportOperationStatus.PENDING);

        context.setImportOperation(
                importOperationService.saveImportOperation(importOperation)
        );
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void compensate(SagaContext context) {
        ImportOperation importOperation = context.getImportOperation();
        if (importOperation == null) {
            return;
        }

        importOperation.setStatus(ImportOperationStatus.FAILED_INTERNAL);
        importOperation.setErrorMessage("Internal server error");
        importOperation.setEndDt(ZonedDateTime.now());

        context.setImportOperation(
                importOperationService.saveImportOperation(importOperation)
        );
    }
}
