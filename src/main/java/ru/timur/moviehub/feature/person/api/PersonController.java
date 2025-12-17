package ru.timur.moviehub.feature.person.api;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import ru.timur.moviehub.feature.person.api.dto.PersonPagingAndSortingBeanParamDto;
import ru.timur.moviehub.feature.person.api.dto.PersonRequestDto;
import ru.timur.moviehub.feature.person.api.dto.PersonResponseDto;
import ru.timur.moviehub.feature.person.application.PersonService;
import ru.timur.moviehub.feature.person.infrastructure.mapper.PersonMapper;
import ru.timur.moviehub.shared.notification.NotificationMessageType;
import ru.timur.moviehub.shared.notification.NotificationService;

import java.net.URI;

@Path("/people")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class PersonController {

    @Inject
    private PersonService service;
    @Inject
    private NotificationService notificationService;
    @Inject
    private PersonMapper personMapper;

    @GET
    public Response getAllPeople(@Valid @BeanParam PersonPagingAndSortingBeanParamDto dto) {
        return Response.ok(service.getPagingAndSorting(dto)).build();
    }

    @POST
    public Response createPerson(@Context UriInfo uriInfo, @Valid PersonRequestDto dto) {
        PersonResponseDto createdPerson = personMapper.toDto(service.create(dto));

        URI location = uriInfo.getAbsolutePathBuilder()
                .path("{id}")
                .resolveTemplate("id", createdPerson.getId())
                .build();
        notificationService.notifyAll(NotificationMessageType.PERSON);
        return Response.created(location).entity(createdPerson).build();
    }

    @PATCH
    @Path("/{id}")
    public Response updatePerson(@PathParam("id") long id, @Valid PersonRequestDto dto) {
        service.update(id, dto);
        notificationService.notifyAll(NotificationMessageType.PERSON);
        return Response.noContent().build();
    }

    @DELETE
    @Path("/{id}")
    public Response deletePerson(@PathParam("id") long id) {
        service.delete(id);
        notificationService.notifyAll(NotificationMessageType.PERSON);
        return Response.noContent().build();
    }
}
