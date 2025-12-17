package ru.timur.moviehub.feature.fileimport.infrastructure.mapper;

import org.mapstruct.Mapper;
import ru.timur.moviehub.feature.fileimport.api.dto.ImportOperationResponseDto;
import ru.timur.moviehub.feature.fileimport.domain.ImportOperation;
import ru.timur.moviehub.platform.mapper.MapperConfig;

import java.util.List;

@Mapper(config = MapperConfig.class)
public interface ImportOperationMapper {
    ImportOperationResponseDto toDto(ImportOperation importOperation);

    List<ImportOperationResponseDto> toDto(List<ImportOperation> importOperations);
}
