package ru.timur.moviehub.feature.movie.domain;

import ru.timur.moviehub.shared.db.PagingAndSortingRepository;

public interface MovieRepository extends PagingAndSortingRepository<Movie, Long> {
    boolean existsByNameAndDirectorName(String name, String directorName);

    boolean existsByNameAndDirectorNameAndIdNot(String name, String name1, Long id);
}
