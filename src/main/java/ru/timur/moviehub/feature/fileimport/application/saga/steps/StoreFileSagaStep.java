package ru.timur.moviehub.feature.fileimport.application.saga.steps;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ru.timur.moviehub.feature.fileimport.application.ImportOperationService;
import ru.timur.moviehub.feature.fileimport.application.saga.SagaContext;
import ru.timur.moviehub.feature.fileimport.application.saga.SagaStep;
import ru.timur.moviehub.feature.fileimport.domain.FileResource;
import ru.timur.moviehub.shared.storage.FileStorage;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class StoreFileSagaStep implements SagaStep {

    private final FileStorage fileStorage;
    private final ImportOperationService importOperationService;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void execute(SagaContext context) throws Exception {
        String objectKey = UUID.randomUUID() + "_" + context.getFileName();
        fileStorage.save(objectKey, context.getContent());
        context.setObjectKey(objectKey);

        FileResource fileResource = new FileResource();
        fileResource.setFileName(context.getFileName());
        fileResource.setFileExtension(context.getFileExtension());
        fileResource.setFileObjectKey(context.getObjectKey());
        context.getImportOperation().setFileResource(fileResource);
        context.setImportOperation(
                importOperationService.saveImportOperation(context.getImportOperation())
        );
    }

    @Override
    public void compensate(SagaContext context) throws Exception {
        if (context.getObjectKey() == null) return;
        fileStorage.delete(context.getObjectKey());
        if (context.getImportOperation().getFileResource() != null) {
            context.getImportOperation().setFileResource(null);
            context.setImportOperation(
                    importOperationService.saveImportOperation(context.getImportOperation())
            );
        }
    }
}
