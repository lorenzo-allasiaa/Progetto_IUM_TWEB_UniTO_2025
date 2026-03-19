package org.unito.iumtweb.postgresserver.people.entities.repos;

import jakarta.persistence.Tuple;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.unito.iumtweb.postgresserver.people.entities.Actor;
import org.unito.iumtweb.postgresserver.people.entities.ids.ActorId;

/**
 * Repository interface for managing {@link Actor} entities, providing CRUD and
 * query
 * operations for the {@code actors} database table.
 */
@Repository
public interface ActorRepository extends JpaRepository<Actor, ActorId> {

    /**
     * Finds actor information by movie ID, ordered by the number of movies they
     * have acted in.
     *
     * @param movieId  the ID of the movie
     * @param pageable the pagination information
     * @return a page of tuples containing actor name and role
     */
    @Query(value = "SELECT a.name, a.role " +
            "FROM actors a JOIN mv_actor_movie_counts n ON a.name = n.name " +
            "WHERE a.movie_id = :movieId " +
            "ORDER BY n.num_movies DESC", nativeQuery = true)
    Page<Tuple> findMovieActorInfosByMovieId(@Param("movieId") int movieId, Pageable pageable);

    /**
     * Finds movies and roles by actor name, ordered by movie rating.
     *
     * @param name     the name of the actor
     * @param pageable the pagination information
     * @return a page of tuples containing movie details and roles
     */
    @Query(value = "SELECT m.id, m.name, m.release_year, m.duration, m.rating, p.url, string_agg(a.role,', ') " +
            "FROM movies m " +
            "JOIN actors a ON m.id = a.movie_id " +
            "JOIN posters p ON p.movie_id = m.id " +
            "WHERE a.name = :name " +
            "GROUP BY m.id, m.name, m.release_year, m.duration, m.rating, p.url " +
            "ORDER BY m.rating DESC NULLS LAST, m.id ", nativeQuery = true)
    Page<Tuple> findMoviesRolesByName(@Param("name") String name, Pageable pageable);

    /**
     * Searches for people by name, including actors and crew members, ordered by
     * relevance and number of movies.
     *
     * @param name     the name to search for
     * @param pageable the pagination information
     * @return a page of tuples containing names and the number of movies they are
     *         associated with
     */
    @Query("WITH names_mid AS (" +
            "   SELECT a.name AS name, a.movieId AS movieId " +
            "   FROM Actor a " +
            "   WHERE name ILIKE concat('%', :name, '%')" +
            "       UNION ALL" +
            "   SELECT c.name AS name, c.movieId AS movieId " +
            "   FROM Crew c" +
            "   WHERE name ILIKE concat('%', :name, '%')" +
            ")" +
            "SELECT name, count(DISTINCT movieId) AS numMovies " +
            "FROM names_mid " +
            "GROUP BY name " +
            "ORDER BY (CASE WHEN name ILIKE concat(:name, '%') THEN 1 ELSE 0 END) DESC, numMovies DESC ")
    Page<Tuple> findPeopleSearchByName(String name, Pageable pageable);

    /**
     * Searches for people by exact name match, including actors and crew members,
     * ordered by number of movies.
     *
     * @param name     the exact name to search for
     * @param pageable the pagination information
     * @return a page of tuples containing names and the number of movies they are
     *         associated with
     */
    @Query("WITH names_mid AS (" +
            "   SELECT a.name AS name, a.movieId AS movieId " +
            "   FROM Actor a " +
            "   WHERE name ILIKE :name" +
            "       UNION ALL" +
            "   SELECT c.name AS name, c.movieId AS movieId " +
            "   FROM Crew c" +
            "   WHERE name ILIKE :name" +
            ")" +
            "SELECT name, count(DISTINCT movieId) AS numMovies " +
            "FROM names_mid " +
            "GROUP BY name " +
            "ORDER BY numMovies DESC ")
    Page<Tuple> findPeopleExactSearchByName(String name, Pageable pageable);

    /**
     * Finds a random person name from actors and crew members.
     *
     * @return a random person name
     */
    @Query(value = "WITH names AS (" +
            "   (SELECT a.name AS name FROM actors a " +
            "   ORDER BY random() LIMIT 1) " +
            "       UNION " +
            "   (SELECT c.name AS name FROM crews c " +
            "   ORDER BY random() LIMIT 1) " +
            ")" +
            "SELECT n.name " +
            "FROM names n " +
            "ORDER BY random() " +
            "LIMIT 1", nativeQuery = true)
    String findRandomPersonName();
}
