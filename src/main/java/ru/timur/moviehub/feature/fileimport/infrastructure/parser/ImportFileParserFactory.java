package ru.timur.moviehub.feature.fileimport.infrastructure.parser;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.timur.moviehub.feature.fileimport.domain.value.FileExtension;
import ru.timur.moviehub.shared.exception.FileImportException;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ImportFileParserFactory {

    private final List<MovieImportFileParser> parsers;

    public MovieImportFileParser getParser(FileExtension format) {
        return parsers.stream()
                .filter(parser -> parser.supports(format))
                .findFirst()
                .orElseThrow(() -> new FileImportException("Unsupported format: " + format));
    }
}
