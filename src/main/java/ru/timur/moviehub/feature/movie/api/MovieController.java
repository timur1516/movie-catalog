package ru.timur.moviehub.feature.movie.api;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import ru.timur.moviehub.feature.movie.api.dto.MoviePagingAndSortingBeanParamDto;
import ru.timur.moviehub.feature.movie.api.dto.MovieRequestDto;
import ru.timur.moviehub.feature.movie.api.dto.MovieResponseDto;
import ru.timur.moviehub.feature.movie.application.MovieService;
import ru.timur.moviehub.feature.movie.infrastructure.mapper.MovieMapper;
import ru.timur.moviehub.shared.notification.NotificationMessageType;
import ru.timur.moviehub.shared.notification.NotificationService;

import java.net.URI;

@RestController
@RequestMapping("/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService service;
    private final NotificationService notificationService;
    private final MovieMapper movieMapper;

    @GetMapping({"", "/"})
    public ResponseEntity<?> getAllMovies(@Valid @ModelAttribute MoviePagingAndSortingBeanParamDto dto) {
        return ResponseEntity.ok(service.getPagingAndSorting(dto));
    }

    @PostMapping
    public ResponseEntity<MovieResponseDto> createMovie(@Valid @RequestBody MovieRequestDto dto) {
        MovieResponseDto createdMovie = movieMapper.toDto(service.create(dto));

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdMovie.getId())
                .toUri();

        notificationService.notifyAll(NotificationMessageType.MOVIE);

        return ResponseEntity.created(location).body(createdMovie);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> updateMovie(@PathVariable long id,
                                            @Valid @RequestBody MovieRequestDto dto) {
        service.update(id, dto);
        notificationService.notifyAll(NotificationMessageType.MOVIE);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable long id) {
        service.delete(id);
        notificationService.notifyAll(NotificationMessageType.MOVIE);
        return ResponseEntity.noContent().build();
    }
}
