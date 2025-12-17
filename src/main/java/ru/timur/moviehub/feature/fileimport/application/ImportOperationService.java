package ru.timur.moviehub.feature.fileimport.application;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.timur.moviehub.feature.fileimport.api.dto.FileResponseDto;
import ru.timur.moviehub.feature.fileimport.api.dto.ImportOperationPagingAndSortingBeanParamDto;
import ru.timur.moviehub.feature.fileimport.api.dto.ImportOperationPagingAndSortingResponseDto;
import ru.timur.moviehub.feature.fileimport.domain.ImportOperation;
import ru.timur.moviehub.feature.fileimport.domain.ImportOperationRepository;
import ru.timur.moviehub.feature.fileimport.infrastructure.mapper.ImportOperationMapper;
import ru.timur.moviehub.shared.exception.EntityNotFoundException;
import ru.timur.moviehub.shared.storage.FileStorage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
@RequiredArgsConstructor
public class ImportOperationService {

    private final ImportOperationRepository importOperationRepository;
    private final ImportOperationMapper importOperationMapper;
    private final FileStorage fileStorage;

    public ImportOperation saveImportOperation(ImportOperation importOperation) {
        return importOperationRepository.save(importOperation);
    }

    @Transactional(readOnly = true)
    public FileResponseDto getFile(long id) throws Exception {
        ImportOperation operation = getById(id);

        if (operation.getFileResource() == null)
            throw new EntityNotFoundException(String.format("File for operation with id %d not found", id));

        byte[] content = fileStorage.get(
                operation.getFileResource().getFileObjectKey()
        );
        String fileName = operation.getFileResource().getFileName();

        return new FileResponseDto(content, fileName);
    }

    @Transactional(readOnly = true)
    public ImportOperationPagingAndSortingResponseDto getPagingAndSorting(ImportOperationPagingAndSortingBeanParamDto dto) {
        Map<String, Object> filterBy = getFilterBy(dto);
        List<ImportOperation> data = importOperationRepository.load(
                dto.getFirst(),
                dto.getPageSize(),
                dto.getSortField(),
                dto.getSortOrder(),
                filterBy
        );
        long totalRecords = importOperationRepository.count(filterBy);
        return new ImportOperationPagingAndSortingResponseDto(importOperationMapper.toDto(data), totalRecords);
    }

    private Map<String, Object> getFilterBy(ImportOperationPagingAndSortingBeanParamDto dto) {
        Map<String, Object> filterBy = new HashMap<>();
        if (dto.getIdFilter() != null)
            filterBy.put("id", dto.getIdFilter());
        if (dto.getStatusFilter() != null)
            filterBy.put("status", dto.getStatusFilter());
        return filterBy;
    }

    public ImportOperation getById(long id) {
        return importOperationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Import operation with id " + id + " not found"));
    }
}
