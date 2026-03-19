package org.unito.iumtweb.postgresserver.movies.entities.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.unito.iumtweb.postgresserver.movies.entities.Country;
import org.unito.iumtweb.postgresserver.movies.entities.ids.CountryId;

import java.util.List;

/**
 * Repository interface for managing {@link Country} entities, providing CRUD
 * and query
 * operations for the {@code countries} database table.
 */
@Repository
public interface CountryRepository extends JpaRepository<Country, CountryId> {

    /**
     * Retrieves a list of country names associated with a specific movie ID.
     *
     * @param movieId the ID of the movie
     * @return a list of country names
     */
    @Query(" SELECT c.country " +
            "FROM Country c " +
            "WHERE c.movie.id = :movieId " +
            "ORDER BY c.country")
    List<String> findCountryNamesByMovieId(int movieId);
}
