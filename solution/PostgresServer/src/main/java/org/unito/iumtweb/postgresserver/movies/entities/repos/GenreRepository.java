package org.unito.iumtweb.postgresserver.movies.entities.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.unito.iumtweb.postgresserver.movies.entities.Genre;
import org.unito.iumtweb.postgresserver.movies.entities.ids.GenreId;

import java.util.List;

/**
 * Repository interface for managing {@link Genre} entities, providing CRUD and
 * query
 * operations for the {@code genres} database table.
 */
@Repository
public interface GenreRepository extends JpaRepository<Genre, GenreId> {

    /**
     * Retrieves a list of genre names associated with a specific movie ID.
     *
     * @param movieId the ID of the movie
     * @return a list of genre names
     */
    @Query(" SELECT g.name " +
            "FROM Genre g " +
            "WHERE g.movie.id = :movieId " +
            "ORDER BY g.name")
    List<String> findGenreNamesByMovieId(int movieId);
}
