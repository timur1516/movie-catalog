package ru.timur.moviehub.feature.movie.infrastructure.db;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Repository;
import ru.timur.moviehub.feature.movie.domain.Movie;
import ru.timur.moviehub.feature.movie.domain.MovieRepository;
import ru.timur.moviehub.platform.db.jpa.JpaPagingAndSortingRepository;

@Repository
public class JpaMovieRepository
        extends JpaPagingAndSortingRepository<Movie, Long>
        implements MovieRepository {

    public JpaMovieRepository() {
        super(Movie.class);
    }

    @Override
    public boolean existsByNameAndDirectorName(String name, String directorName) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Movie> movie = cq.from(Movie.class);

        Predicate predicate = cb.and(
                cb.equal(movie.get("name"), name),
                cb.equal(movie.get("director").get("name"), directorName)
        );

        cq.select(cb.count(movie)).where(predicate);

        Long count = em.createQuery(cq).getSingleResult();
        return count > 0;
    }

    @Override
    public boolean existsByNameAndDirectorNameAndIdNot(String name, String directorName, Long id) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<Movie> movie = cq.from(Movie.class);

        Predicate predicate = cb.and(
                cb.equal(movie.get("name"), name),
                cb.equal(movie.get("director").get("name"), directorName),
                cb.notEqual(movie.get("id"), id)
        );

        cq.select(cb.count(movie)).where(predicate);

        Long count = em.createQuery(cq).getSingleResult();
        return count > 0;
    }
}
