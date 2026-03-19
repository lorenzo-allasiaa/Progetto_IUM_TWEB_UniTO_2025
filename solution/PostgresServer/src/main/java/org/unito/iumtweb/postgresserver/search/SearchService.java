package org.unito.iumtweb.postgresserver.search;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.unito.iumtweb.postgresserver.Utils;
import org.unito.iumtweb.postgresserver.people.entities.repos.ActorRepository;
import org.unito.iumtweb.postgresserver.people.entities.repos.CrewRepository;
import org.unito.iumtweb.postgresserver.movies.entities.repos.MovieRepository;
import org.unito.iumtweb.postgresserver.search.dtos.SearchResultsDTO;
import org.unito.iumtweb.postgresserver.search.dtos.SearchResultsMovieDTO;
import org.unito.iumtweb.postgresserver.search.dtos.SearchResultsPersonDTO;
import org.unito.iumtweb.postgresserver.search.dtos.SearchResultsStudiosDTO;
import org.unito.iumtweb.postgresserver.studios.entities.repos.StudioRepository;

import java.util.List;

/**
 * Represents the service layer to manage the search logic.
 */
@Service
@RequiredArgsConstructor(onConstructor_ = { @Autowired })
public final class SearchService {
    /**
     * The repository for performing operations on movie-related data.
     */
    private final MovieRepository movieRepository;

    /**
     * The repository for performing operations on actor-related data.
     */
    private final ActorRepository actorRepository;

    /**
     * The repository for performing operations on crew-related data.
     */
    private final CrewRepository crewRepository;

    /**
     * The repository for performing operations on studio-related data.
     */
    private final StudioRepository studioRepository;

    /**
     * Searches for entities based on the provided query, filter, pagination, and
     * match type.
     *
     * @param query  the search query string
     * @param filter the filter to apply (ALL, MOVIES, PEOPLE, STUDIOS)
     * @param page   the page number for pagination
     * @param size   the size of the page for pagination
     * @param match  the match type ("exact" or other)
     * @return a SearchResultsDTO containing the search results
     */
    public SearchResultsDTO searchEntities(String query, SearchFilter filter, int page, int size, String match) {
        Pageable pageable = PageRequest.of(page, size);

        List<SearchResultsMovieDTO> movies = null;
        List<SearchResultsPersonDTO> people = null;
        List<SearchResultsStudiosDTO> studios = null;

        Long remainingMoviesToQuery = null;
        Long remainingPeopleToQuery = null;
        Long remainingStudiosToQuery = null;

        if (filter == SearchFilter.ALL || filter == SearchFilter.MOVIES) {
            var res = match.equals("exact")
                    ? movieRepository.findMovieExactSearchByName(query, pageable)
                    : movieRepository.findMovieSearchByName(query, pageable);

            remainingMoviesToQuery = Utils.getRemainingElementsInPage(res);

            movies = res
                    .stream()
                    .map(movie -> new SearchResultsMovieDTO(
                            movie.get(0, Integer.class),
                            movie.get(1, String.class),
                            movie.get(2, String.class),
                            movie.get(3, Short.class),
                            Utils.buildDuration(movie.get(4, Integer.class))))
                    .toList();
        }

        if (filter == SearchFilter.ALL || filter == SearchFilter.PEOPLE) {
            var res = match.equals("exact")
                    ? actorRepository.findPeopleExactSearchByName(query, pageable)
                    : actorRepository.findPeopleSearchByName(query, pageable);

            remainingPeopleToQuery = Utils.getRemainingElementsInPage(res);

            people = res
                    .stream()
                    .map(person -> new SearchResultsPersonDTO(
                            person.get(0, String.class),
                            String.join(", ",
                                    crewRepository.findTopRolesByCrewName(
                                            person.get(0, String.class))),
                            person.get(1, Long.class).intValue()))
                    .toList();
        }

        if (filter == SearchFilter.ALL || filter == SearchFilter.STUDIOS) {
            var res = match.equals("exact")
                    ? studioRepository.findStudiosExactSearchByName(query, pageable)
                    : studioRepository.findStudiosSearchByName(query, pageable);

            remainingStudiosToQuery = Utils.getRemainingElementsInPage(res);

            studios = res
                    .stream()
                    .map(studio -> new SearchResultsStudiosDTO(
                            studio.get(0, String.class),
                            studio.get(1, Long.class).intValue()))
                    .toList();
        }

        return new SearchResultsDTO(
                movies,
                people,
                studios,
                remainingMoviesToQuery,
                remainingPeopleToQuery,
                remainingStudiosToQuery);
    }

    /**
     * Retrieves a random movie ID from the repository.
     *
     * @return a random movie ID
     */
    public Integer getRandomMovieId() {
        return movieRepository.findRandomMovieId();
    }

    /**
     * Retrieves a random person name from the repository.
     *
     * @return a random person name
     */
    public String getRandomPersonName() {
        return actorRepository.findRandomPersonName();
    }

    /**
     * Retrieves a random studio name from the repository.
     *
     * @return a random studio name
     */
    public String getRandomStudioName() {
        return studioRepository.findRandomStudioName();
    }
}
