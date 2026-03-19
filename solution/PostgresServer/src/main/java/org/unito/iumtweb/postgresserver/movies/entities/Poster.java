package org.unito.iumtweb.postgresserver.movies.entities;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;
import jakarta.validation.constraints.*;

/**
 * Represents a poster entity in the {@code posters} database table.
 */
@Entity
@Table(name = "posters")
@Check(constraints = "url <> ''")
@Data
@NoArgsConstructor
@AllArgsConstructor
public final class Poster {
    /**
     * The id of the movie this poster advertises.
     */
    @Id
    @Column(name = "movie_id")
    @Nonnull
    @Min(0)
    private Integer movieId;

    /**
     * The url to the image of the poster.
     */
    @Column(name = "url", columnDefinition = "TEXT")
    @Nullable
    @NotBlank
    private String url;

    /**
     * The {@link Movie} this poster advertises.
     */
    @MapsId
    @OneToOne
    @JoinColumn(name = "movie_id", referencedColumnName = "id", nullable = false)
    @Nonnull
    private Movie movie;
}
