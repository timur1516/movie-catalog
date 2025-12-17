package ru.timur.moviehub.platform.web.util;

import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import ru.timur.moviehub.feature.fileimport.api.dto.FileRequestDto;
import ru.timur.moviehub.feature.fileimport.domain.value.FileExtension;
import ru.timur.moviehub.shared.exception.FileImportException;

import java.io.IOException;

@Component
public class MultipartImportFileUtil {

    public FileRequestDto from(@NotNull MultipartFile file) {
        String fileName = getFileName(file);
        FileExtension format = getFormat(fileName);
        byte[] content = getContent(file);

        FileRequestDto dto = new FileRequestDto();
        dto.setFileName(fileName);
        dto.setContent(content);
        dto.setFileExtension(format);

        return dto;
    }

    private byte[] getContent(MultipartFile file) {
        try {
            return file.getBytes(); // читает весь файл в память
        } catch (IOException e) {
            throw new FileImportException("Could not read uploaded file", e);
        }
    }

    private FileExtension getFormat(@NotNull String fileName) {
        int lastDotIndex = fileName.lastIndexOf('.');
        if (lastDotIndex < 0 || lastDotIndex == fileName.length() - 1) {
            throw new FileImportException("File does not have extension: " + fileName);
        }

        String ext = fileName.substring(lastDotIndex + 1).toUpperCase();

        try {
            return FileExtension.valueOf(ext);
        } catch (IllegalArgumentException ex) {
            throw new FileImportException(
                    "Unknown file format: " + fileName + " (extension: " + ext + ")",
                    ex
            );
        }
    }

    private String getFileName(MultipartFile file) {
        // MultipartFile может вернуть null, поэтому страхуемся
        String fileName = file.getOriginalFilename();
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new FileImportException("File name is not provided");
        }
        return fileName.trim();
    }
}
