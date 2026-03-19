package org.unito.iumtweb.postgresserver.movies.entities;

import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;
import org.unito.iumtweb.postgresserver.movies.entities.ids.GenreId;
import jakarta.validation.constraints.*;

/**
 * Represents a genre entity in the {@code genres} database table.
 */
@Entity
@Table(name = "genres")
@IdClass(GenreId.class)
@Check(constraints = "name <> ''")
@Data
@NoArgsConstructor
@AllArgsConstructor
public final class Genre {
    /**
     * The id of the movie this genre refers to.
     */
    @Id
    @Column(name = "movie_id")
    @Nonnull
    @Min(0)
    private Integer movieId;

    /**
     * The name of the genre.
     */
    @Id
    @Column(name = "name", columnDefinition = "TEXT")
    @NotBlank
    @Nonnull
    private String name;

    /**
     * The {@link Movie} this genre refers to.
     */
    @ManyToOne
    @JoinColumn(name = "movie_id", referencedColumnName = "id", nullable = false)
    @Nonnull
    private Movie movie;
}