package ru.timur.moviehub.feature.movie.api.dto;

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
public class MoviePagingAndSortingResponseDto {
    List<MovieResponseDto> data;
    Long totalRecords;
}
