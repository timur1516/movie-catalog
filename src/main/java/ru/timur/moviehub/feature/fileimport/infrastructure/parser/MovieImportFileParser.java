package ru.timur.moviehub.feature.fileimport.infrastructure.parser;

import ru.timur.moviehub.feature.fileimport.domain.value.FileExtension;
import ru.timur.moviehub.feature.movie.api.dto.MovieRequestDto;

import java.io.InputStream;
import java.util.List;

public interface MovieImportFileParser {
    List<MovieRequestDto> parse(InputStream inputStream);

    boolean supports(FileExtension fileExtension);
}
