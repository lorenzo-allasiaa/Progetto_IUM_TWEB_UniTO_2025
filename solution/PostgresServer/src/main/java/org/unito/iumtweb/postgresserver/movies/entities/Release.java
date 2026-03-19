package org.unito.iumtweb.postgresserver.movies.entities;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;
import org.unito.iumtweb.postgresserver.movies.entities.ids.ReleaseId;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

/**
 * Represents a release entity in the {@code releases} database table.
 */
@Entity
@Table(name = "releases")
@IdClass(ReleaseId.class)
@Check(constraints = "country <> '' AND type <> '' AND rating <> ''")
@Data
@NoArgsConstructor
@AllArgsConstructor
public final class Release {
    /**
     * The id of the released movie.
     */
    @Id
    @Column(name = "movie_id")
    @Nonnull
    @Min(0)
    private Integer movieId;

    /**
     * The country in which the movie has been released.
     */
    @Id
    @Column(name = "country", nullable = false, columnDefinition = "TEXT")
    @Nonnull
    @NotBlank
    private String country;

    /**
     * The date on which the movie has been released.
     */
    @Id
    @Column(name = "date", nullable = false, columnDefinition = "DATE")
    @Nonnull
    private LocalDate date;

    /**
     * The type of release.
     */
    @Id
    @Column(name = "type", nullable = false, columnDefinition = "TEXT")
    @Nonnull
    @NotBlank
    private String type;

    /**
     * The rating of the release in this country.
     */
    @NotBlank
    @Column(name = "rating", columnDefinition = "TEXT")
    @Nullable
    private String rating;

    /**
     * The released {@link Movie}.
     */
    @ManyToOne
    @JoinColumn(name = "movie_id", referencedColumnName = "id", nullable = false)
    @Nonnull
    private Movie movie;
}
