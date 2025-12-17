package ru.timur.moviehub.feature.fileimport.infrastructure.parser.json.raw;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.timur.moviehub.feature.person.domain.value.Color;
import ru.timur.moviehub.feature.person.domain.value.Country;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RawJsonPerson {
    private String name;
    private Color eyeColor;
    private Color hairColor;
    private RawJsonLocation location;
    private Float weight;
    private Country nationality;
}
