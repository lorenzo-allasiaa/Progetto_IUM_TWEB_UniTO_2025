package org.unito.iumtweb.postgresserver.movies.entities.repos;

import jakarta.persistence.Tuple;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.unito.iumtweb.postgresserver.movies.entities.Movie;

import java.util.Optional;
import java.util.Set;

/**
 * Repository interface for managing {@link Movie} entities, providing CRUD and
 * query
 * operations for the {@code movies} database table.
 */
@Repository
public interface MovieRepository extends JpaRepository<Movie, Integer> {

    /**
     * Retrieves basic information about a movie by its ID.
     *
     * @param movieId the ID of the movie to retrieve
     * @return an {@link Optional} containing a {@link Tuple} with movie information
     *         if found, otherwise empty
     */
    @Query(" SELECT m.name, m.releaseYear, m.tagline, m.description, m.duration, m.rating " +
            "FROM Movie m " +
            "WHERE m.id = :movieId")
    Optional<Tuple> findMovieInfoById(int movieId);

    /**
     * Searches for movies by name, with partial matching and ordering by relevance.
     *
     * @param name     the name to search for
     * @param pageable the pagination information
     * @return a {@link Page} of {@link Tuple} containing movie search results
     */
    @Query("SELECT m.id, m.name, p.url, m.releaseYear, m.duration " +
            "FROM Movie m JOIN Poster p ON m.id = p.movieId " +
            "WHERE m.name ILIKE concat('%', :name, '%') " +
            "ORDER BY (CASE WHEN m.name ILIKE concat(:name, '%') THEN 1 ELSE 0 END) DESC , m.id")
    Page<Tuple> findMovieSearchByName(String name, Pageable pageable);

    /**
     * Searches for movies by exact name match.
     *
     * @param name     the exact name to search for
     * @param pageable the pagination information
     * @return a {@link Page} of {@link Tuple} containing movie search results
     */
    @Query("SELECT m.id, m.name, p.url, m.releaseYear, m.duration " +
            "FROM Movie m JOIN Poster p ON m.id = p.movieId " +
            "WHERE m.name ILIKE :name " +
            "ORDER BY m.id")
    Page<Tuple> findMovieExactSearchByName(String name, Pageable pageable);

    /**
     * Filters movies by country, ordered by rating.
     *
     * @param country  the country to filter by
     * @param pageable the pagination information
     * @return a {@link Page} of {@link Tuple} containing filtered movie results
     */
    @Query("SELECT m.id, m.name, m.releaseYear, m.duration, m.rating, p.url " +
            "FROM Movie m JOIN Poster p ON m.id = p.movieId " +
            "JOIN Country c ON m.id=c.movieId " +
            "WHERE c.country = :country " +
            "ORDER BY m.rating DESC NULLS LAST, m.id ")
    Page<Tuple> findMoviesByFilterCountry(String country, Pageable pageable);

    /**
     * Filters movies by genre, ordered by rating.
     *
     * @param genre    the genre to filter by
     * @param pageable the pagination information
     * @return a {@link Page} of {@link Tuple} containing filtered movie results
     */
    @Query("SELECT m.id, m.name, m.releaseYear, m.duration, m.rating, p.url " +
            "FROM Movie m JOIN Poster p ON m.id = p.movieId " +
            "JOIN Genre g ON m.id = g.movieId " +
            "WHERE g.name = :genre " +
            "ORDER BY m.rating DESC NULLS LAST, m.id ")
    Page<Tuple> findMoviesByFilterGenre(String genre, Pageable pageable);

    /**
     * Filters movies by release year, ordered by rating.
     *
     * @param releaseYear the release year to filter by
     * @param pageable    the pagination information
     * @return a {@link Page} of {@link Tuple} containing filtered movie results
     */
    @Query("SELECT m.id, m.name, m.releaseYear, m.duration, m.rating, p.url " +
            "FROM Movie m JOIN Poster p ON m.id = p.movieId " +
            "WHERE m.releaseYear = :releaseYear " +
            "ORDER BY m.rating DESC NULLS LAST, m.id ")
    Page<Tuple> findMoviesByFilterReleaseYear(Short releaseYear, Pageable pageable);

    /**
     * Retrieves a random movie ID.
     *
     * @return a random movie ID
     */
    @Query(value = "SELECT m.id " +
            "FROM movies m " +
            "ORDER BY random() " +
            "LIMIT 1", nativeQuery = true)
    Integer findRandomMovieId();

    /**
     * Retrieves a set of random top-rated movies.
     *
     * @param size the number of movies to retrieve
     * @return a set of {@link Tuple} containing random top-rated movies
     */
    @Query(value = "SELECT m.id, m.name, p.url " +
            "FROM movies m " +
            "   JOIN posters p ON m.id = p.movie_id " +
            "WHERE m.rating >= 4.0 AND p.url IS NOT NULL AND m.description IS NOT NULL " +
            "ORDER BY random() " +
            "LIMIT :size", nativeQuery = true)
    Set<Tuple> findRandomTopMovies(@Param("size") int size);

    /**
     * Retrieves a set of random latest movies released within the last year.
     *
     * @param size the number of movies to retrieve
     * @return a set of {@link Tuple} containing random latest movies
     */
    @Query(value = "SELECT m.id, m.name, p.url " +
            "FROM movies m " +
            "JOIN posters p ON m.id = p.movie_id " +
            "JOIN ( " +
            "    SELECT movie_id, MIN(date) as earliest_release_date " +
            "    FROM releases " +
            "    GROUP BY movie_id " +
            ") r ON m.id = r.movie_id " +
            "WHERE r.earliest_release_date >= CURRENT_DATE - INTERVAL '365 days' AND p.url IS NOT NULL " +
            "ORDER BY random() " +
            "LIMIT :size", nativeQuery = true)
    Set<Tuple> findRandomLatestMovies(@Param("size") int size);
}
