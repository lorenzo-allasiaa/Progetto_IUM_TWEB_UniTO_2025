package org.unito.iumtweb.postgresserver.studios.entities;

import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;
import org.unito.iumtweb.postgresserver.movies.entities.Movie;
import org.unito.iumtweb.postgresserver.studios.entities.ids.StudioId;
import jakarta.validation.constraints.*;

/**
 * Represents a studio entity in the {@code studios} database table.
 */
@Entity
@Table(name = "studios")
@IdClass(StudioId.class)
@Check(constraints = "name <> ''")
@Data
@NoArgsConstructor
@AllArgsConstructor
public final class Studio {
    /**
     * The id of the movie this studio has produced.
     */
    @Id
    @Column(name = "movie_id")
    @Nonnull
    @Min(0)
    private Integer movieId;

    /**
     * The name of the studio.
     */
    @Id
    @Column(name = "name", columnDefinition = "TEXT")
    @Nonnull
    @NotBlank
    private String name;

    /**
     * The {@link Movie} this studio has produced.
     */
    @ManyToOne
    @JoinColumn(name = "movie_id", referencedColumnName = "id", nullable = false)
    @Nonnull
    private Movie movie;
}