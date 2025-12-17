package ru.timur.moviehub.feature.movie.infrastructure.mapper.coordinates;

import org.mapstruct.Mapper;
import ru.timur.moviehub.feature.movie.api.dto.coordinates.CoordinatesRequestDto;
import ru.timur.moviehub.feature.movie.api.dto.coordinates.CoordinatesResponseDto;
import ru.timur.moviehub.feature.movie.domain.coordinates.Coordinates;
import ru.timur.moviehub.platform.mapper.MapperConfig;

@Mapper(config = MapperConfig.class)
public interface CoordinatesMapper {
    Coordinates toCoordinates(CoordinatesRequestDto dto);

    CoordinatesResponseDto toDto(Coordinates coordinates);
}
