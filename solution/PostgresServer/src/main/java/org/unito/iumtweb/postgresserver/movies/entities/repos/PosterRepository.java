package org.unito.iumtweb.postgresserver.movies.entities.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.unito.iumtweb.postgresserver.movies.entities.Poster;

/**
 * Repository interface for managing {@link Poster} entities, providing CRUD and
 * query
 * operations for the {@code posters} database table.
 */
@Repository
public interface PosterRepository extends JpaRepository<Poster, Integer> {

    /**
     * Retrieves the URL of the poster image associated with a specific movie.
     *
     * @param movieId the ID of the movie whose poster image URL is to be retrieved
     * @return the URL of the poster image
     */
    @Query(" SELECT p.url " +
            "FROM Poster p " +
            "WHERE p.movie.id = :movieId")
    String findPosterImageUrlByMovieId(int movieId);
}
