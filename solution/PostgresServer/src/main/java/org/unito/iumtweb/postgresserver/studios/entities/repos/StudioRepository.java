package org.unito.iumtweb.postgresserver.studios.entities.repos;

import jakarta.persistence.Tuple;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.unito.iumtweb.postgresserver.studios.entities.Studio;
import org.unito.iumtweb.postgresserver.studios.entities.ids.StudioId;

import java.util.List;

/**
 * Repository interface for managing {@link Studio} entities, providing CRUD and
 * query
 * operations for the {@code studios} database table.
 */
@Repository
public interface StudioRepository extends JpaRepository<Studio, StudioId> {
    @Query(" WITH names_movies AS (" +
            "   SELECT s.name AS name, COUNT(DISTINCT s.movieId) AS num_movies" +
            "   FROM Studio s" +
            "   WHERE s.movieId = :movieId " +
            "   GROUP BY s.name" +
            ")" +
            "SELECT name " +
            "FROM names_movies " +
            "ORDER BY num_movies DESC")
    List<String> findStudioNamesByMovieId(int movieId);

    @Query(" SELECT s.movie.id, s.movie.name, s.movie.releaseYear, s.movie.duration, s.movie.rating " +
            "FROM Studio s " +
            "WHERE s.name = :name " +
            "ORDER BY s.movie.rating DESC NULLS LAST ")
    Page<Tuple> findStudioMoviesByStudioName(String name, Pageable pageable);

    @Query(" SELECT s.name, COUNT(DISTINCT s.movieId) as numMovies " +
            "FROM Studio s " +
            "WHERE s.name ILIKE concat('%', :name, '%')" +
            "GROUP BY s.name " +
            "ORDER BY " +
            "   CASE WHEN s.name ILIKE concat(:name, '%') THEN 1 ELSE 0 END DESC, " +
            "   numMovies DESC")
    Page<Tuple> findStudiosSearchByName(String name, Pageable pageable);

    @Query(" SELECT s.name, COUNT(DISTINCT s.movieId) as numMovies " +
            "FROM Studio s " +
            "WHERE s.name ILIKE :name " +
            "GROUP BY s.name " +
            "ORDER BY numMovies DESC")
    Page<Tuple> findStudiosExactSearchByName(String name, Pageable pageable);

    @Query(value = "SELECT s.name FROM studios s ORDER BY random() LIMIT 1", nativeQuery = true)
    String findRandomStudioName();
}
