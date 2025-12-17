package ru.timur.moviehub.feature.fileimport.application;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.timur.moviehub.feature.fileimport.api.dto.FileRequestDto;
import ru.timur.moviehub.feature.fileimport.application.saga.SagaContext;
import ru.timur.moviehub.feature.fileimport.application.saga.SagaOrchestrator;
import ru.timur.moviehub.feature.fileimport.application.saga.steps.CreateImportOperationSagaStep;
import ru.timur.moviehub.feature.fileimport.application.saga.steps.FinalizeImportOperationSagaStep;
import ru.timur.moviehub.feature.fileimport.application.saga.steps.StoreFileSagaStep;
import ru.timur.moviehub.feature.fileimport.application.saga.steps.StoreObjectsSagaStep;
import ru.timur.moviehub.shared.notification.NotificationMessageType;
import ru.timur.moviehub.shared.notification.NotificationService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ImportService {

    private final NotificationService notificationService;
    private final SagaOrchestrator sagaOrchestrator;
    private final CreateImportOperationSagaStep createImportOperationSagaStep;
    private final StoreFileSagaStep storeFileSagaStep;
    private final StoreObjectsSagaStep storeObjectsSagaStep;
    private final FinalizeImportOperationSagaStep finalizeImportOperationSagaStep;

    public void importMovies(FileRequestDto requestDto) throws Exception {
        SagaContext context = new SagaContext();
        context.setFileName(requestDto.getFileName());
        context.setFileExtension(requestDto.getFileExtension());
        context.setContent(requestDto.getContent());

        try {
            sagaOrchestrator.executeSaga(
                    List.of(createImportOperationSagaStep,
                            storeFileSagaStep,
                            storeObjectsSagaStep,
                            finalizeImportOperationSagaStep),
                    context
            );
        } finally {
            notificationService.notifyAll(NotificationMessageType.IMPORT_OPERATION);
        }
    }
}
