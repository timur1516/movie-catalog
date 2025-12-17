package ru.timur.moviehub.feature.fileimport.api;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.timur.moviehub.feature.fileimport.api.dto.FileResponseDto;
import ru.timur.moviehub.feature.fileimport.api.dto.ImportOperationPagingAndSortingBeanParamDto;
import ru.timur.moviehub.feature.fileimport.application.ImportOperationService;

@RestController
@RequestMapping("/imports")
@RequiredArgsConstructor
public class ImportOperationController {

    private final ImportOperationService importOperationService;

    @GetMapping({"", "/"})
    public ResponseEntity<?> getAllImportOperations(
            @Valid @ModelAttribute ImportOperationPagingAndSortingBeanParamDto params
    ) {
        return ResponseEntity.ok(importOperationService.getPagingAndSorting(params));
    }

    @GetMapping(value = "/{id}/file", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public ResponseEntity<byte[]> downloadImportFile(@PathVariable("id") long operationId) throws Exception {
        FileResponseDto dto = importOperationService.getFile(operationId);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + dto.getFileName().replace("\"", "") + "\"")
                .body(dto.getContent());
    }
}
