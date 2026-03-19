package org.unito.iumtweb.postgresserver.movies.entities;

import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;
import org.unito.iumtweb.postgresserver.movies.entities.ids.ThemeId;
import jakarta.validation.constraints.*;

/**
 * Represents a theme entity in the {@code themes} database table.
 */
@Entity
@Table(name = "themes")
@IdClass(ThemeId.class)
@Check(constraints = "theme <> ''")
@Data
@NoArgsConstructor
@AllArgsConstructor
public final class Theme {
    /**
     * The id of the movie this theme describes.
     */
    @Id
    @Column(name = "movie_id")
    @Nonnull
    @Min(0)
    private Integer movieId;

    /**
     * The theme of the movie.
     */
    @Id
    @Column(name = "theme", nullable = false, columnDefinition = "TEXT")
    @Nonnull
    @NotBlank
    private String theme;

    /**
     * The {@link Movie} this theme describes.
     */
    @ManyToOne
    @JoinColumn(name = "movie_id", referencedColumnName = "id", nullable = false)
    @Nonnull
    private Movie movie;
}