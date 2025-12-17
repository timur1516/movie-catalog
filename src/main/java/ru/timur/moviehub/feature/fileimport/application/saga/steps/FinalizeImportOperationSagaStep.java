package ru.timur.moviehub.feature.fileimport.application.saga.steps;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ru.timur.moviehub.feature.fileimport.application.ImportOperationService;
import ru.timur.moviehub.feature.fileimport.application.saga.SagaContext;
import ru.timur.moviehub.feature.fileimport.application.saga.SagaStep;
import ru.timur.moviehub.feature.fileimport.domain.FileResource;
import ru.timur.moviehub.feature.fileimport.domain.ImportOperation;
import ru.timur.moviehub.feature.fileimport.domain.value.ImportOperationStatus;

import java.time.ZonedDateTime;

@Component
@RequiredArgsConstructor
public class FinalizeImportOperationSagaStep implements SagaStep {

    private final ImportOperationService importOperationService;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void execute(SagaContext context) {
        ImportOperation importOperation = context.getImportOperation();
        if (importOperation == null) {
            throw new IllegalStateException("ImportOperation not initialized in saga context");
        }

        if (context.getError() == null) {
            importOperation.setStatus(ImportOperationStatus.SUCCESS);
            importOperation.setImportedCnt(context.getImportedCount());
        } else {
            importOperation.setStatus(ImportOperationStatus.FAILED);
            importOperation.setImportedCnt(null);
            importOperation.setErrorMessage(context.getError().getMessage());
        }
        attachFile(importOperation, context);
        importOperation.setEndDt(ZonedDateTime.now());

        context.setImportOperation(
                importOperationService.saveImportOperation(importOperation)
        );
    }

    @Override
    public void compensate(SagaContext context) {
    }

    private void attachFile(ImportOperation importOperation, SagaContext context) {
        FileResource fileResource = new FileResource();
        fileResource.setFileName(context.getFileName());
        fileResource.setFileExtension(context.getFileExtension());
        fileResource.setFileObjectKey(context.getObjectKey());
        importOperation.setFileResource(fileResource);
    }
}
