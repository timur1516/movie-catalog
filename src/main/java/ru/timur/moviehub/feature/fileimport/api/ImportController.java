package ru.timur.moviehub.feature.fileimport.api;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import ru.timur.moviehub.feature.fileimport.api.dto.FileRequestDto;
import ru.timur.moviehub.feature.fileimport.application.ImportService;
import ru.timur.moviehub.platform.web.util.MultipartImportFileUtil;

@RestController
@RequestMapping("/imports")
public class ImportController {

    private final MultipartImportFileUtil multipartImportFileUtil;
    private final ImportService importService;

    public ImportController(MultipartImportFileUtil multipartImportFileUtil, ImportService importService) {
        this.multipartImportFileUtil = multipartImportFileUtil;
        this.importService = importService;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Void> importMovies(@RequestParam("file") MultipartFile file) throws Exception {
        FileRequestDto requestDto = multipartImportFileUtil.from(file);
        importService.importMovies(requestDto);
        return ResponseEntity.noContent().build(); // 204
    }
}
