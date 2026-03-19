package org.unito.iumtweb.postgresserver.people;

import jakarta.persistence.Tuple;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.unito.iumtweb.postgresserver.Utils;
import org.unito.iumtweb.postgresserver.people.dtos.PersonInfoDTO;
import org.unito.iumtweb.postgresserver.people.dtos.PersonRoleDTO;
import org.unito.iumtweb.postgresserver.people.entities.repos.ActorRepository;
import org.unito.iumtweb.postgresserver.people.entities.repos.CrewRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Represents the service layer to manage people-related entities.
 */
@Service
@RequiredArgsConstructor(onConstructor_ = { @Autowired })
public final class PeopleService {
    /**
     * The repository for performing operations on actor-related data.
     */
    private final ActorRepository actorRepository;

    /**
     * The repository for performing operations on crew-related data.
     */
    private final CrewRepository crewRepository;

    /**
     * Converts a page of movie roles query results into a list of PersonRoleDTO.
     *
     * @param movieRoles the page of movie roles query results
     * @return a list of PersonRoleDTO
     */
    private static List<PersonRoleDTO> getMovieRolesFromQueryResult(Page<Tuple> movieRoles) {

        return movieRoles.stream().map(movie -> new PersonRoleDTO(
                movie.get(0, Integer.class),
                movie.get(1, String.class),
                movie.get(2, Short.class),
                Utils.buildDuration(movie.get(3, Integer.class)),
                movie.get(4, BigDecimal.class),
                movie.get(5, String.class),
                movie.get(6, String.class))).toList();
    }

    /**
     * Retrieves actor information by name.
     *
     * @param name the name of the actor
     * @return an Optional containing PersonInfoDTO if the actor is found, otherwise
     *         an empty Optional
     */
    public Optional<PersonInfoDTO> getActorInfo(String name) {
        Pageable pageable = PageRequest.of(0, 12);
        var movieRoles = actorRepository.findMoviesRolesByName(name, pageable);
        var movieRolesInCrew = crewRepository.findMoviesRolesByName(name, pageable);

        long remainingElementsActor = Utils.getRemainingElementsInPage(movieRoles);
        long remainingElementsCrew = Utils.getRemainingElementsInPage(movieRolesInCrew);

        if (movieRoles.isEmpty() && movieRolesInCrew.isEmpty())
            return Optional.empty();

        return Optional.of(new PersonInfoDTO(
                name,
                getMovieRolesFromQueryResult(movieRoles),
                getMovieRolesFromQueryResult(movieRolesInCrew),
                remainingElementsActor,
                remainingElementsCrew));
    }

    /**
     * Retrieves actor roles by name with pagination.
     *
     * @param name the name of the actor
     * @param page the page number
     * @param size the size of the page
     * @return a PersonInfoDTO containing actor roles
     */
    public PersonInfoDTO getActorRolesByName(String name, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        var movieRoles = actorRepository.findMoviesRolesByName(name, pageable);
        long remainingElementsActor = Utils.getRemainingElementsInPage(movieRoles);

        return new PersonInfoDTO(
                null,
                getMovieRolesFromQueryResult(movieRoles),
                null,
                remainingElementsActor,
                null);
    }

    /**
     * Retrieves crew roles by name with pagination.
     *
     * @param name the name of the crew member
     * @param page the page number
     * @param size the size of the page
     * @return a PersonInfoDTO containing crew roles
     */
    public PersonInfoDTO getCrewRolesByName(String name, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        var movieRoles = crewRepository.findMoviesRolesByName(name, pageable);
        long remainingElementsCrew = Utils.getRemainingElementsInPage(movieRoles);

        return new PersonInfoDTO(
                null,
                null,
                getMovieRolesFromQueryResult(movieRoles),
                null,
                remainingElementsCrew);
    }
}
