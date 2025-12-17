package ru.timur.moviehub.feature.person.domain;

import ru.timur.moviehub.shared.db.PagingAndSortingRepository;

import java.util.Optional;

public interface PersonRepository extends PagingAndSortingRepository<Person, Long> {
    boolean existsByName(String name);

    Optional<Person> findByName(String name);

    boolean existsByNameAndIdNot(String name, Long id);
}
