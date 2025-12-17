package ru.timur.moviehub.feature.fileimport.infrastructure.parser.json;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import ru.timur.moviehub.feature.fileimport.domain.value.FileExtension;
import ru.timur.moviehub.feature.fileimport.infrastructure.parser.MovieImportFileParser;
import ru.timur.moviehub.feature.fileimport.infrastructure.parser.json.mapper.RawJsonMapper;
import ru.timur.moviehub.feature.fileimport.infrastructure.parser.json.raw.RawJsonMovie;
import ru.timur.moviehub.feature.movie.api.dto.MovieRequestDto;
import ru.timur.moviehub.shared.exception.FileImportException;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

@Component
public class JsonMovieImportFileParser implements MovieImportFileParser {

    private final RawJsonMapper rawJsonMapper;
    private final ObjectMapper objectMapper;

    public JsonMovieImportFileParser(RawJsonMapper rawJsonMapper, ObjectMapper objectMapper) {
        this.rawJsonMapper = rawJsonMapper;
        this.objectMapper = objectMapper;
    }

    @Override
    public List<MovieRequestDto> parse(InputStream inputStream) {
        try {
            RawJsonMovie[] arr = objectMapper.readValue(inputStream, RawJsonMovie[].class);
            return rawJsonMapper.toMovieRequestDto(Arrays.asList(arr));
        } catch (JsonProcessingException e) {
            throw new FileImportException("Error while parsing json file", e);
        } catch (IOException e) {
            throw new FileImportException("Error while reading json file", e);
        }
    }

    @Override
    public boolean supports(FileExtension fileExtension) {
        return FileExtension.JSON.equals(fileExtension);
    }
}
