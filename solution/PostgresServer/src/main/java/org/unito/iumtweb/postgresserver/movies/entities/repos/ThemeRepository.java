package org.unito.iumtweb.postgresserver.movies.entities.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.unito.iumtweb.postgresserver.movies.entities.Theme;
import org.unito.iumtweb.postgresserver.movies.entities.ids.ThemeId;

import java.util.List;

/**
 * Repository interface for managing {@link Theme} entities, providing CRUD and
 * query
 * operations for the {@code themes} database table.
 */
@Repository
public interface ThemeRepository extends JpaRepository<Theme, ThemeId> {

    /**
     * Retrieves a list of theme names associated with a specific movie, ordered by
     * theme name.
     *
     * @param movieId the ID of the movie whose theme names are to be retrieved
     * @return a list of theme names
     */
    @Query(" SELECT t.theme " +
            "FROM Theme t " +
            "WHERE t.movie.id = :movieId " +
            "ORDER BY t.theme")
    List<String> findThemeNamesByMovieId(int movieId);
}
