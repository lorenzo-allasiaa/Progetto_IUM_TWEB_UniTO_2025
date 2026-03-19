package org.unito.iumtweb.postgresserver.movies.entities.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.unito.iumtweb.postgresserver.movies.dtos.MovieLanguageInfoDTO;
import org.unito.iumtweb.postgresserver.movies.entities.Language;
import org.unito.iumtweb.postgresserver.movies.entities.ids.LanguageId;

import java.util.List;

/**
 * Repository interface for managing {@link Language} entities, providing CRUD
 * and query
 * operations for the {@code languages} database table.
 */
@Repository
public interface LanguageRepository extends JpaRepository<Language, LanguageId> {

    /**
     * Retrieves a list of {@link MovieLanguageInfoDTO} for a given movie ID,
     * ordered by language type.
     * The 'spoken' languages are prioritized in the ordering.
     *
     * @param movieId the ID of the movie for which to retrieve language information
     * @return a list of {@link MovieLanguageInfoDTO} containing language
     *         information for the specified movie
     */
    @Query(" SELECT new org.unito.iumtweb.postgresserver.movies.dtos.MovieLanguageInfoDTO(l.type, l.language) " +
            "FROM Language l " +
            "WHERE l.movieId = :movieId " +
            "ORDER BY (" +
            "   CASE WHEN lower(l.language) = 'spoken' " +
            "   THEN 1" +
            "   ELSE 0" +
            "   END" +
            ") DESC ")
    List<MovieLanguageInfoDTO> findLanguageInfosByMovieId(int movieId);
}
