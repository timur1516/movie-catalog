package ru.timur.moviehub.feature.person.api.dto;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.timur.moviehub.feature.person.domain.value.Color;
import ru.timur.moviehub.feature.person.domain.value.Country;
import ru.timur.moviehub.platform.validation.annotation.AllowedValues;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonPagingAndSortingBeanParamDto {

    @Min(0)
    private int first = 0;

    private int pageSize = 10;

    @AllowedValues({"name", "eyeColor", "hairColor", "weight", "nationality"})
    private String sortField = "name";

    @AllowedValues({"-1", "1"})
    private int sortOrder = 1;

    private String name;

    private Color eyeColor;

    private Color hairColor;

    private Country nationality;
}
