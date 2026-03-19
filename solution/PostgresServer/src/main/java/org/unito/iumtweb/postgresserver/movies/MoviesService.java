package org.unito.iumtweb.postgresserver.movies;

import jakarta.persistence.Tuple;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.Contract;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.unito.iumtweb.postgresserver.Utils;
import org.unito.iumtweb.postgresserver.movies.dtos.*;
import org.unito.iumtweb.postgresserver.movies.entities.repos.*;
import org.unito.iumtweb.postgresserver.people.entities.repos.ActorRepository;
import org.unito.iumtweb.postgresserver.people.entities.repos.CrewRepository;
import org.unito.iumtweb.postgresserver.studios.entities.repos.StudioRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Represents the service layer to manage movies-related entities.
 */
@Service
@RequiredArgsConstructor(onConstructor_ = { @Autowired })
public final class MoviesService {
    /**
     * The repository for performing operations on movie-related data.
     */
    private final MovieRepository movieRepository;

    /**
     * The repository for performing operations on poster-related data.
     */
    private final PosterRepository posterRepository;

    /**
     * The repository for performing operations on actor-related data.
     */
    private final ActorRepository actorRepository;

    /**
     * The repository for performing operations on genre-related data.
     */
    private final GenreRepository genreRepository;

    /**
     * The repository for performing operations on theme-related data.
     */
    private final ThemeRepository themeRepository;

    /**
     * The repository for performing operations on crew-related data.
     */
    private final CrewRepository crewRepository;

    /**
     * The repository for performing operations on studio-related data.
     */
    private final StudioRepository studioRepository;

    /**
     * The repository for performing operations on country-related data.
     */
    private final CountryRepository countryRepository;

    /**
     * The repository for performing operations on language-related data.
     */
    private final LanguageRepository languageRepository;

    /**
     * The repository for performing operations on release-related data.
     */
    private final ReleaseRepository releasesRepository;

    /**
     * Converts a page of actor information tuples to a list of MovieActorInfoDTO
     * objects.
     *
     * @param actorInfo the page of actor information tuples
     * @return a list of MovieActorInfoDTO objects
     */
    private static List<MovieActorInfoDTO> getActorInfoFromQueryResult(Page<Tuple> actorInfo) {
        return actorInfo
                .stream()
                .map(movie -> new MovieActorInfoDTO(
                        movie.get(0, String.class),
                        movie.get(1, String.class)))
                .toList();
    }

    /**
     * Retrieves detailed information about a movie by its ID.
     *
     * @param movieId the ID of the movie
     * @return an Optional containing the MovieInfoDTO if found, otherwise empty
     */
    @Contract(pure = true)
    public Optional<MovieInfoDTO> getMovieInfo(int movieId) {
        var movieInfo = movieRepository.findMovieInfoById(movieId);
        var actorsInfo = actorRepository.findMovieActorInfosByMovieId(movieId, Pageable.ofSize(10));

        return movieInfo.map(info -> new MovieInfoDTO(
                info.get(0, String.class),
                info.get(1, Short.class),
                info.get(2, String.class),
                info.get(3, String.class),
                Utils.buildDuration(info.get(4, Integer.class)),
                info.get(5, BigDecimal.class),
                posterRepository.findPosterImageUrlByMovieId(movieId),
                new MovieActorCollectionInfoDTO(getActorInfoFromQueryResult(actorsInfo),
                        Utils.getRemainingElementsInPage(actorsInfo)),
                genreRepository.findGenreNamesByMovieId(movieId),
                themeRepository.findThemeNamesByMovieId(movieId),
                crewRepository.findDirectionCrewMembersByMovieId(movieId),
                crewRepository.findScreenplayCrewMembersByMovieId(movieId),
                crewRepository.findProductionCrewMembersByMovieId(movieId),
                crewRepository.findGenericCrewMembersInfoByMovieId(movieId),
                studioRepository.findStudioNamesByMovieId(movieId),
                countryRepository.findCountryNamesByMovieId(movieId),
                languageRepository.findLanguageInfosByMovieId(movieId),
                releasesRepository.findReleaseInfosByMovieId(movieId)));
    }

    /**
     * Retrieves a paginated collection of actor information for a specific movie.
     *
     * @param movieId the ID of the movie
     * @param page    the page number to retrieve
     * @param size    the number of items per page
     * @return a MovieActorCollectionInfoDTO containing the actor information and
     *         remaining elements count
     */
    public MovieActorCollectionInfoDTO getMovieActors(int movieId, int page, int size) {
        var actors = actorRepository.findMovieActorInfosByMovieId(movieId, PageRequest.of(page, size));
        return new MovieActorCollectionInfoDTO(getActorInfoFromQueryResult(actors),
                Utils.getRemainingElementsInPage(actors));
    }

    /**
     * Converts a page of movie filter information tuples to a list of
     * MovieFilterInfoDTO objects.
     *
     * @param movies the page of movie filter information tuples
     * @return a list of MovieFilterInfoDTO objects
     */
    private static List<MovieFilterInfoDTO> getMoviesFromFilter(Page<Tuple> movies) {
        return movies.stream().map(movie -> new MovieFilterInfoDTO(
                movie.get(0, Integer.class),
                movie.get(1, String.class),
                movie.get(2, Short.class),
                Utils.buildDuration(movie.get(3, Integer.class)),
                movie.get(4, BigDecimal.class),
                movie.get(5, String.class))).toList();
    }

    /**
     * Retrieves a filtered list of movies based on country, genre, or release year.
     *
     * @param country     the country filter
     * @param genre       the genre filter
     * @param releaseYear the release year filter
     * @param page        the page number to retrieve
     * @param size        the number of items per page
     * @return a list of MovieFilterInfoDTO objects matching the filter criteria
     */
    public FilteredMoviesDTO getMoviesFilter(String country, String genre, Short releaseYear, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        Page<Tuple> movies = null;

        if (country != null) {
            movies = movieRepository.findMoviesByFilterCountry(country, pageable);
            return new FilteredMoviesDTO(getMoviesFromFilter(movies), Utils.getRemainingElementsInPage(movies));
        } else if (genre != null) {
            movies = movieRepository.findMoviesByFilterGenre(genre, pageable);
            return new FilteredMoviesDTO(getMoviesFromFilter(movies), Utils.getRemainingElementsInPage(movies));
        } else if (releaseYear != null) {
            movies = movieRepository.findMoviesByFilterReleaseYear(releaseYear, pageable);
            return new FilteredMoviesDTO(getMoviesFromFilter(movies), Utils.getRemainingElementsInPage(movies));
        } else {
            return null;
        }
    }

    /**
     * Generates a set of random top movies.
     *
     * @param size the number of movies to generate
     * @return a set of MovieMinInfoDTO objects representing the top movies
     */
    public Set<MovieMinInfoDTO> generateRandomTopMovies(int size) {
        return movieRepository.findRandomTopMovies(size)
                .stream()
                .map(tuple -> new MovieMinInfoDTO(
                        tuple.get(0, Integer.class),
                        tuple.get(1, String.class),
                        tuple.get(2, String.class)))
                .collect(Collectors.toSet());
    }

    /**
     * Generates a set of random latest movies.
     *
     * @param size the number of movies to generate
     * @return a set of MovieMinInfoDTO objects representing the latest movies
     */
    public Set<MovieMinInfoDTO> generateRandomLatestMovies(int size) {
        return movieRepository.findRandomLatestMovies(size)
                .stream()
                .map(tuple -> new MovieMinInfoDTO(
                        tuple.get(0, Integer.class),
                        tuple.get(1, String.class),
                        tuple.get(2, String.class)))
                .collect(Collectors.toSet());
    }
}
