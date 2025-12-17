package ru.timur.moviehub.feature.movie.application;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import ru.timur.moviehub.feature.movie.api.dto.MoviePagingAndSortingBeanParamDto;
import ru.timur.moviehub.feature.movie.api.dto.MoviePagingAndSortingResponseDto;
import ru.timur.moviehub.feature.movie.api.dto.MovieRequestDto;
import ru.timur.moviehub.feature.movie.domain.Movie;
import ru.timur.moviehub.feature.movie.domain.MovieRepository;
import ru.timur.moviehub.feature.movie.infrastructure.mapper.MovieMapper;
import ru.timur.moviehub.feature.person.application.PersonService;
import ru.timur.moviehub.platform.db.exception.annotation.TranslatePersistenceExceptions;
import ru.timur.moviehub.shared.exception.EntityAlreadyExistsException;
import ru.timur.moviehub.shared.exception.EntityNotFoundException;

import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@TranslatePersistenceExceptions
@Transactional
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;
    private final PersonService personService;

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public Movie create(MovieRequestDto dto) {
        Movie movie = movieMapper.toMovie(dto);
        setEmbeddedFields(movie, dto);
        movie.setCreationDate(ZonedDateTime.now());
        checkCreateUniqueConstraint(movie);
        return movieRepository.save(movie);
    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public void update(long id, MovieRequestDto dto) {
        Movie movie = getById(id);
        setEmbeddedFields(movie, dto);
        movieMapper.toMovie(dto, movie);
        checkUpdateUniqueConstraint(movie);
        movieRepository.save(movie);
    }

    @Transactional(readOnly = true)
    public Movie getById(long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Movie with id " + id + " not found"));
    }

    private void setEmbeddedFields(Movie movie, MovieRequestDto dto) {
        movie.setDirector(dto.getDirectorReference().isNew()
                ? personService.createOrGetExisting(dto.getDirectorReference().getValue())
                : personService.getById(dto.getDirectorReference().getId())
        );

        if (!dto.getOperatorReference().isEmpty()) {
            movie.setOperator(dto.getOperatorReference().isNew()
                    ? personService.createOrGetExisting(dto.getOperatorReference().getValue())
                    : personService.getById(dto.getOperatorReference().getId())
            );
        } else {
            movie.setOperator(null);
        }

        if (!dto.getScreenwriterReference().isEmpty()) {
            movie.setScreenwriter(dto.getScreenwriterReference().isNew()
                    ? personService.createOrGetExisting(dto.getScreenwriterReference().getValue())
                    : personService.getById(dto.getScreenwriterReference().getId())
            );
        } else {
            movie.setScreenwriter(null);
        }
    }

    private void checkCreateUniqueConstraint(Movie movie) {
        if (movieRepository.existsByNameAndDirectorName(movie.getName(), movie.getDirector().getName())) {
            throw new EntityAlreadyExistsException(
                    "Movie with name '%s' and director '%s' already exists"
                            .formatted(movie.getName(), movie.getDirector().getName())
            );
        }
    }

    private void checkUpdateUniqueConstraint(Movie movie) {
        if (movieRepository.existsByNameAndDirectorNameAndIdNot(
                movie.getName(), movie.getDirector().getName(), movie.getId())
        ) {
            throw new EntityAlreadyExistsException(
                    "Movie with name '%s' and director '%s' already exists"
                            .formatted(movie.getName(), movie.getDirector().getName())
            );
        }
    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public void delete(long id) {
        movieRepository.delete(getById(id));
    }

    @Transactional(readOnly = true)
    public MoviePagingAndSortingResponseDto getPagingAndSorting(MoviePagingAndSortingBeanParamDto dto) {
        Map<String, Object> filterBy = getFilterBy(dto);

        List<Movie> data = movieRepository.load(
                dto.getFirst(),
                dto.getPageSize(),
                dto.getSortField(),
                dto.getSortOrder(),
                filterBy
        );

        long totalRecords = movieRepository.count(filterBy);
        return new MoviePagingAndSortingResponseDto(movieMapper.toDto(data), totalRecords);
    }

    private Map<String, Object> getFilterBy(MoviePagingAndSortingBeanParamDto dto) {
        Map<String, Object> filterBy = new HashMap<>();
        if (dto.getId() != null) filterBy.put("id", dto.getId());
        if (dto.getName() != null) filterBy.put("name", dto.getName());
        if (dto.getGenre() != null) filterBy.put("genre", dto.getGenre());
        if (dto.getMpaaRating() != null) filterBy.put("mpaaRating", dto.getMpaaRating());
        if (dto.getTagline() != null) filterBy.put("tagline", dto.getTagline());
        return filterBy;
    }
}
