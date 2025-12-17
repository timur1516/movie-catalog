package ru.timur.moviehub.feature.person.api.dto;

import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.timur.moviehub.feature.person.api.dto.location.LocationRequestDto;
import ru.timur.moviehub.feature.person.domain.value.Color;
import ru.timur.moviehub.feature.person.domain.value.Country;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonRequestDto {
    @NotBlank
    private String name;

    @Nullable
    private Color eyeColor;

    @NotNull
    private Color hairColor;

    @NotNull
    @Valid
    private LocationRequestDto location;

    @NotNull
    @Positive
    private Float weight;

    @Nullable
    private Country nationality;
}
