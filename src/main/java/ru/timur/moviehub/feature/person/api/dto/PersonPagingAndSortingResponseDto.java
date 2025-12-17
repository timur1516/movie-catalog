package ru.timur.moviehub.feature.person.api.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonPagingAndSortingResponseDto {
    List<PersonResponseDto> data;
    Long totalRecords;
}
