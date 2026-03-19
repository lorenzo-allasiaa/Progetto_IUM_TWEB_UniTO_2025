package org.unito.iumtweb.postgresserver.movies.entities;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

/**
 * Represents a movie entity in the {@code movies} database table.
 */
@Entity
@Table(name = "movies")
@Check(constraints = "id >= 0 AND name <> '' AND tagline <> '' AND description <> '' AND duration >= 1 AND (rating BETWEEN "
        + Movie.MIN_RATING + " AND " + Movie.MAX_RATING + ") AND release_year >= " + Movie.MIN_RELEASE_YEAR)
@Data
@NoArgsConstructor
@AllArgsConstructor
public final class Movie {
    /**
     * The minimum rating of a movie.
     */
    static final int MIN_RATING = 0;

    /**
     * The maximum rating of a movie.
     */
    static final int MAX_RATING = 5;

    /**
     * The minimum release year of a movie.
     */
    static final short MIN_RELEASE_YEAR = 1870;

    /**
     * The identifier of the movie.
     */
    @Id
    @Column(name = "id")
    @Nonnull
    @Min(0)
    private Integer id;

    /**
     * The name of the movie.
     */
    @Column(name = "name", columnDefinition = "TEXT")
    @Nullable
    @NotBlank
    private String name;

    /**
     * The year in which the movie has been released or is set to be released.
     */
    @Column(name = "release_year", precision = 4)
    @Nullable
    @Min(MIN_RELEASE_YEAR)
    private Short releaseYear;

    /**
     * The tagline on the movie poster.
     */
    @Column(name = "tagline", columnDefinition = "TEXT")
    @Nullable
    @NotBlank
    private String tagline;

    /**
     * A brief description of the plot of the movie.
     */
    @Column(name = "description", columnDefinition = "TEXT")
    @Nullable
    @NotBlank
    private String description;

    /**
     * The duration of the movie in minutes.
     * Must be greater than {@code 1} (inclusive).
     */
    @Column(name = "duration")
    @Nullable
    @Min(1)
    private Integer duration;

    /**
     * The rating of the movie, in stars.
     * Must be between {@code 0} and {@code 5} (inclusive), and can have at most two
     * decimal digits.
     */
    @Min(MIN_RATING)
    @Max(MAX_RATING)
    @Column(name = "rating", precision = 3, scale = 2)
    @Nullable
    private BigDecimal rating;
}
