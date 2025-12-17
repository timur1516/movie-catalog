package ru.timur.moviehub.feature.person.api.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.timur.moviehub.feature.person.api.dto.location.LocationResponseDto;
import ru.timur.moviehub.feature.person.domain.value.Color;
import ru.timur.moviehub.feature.person.domain.value.Country;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonResponseDto {
    private Long id;
    private String name;
    private Color eyeColor;
    private Color hairColor;
    private LocationResponseDto location;
    private Float weight;
    private Country nationality;
}
