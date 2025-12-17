package ru.timur.moviehub.feature.person.application;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import ru.timur.moviehub.feature.person.api.dto.PersonPagingAndSortingBeanParamDto;
import ru.timur.moviehub.feature.person.api.dto.PersonPagingAndSortingResponseDto;
import ru.timur.moviehub.feature.person.api.dto.PersonRequestDto;
import ru.timur.moviehub.feature.person.domain.Person;
import ru.timur.moviehub.feature.person.domain.PersonRepository;
import ru.timur.moviehub.feature.person.infrastructure.mapper.PersonMapper;
import ru.timur.moviehub.platform.db.exception.annotation.TranslatePersistenceExceptions;
import ru.timur.moviehub.shared.exception.EntityAlreadyExistsException;
import ru.timur.moviehub.shared.exception.EntityNotFoundException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@TranslatePersistenceExceptions
@Transactional
@RequiredArgsConstructor
public class PersonService {

    private final PersonRepository personRepository;
    private final PersonMapper personMapper;

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public Person create(PersonRequestDto dto) {
        Person person = personMapper.toPerson(dto);
        checkCreateUniqueConstraint(person);
        return personRepository.save(person);
    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public Person createOrGetExisting(PersonRequestDto dto) {
        return personRepository.findByName(dto.getName())
                .orElseGet(() -> personRepository.save(personMapper.toPerson(dto)));
    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public void update(long id, PersonRequestDto dto) {
        Person person = getById(id);
        personMapper.toPerson(dto, person);
        checkUpdateUniqueConstraint(person);
        personRepository.save(person);
    }

    private void checkCreateUniqueConstraint(Person person) {
        if (personRepository.existsByName(person.getName())) {
            throw new EntityAlreadyExistsException(
                    "Person with name %s already exists".formatted(person.getName())
            );
        }
    }

    private void checkUpdateUniqueConstraint(Person person) {
        if (personRepository.existsByNameAndIdNot(person.getName(), person.getId())) {
            throw new EntityAlreadyExistsException(
                    "Person with name %s already exists".formatted(person.getName())
            );
        }
    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public void delete(long id) {
        personRepository.delete(getById(id));
    }

    @Transactional(readOnly = true)
    public PersonPagingAndSortingResponseDto getPagingAndSorting(PersonPagingAndSortingBeanParamDto dto) {
        Map<String, Object> filterBy = getFilterBy(dto);

        List<Person> data = personRepository.load(
                dto.getFirst(),
                dto.getPageSize(),
                dto.getSortField(),
                dto.getSortOrder(),
                filterBy
        );

        long totalRecords = personRepository.count(filterBy);
        return new PersonPagingAndSortingResponseDto(personMapper.toDto(data), totalRecords);
    }

    private Map<String, Object> getFilterBy(PersonPagingAndSortingBeanParamDto dto) {
        Map<String, Object> filterBy = new HashMap<>();

        if (dto.getName() != null) {
            filterBy.put("name", dto.getName());
        }
        if (dto.getEyeColor() != null) {
            filterBy.put("eyeColor", dto.getEyeColor());
        }
        if (dto.getHairColor() != null) {
            filterBy.put("hairColor", dto.getHairColor());
        }
        if (dto.getNationality() != null) {
            filterBy.put("nationality", dto.getNationality());
        }

        return filterBy;
    }

    @Transactional(readOnly = true)
    public Person getById(long id) {
        return personRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Person with id %d not found".formatted(id)));
    }
}
