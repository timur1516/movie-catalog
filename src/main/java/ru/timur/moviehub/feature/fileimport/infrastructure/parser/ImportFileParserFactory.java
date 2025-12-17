package ru.timur.moviehub.feature.fileimport.infrastructure.parser;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import ru.timur.moviehub.feature.fileimport.domain.value.FileExtension;
import ru.timur.moviehub.shared.exception.FileImportException;

@ApplicationScoped
public class ImportFileParserFactory {

    @Inject
    private Instance<MovieImportFileParser> parsers;

    public MovieImportFileParser getParser(FileExtension format) {
        return parsers.stream()
                .filter(parser -> parser.supports(format))
                .findFirst()
                .orElseThrow(() -> new FileImportException("Unsupported format: " + format));
    }
}
