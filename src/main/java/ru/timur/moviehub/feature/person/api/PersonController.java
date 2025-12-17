package ru.timur.moviehub.feature.person.api;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import ru.timur.moviehub.feature.person.api.dto.PersonPagingAndSortingBeanParamDto;
import ru.timur.moviehub.feature.person.api.dto.PersonRequestDto;
import ru.timur.moviehub.feature.person.api.dto.PersonResponseDto;
import ru.timur.moviehub.feature.person.application.PersonService;
import ru.timur.moviehub.feature.person.infrastructure.mapper.PersonMapper;
import ru.timur.moviehub.shared.notification.NotificationMessageType;
import ru.timur.moviehub.shared.notification.NotificationService;

import java.net.URI;

@RestController
@RequestMapping("/people")
@RequiredArgsConstructor
public class PersonController {

    private final PersonService service;
    private final NotificationService notificationService;
    private final PersonMapper personMapper;

    @GetMapping({"", "/"})
    public ResponseEntity<?> getAllPeople(@Valid @ModelAttribute PersonPagingAndSortingBeanParamDto dto) {
        return ResponseEntity.ok(service.getPagingAndSorting(dto));
    }

    @PostMapping
    public ResponseEntity<PersonResponseDto> createPerson(@Valid @RequestBody PersonRequestDto dto) {
        PersonResponseDto createdPerson = personMapper.toDto(service.create(dto));

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdPerson.getId())
                .toUri();

        notificationService.notifyAll(NotificationMessageType.PERSON);

        return ResponseEntity.created(location).body(createdPerson);
    }

    @PatchMapping(value = "/{id}")
    public ResponseEntity<Void> updatePerson(@PathVariable long id,
                                             @Valid @RequestBody PersonRequestDto dto) {
        service.update(id, dto);
        notificationService.notifyAll(NotificationMessageType.PERSON);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerson(@PathVariable long id) {
        service.delete(id);
        notificationService.notifyAll(NotificationMessageType.PERSON);
        return ResponseEntity.noContent().build();
    }
}
