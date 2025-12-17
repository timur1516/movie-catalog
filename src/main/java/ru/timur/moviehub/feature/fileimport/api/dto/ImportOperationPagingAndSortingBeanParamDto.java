package ru.timur.moviehub.feature.fileimport.api.dto;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.timur.moviehub.feature.fileimport.domain.value.ImportOperationStatus;
import ru.timur.moviehub.platform.validation.annotation.AllowedValues;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ImportOperationPagingAndSortingBeanParamDto {

    @Min(0)
    private int first = 0;

    private int pageSize = 10;

    @AllowedValues({"id", "status", "startDt", "endDt", "importCnt", "errorMessage"})
    private String sortField = "id";

    @AllowedValues({"-1", "1"})
    private int sortOrder = 1;

    private String idFilter;

    private ImportOperationStatus statusFilter;
}