package org.unito.iumtweb.postgresserver.people.entities;

import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;
import org.unito.iumtweb.postgresserver.movies.entities.Movie;
import org.unito.iumtweb.postgresserver.people.entities.ids.ActorId;
import jakarta.validation.constraints.*;

/**
 * Represents an actor entity in the {@code actors} database table.
 */
@Entity
@Table(name = "actors")
@IdClass(ActorId.class)
@Check(constraints = "name <> '' AND role <> ''")
@Data
@NoArgsConstructor
@AllArgsConstructor
public final class Actor {
    /**
     * The id of the movie in which the actor performed.
     */
    @Id
    @Column(name = "movie_id")
    @Nonnull
    @Min(0)
    private Integer movieId;

    /**
     * The full name of the actor.
     */
    @Id
    @NotBlank
    @Column(name = "name", columnDefinition = "TEXT")
    @Nonnull
    @NotBlank
    private String name;

    /**
     * The role of the actor in the movie.
     */
    @Id
    @NotBlank
    @Column(name = "role", columnDefinition = "TEXT")
    @Nonnull
    @NotBlank
    private String role;

    /**
     * The {@link Movie} in which the actor performed.
     */
    @ManyToOne
    @JoinColumn(name = "movie_id", referencedColumnName = "id", nullable = false)
    @Nonnull
    private Movie movie;
}