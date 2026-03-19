package org.unito.iumtweb.postgresserver.movies.entities.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.unito.iumtweb.postgresserver.movies.dtos.MovieReleaseInfoDTO;
import org.unito.iumtweb.postgresserver.movies.entities.Release;
import org.unito.iumtweb.postgresserver.movies.entities.ids.ReleaseId;

import java.util.List;

/**
 * Repository interface for managing {@link Release} entities, providing CRUD
 * and query
 * operations for the {@code releases} database table.
 */
@Repository
public interface ReleaseRepository extends JpaRepository<Release, ReleaseId> {

    /**
     * Retrieves a list of release information for a specific movie, ordered by
     * country and date.
     *
     * @param movieId the ID of the movie whose release information is to be
     *                retrieved
     * @return a list of {@link MovieReleaseInfoDTO} containing release information
     */
    @Query("SELECT new org.unito.iumtweb.postgresserver.movies.dtos.MovieReleaseInfoDTO(r.country, r.date, r.type, r.rating) "
            +
            "FROM Release r " +
            "WHERE r.movie.id = :movieId " +
            "ORDER BY (" +
            "   CASE WHEN r.country IN (" +
            "       SELECT c.country" +
            "       FROM Country c" +
            "       WHERE c.movieId = :movieId" +
            "   )" +
            "   THEN 1" +
            "   ELSE 0" +
            "   END" +
            ") DESC, r.date, r.country")
    List<MovieReleaseInfoDTO> findReleaseInfosByMovieId(int movieId);
}
