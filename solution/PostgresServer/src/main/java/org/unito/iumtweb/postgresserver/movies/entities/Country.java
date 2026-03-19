package org.unito.iumtweb.postgresserver.movies.entities;

import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;
import org.unito.iumtweb.postgresserver.movies.entities.ids.CountryId;

/**
 * Represents a country entity in the {@code countries} database table.
 */
@Entity
@Table(name = "countries")
@IdClass(CountryId.class)
@Check(constraints = "country <> ''")
@Data
@NoArgsConstructor
@AllArgsConstructor
public final class Country {
    /**
     * The id of the movie this country data refers to.
     */
    @Id
    @Column(name = "movie_id")
    @Nonnull
    @Min(0)
    private Integer movieId;

    /**
     * The country which produced this movie.
     */
    @Id
    @NotBlank
    @Column(name = "country", nullable = false, columnDefinition = "TEXT")
    @Nonnull
    @NotBlank
    private String country;

    /**
     * The {@link Movie} this country data refers to.
     */
    @ManyToOne
    @JoinColumn(name = "movie_id", referencedColumnName = "id", nullable = false)
    @Nonnull
    private Movie movie;
}
