package org.unito.iumtweb.postgresserver.people.entities.repos;

import jakarta.persistence.Tuple;
import org.unito.iumtweb.postgresserver.people.entities.Crew;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.unito.iumtweb.postgresserver.movies.dtos.MovieCrewMemberInfoDTO;
import org.unito.iumtweb.postgresserver.people.entities.ids.CrewId;

import java.util.List;

/**
 * Repository interface for managing {@link Crew} entities, providing CRUD and
 * query
 * operations for the {@code crews} database table.
 */
@Repository
public interface CrewRepository extends JpaRepository<Crew, CrewId> {

    /**
     * Finds generic crew members information by movie ID, excluding directors,
     * writers, and producers.
     *
     * @param movieId the ID of the movie
     * @return a list of {@link MovieCrewMemberInfoDTO} containing the name and role
     *         of the crew members
     */
    @Query(" SELECT new org.unito.iumtweb.postgresserver.movies.dtos.MovieCrewMemberInfoDTO(cm.name, cm.role) " +
            "FROM Crew cm " +
            "WHERE cm.movie.id = :movieId AND lower(cm.role) NOT IN ('director', 'writer', 'producer')" +
            "ORDER BY cm.name")
    List<MovieCrewMemberInfoDTO> findGenericCrewMembersInfoByMovieId(int movieId);

    /**
     * Finds the names of the direction crew members by movie ID.
     *
     * @param movieId the ID of the movie
     * @return a list of names of the direction crew members
     */
    @Query(" SELECT cm.name " +
            "FROM Crew cm " +
            "WHERE cm.movie.id = :movieId AND lower(cm.role) = 'director'" +
            "ORDER BY cm.name")
    List<String> findDirectionCrewMembersByMovieId(int movieId);

    /**
     * Finds the names of the screenplay crew members by movie ID.
     *
     * @param movieId the ID of the movie
     * @return a list of names of the screenplay crew members
     */
    @Query(" SELECT cm.name " +
            "FROM Crew cm " +
            "WHERE cm.movie.id = :movieId AND lower(cm.role) = 'writer'" +
            "ORDER BY cm.name")
    List<String> findScreenplayCrewMembersByMovieId(int movieId);

    /**
     * Finds the names of the production crew members by movie ID.
     *
     * @param movieId the ID of the movie
     * @return a list of names of the production crew members
     */
    @Query(" SELECT cm.name " +
            "FROM Crew cm " +
            "WHERE cm.movie.id = :movieId AND lower(cm.role) = 'producer'" +
            "ORDER BY cm.name")
    List<String> findProductionCrewMembersByMovieId(int movieId);

    /**
     * Finds movies and roles by crew member name, with pagination support.
     *
     * @param name     the name of the crew member
     * @param pageable the pagination information
     * @return a page of tuples containing movie information and roles
     */
    @Query(value = "SELECT m.id, m.name, m.release_year, m.duration, m.rating, p.url, string_agg(c.role,', ') " +
            "FROM movies m " +
            "JOIN crews c ON m.id = c.movie_id " +
            "JOIN posters p ON p.movie_id = m.id " +
            "WHERE c.name = :name " +
            "GROUP BY m.id, m.name, m.release_year, m.duration, m.rating, p.url " +
            "ORDER BY m.rating DESC NULLS LAST, m.id ", nativeQuery = true)
    Page<Tuple> findMoviesRolesByName(@Param("name") String name, Pageable pageable);

    /**
     * Finds the top roles by crew member name, limited to the top 3 roles.
     *
     * @param name the name of the crew member
     * @return a list of the top roles
     */
    @Query("WITH roles AS (" +
            "   SELECT 'Actor' AS role, count(DISTINCT a.movieId) AS n " +
            "   FROM Actor a " +
            "   WHERE a.name = :name " +
            "   GROUP BY role " +
            "       UNION ALL " +
            "   SELECT c.role AS role, count(DISTINCT c.movieId) AS n " +
            "   FROM Crew c " +
            "   WHERE c.name = :name " +
            "   GROUP BY c.role" +
            ")" +
            "SELECT role " +
            "FROM roles " +
            "WHERE n > 0 " +
            "ORDER BY n DESC " +
            "LIMIT 3")
    List<String> findTopRolesByCrewName(String name);
}
