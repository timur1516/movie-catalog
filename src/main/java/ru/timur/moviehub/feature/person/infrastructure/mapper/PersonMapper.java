package ru.timur.moviehub.feature.person.infrastructure.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import ru.timur.moviehub.feature.person.api.dto.PersonRequestDto;
import ru.timur.moviehub.feature.person.api.dto.PersonResponseDto;
import ru.timur.moviehub.feature.person.domain.Person;
import ru.timur.moviehub.platform.mapper.MapperConfig;

import java.util.List;

@Mapper(config = MapperConfig.class)
public interface PersonMapper {
    @Mapping(target = "id", ignore = true)
    Person toPerson(PersonRequestDto dto);

    @Mapping(target = "id", ignore = true)
    void toPerson(PersonRequestDto dto, @MappingTarget Person entity);

    PersonResponseDto toDto(Person person);

    List<PersonResponseDto> toDto(List<Person> persons);
}
