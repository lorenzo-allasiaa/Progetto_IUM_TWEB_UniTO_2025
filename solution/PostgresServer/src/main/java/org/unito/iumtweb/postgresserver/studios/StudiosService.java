package org.unito.iumtweb.postgresserver.studios;

import jakarta.persistence.Tuple;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.unito.iumtweb.postgresserver.Utils;
import org.unito.iumtweb.postgresserver.movies.entities.repos.PosterRepository;
import org.unito.iumtweb.postgresserver.studios.dtos.StudioInfoDTO;
import org.unito.iumtweb.postgresserver.studios.dtos.StudioMovieDTO;
import org.unito.iumtweb.postgresserver.studios.entities.repos.StudioRepository;

import java.math.BigDecimal;
import java.util.Optional;

/**
 * Represents the service layer to manage studios-related entities.
 */
@Service
@RequiredArgsConstructor(onConstructor_ = { @Autowired })
public final class StudiosService {
    /**
     * The repository for performing operations on studio-related data.
     */
    private final StudioRepository studioRepository;

    /**
     * The repository for performing operations on poster-related data.
     */
    private final PosterRepository posterRepository;

    /**
     * Retrieves information about a studio, including its movies.
     *
     * @param studioName the name of the studio
     * @return an Optional containing StudioInfoDTO if the studio exists, otherwise
     *         an empty Optional
     */
    public Optional<StudioInfoDTO> getStudioInfo(String studioName) {
        Page<Tuple> movies = studioRepository.findStudioMoviesByStudioName(studioName, Pageable.ofSize(12));

        if (movies.isEmpty())
            return Optional.empty();

        long remainingElements = Utils.getRemainingElementsInPage(movies);

        return Optional.of(
                new StudioInfoDTO(movies
                        .map(movie -> new StudioMovieDTO(
                                movie.get(0, Integer.class),
                                movie.get(1, String.class),
                                movie.get(2, Short.class),
                                Utils.buildDuration(movie.get(3, Integer.class)),
                                movie.get(4, BigDecimal.class),
                                posterRepository.findPosterImageUrlByMovieId(movie.get(0, Integer.class))))
                        .toList(),
                        remainingElements));
    }

    /**
     * Retrieves a paginated list of movies for a given studio.
     *
     * @param name the name of the studio
     * @param page the page number to retrieve
     * @param size the number of items per page
     * @return a StudioInfoDTO containing the list of movies and the number of
     *         remaining elements
     */
    public StudioInfoDTO getMoviesByStudio(String name, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Tuple> movieInfo = studioRepository.findStudioMoviesByStudioName(name, pageable);

        long remainingElements = Utils.getRemainingElementsInPage(movieInfo);

        return new StudioInfoDTO(movieInfo
                .map(movie -> new StudioMovieDTO(
                        movie.get(0, Integer.class),
                        movie.get(1, String.class),
                        movie.get(2, Short.class),
                        Utils.buildDuration(movie.get(3, Integer.class)),
                        movie.get(4, BigDecimal.class),
                        posterRepository.findPosterImageUrlByMovieId(movie.get(0, Integer.class))))
                .toList(),
                remainingElements);
    }
}
