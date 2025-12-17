package ru.timur.moviehub.feature.person.infrastructure.mapper.location;

import org.mapstruct.Mapper;
import ru.timur.moviehub.feature.person.api.dto.location.LocationRequestDto;
import ru.timur.moviehub.feature.person.api.dto.location.LocationResponseDto;
import ru.timur.moviehub.feature.person.domain.location.Location;
import ru.timur.moviehub.platform.mapper.MapperConfig;

@Mapper(config = MapperConfig.class)
public interface LocationMapper {
    Location toLocation(LocationRequestDto dto);

    LocationResponseDto toDto(Location location);
}
