package org.unito.iumtweb.postgresserver.people.entities;

import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;
import org.unito.iumtweb.postgresserver.movies.entities.Movie;
import org.unito.iumtweb.postgresserver.people.entities.ids.CrewId;
import jakarta.validation.constraints.*;

/**
 * Represents a crew entity in the {@code crews} database table.
 */
@Entity
@Table(name = "crews")
@IdClass(CrewId.class)
@Check(constraints = "role <> '' AND name <> ''")
@Data
@NoArgsConstructor
@AllArgsConstructor
public final class Crew {
    /**
     * The id of the movie this crew member has worked in.
     */
    @Id
    @Column(name = "movie_id")
    @Nonnull
    @Min(0)
    private Integer movieId;

    /**
     * The role this crew member has in the movie.
     */
    @Id
    @NotBlank
    @Column(name = "role", columnDefinition = "TEXT")
    @Nonnull
    @NotBlank
    private String role;

    /**
     * The full name of the crew member.
     */
    @Id
    @NotBlank
    @Column(columnDefinition = "TEXT")
    @Nonnull
    @NotBlank
    private String name;

    /**
     * The {@link Movie} this crew member has worked in.
     */
    @ManyToOne
    @JoinColumn(referencedColumnName = "id", nullable = false)
    @Nonnull
    private Movie movie;
}