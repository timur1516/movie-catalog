package ru.timur.moviehub.feature.movie.api.dto;

import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.timur.moviehub.feature.movie.domain.value.MovieGenre;
import ru.timur.moviehub.feature.movie.domain.value.MpaaRating;
import ru.timur.moviehub.platform.validation.annotation.AllowedValues;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MoviePagingAndSortingBeanParamDto {

    @Min(0)
    private int first = 0;

    private int pageSize = 10;

    @AllowedValues({
            "id", "name", "creationDate", "oscarsCount", "mpaaRating",
            "budget", "totalBoxOffice", "length", "goldenPalmCount",
            "usaBoxOffice", "tagline", "genre"
    })
    private String sortField = "id";

    @AllowedValues({"-1", "1"})
    private int sortOrder = 1;

    private Long id;

    private String name;

    private MovieGenre genre;

    private MpaaRating mpaaRating;

    private String tagline;
}
