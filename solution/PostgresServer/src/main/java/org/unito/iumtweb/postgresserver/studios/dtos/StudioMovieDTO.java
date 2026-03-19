package org.unito.iumtweb.postgresserver.studios.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

/**
 * A Data Transfer Object representing a movie from a studio.
 *
 * @param id          the unique identifier of the movie
 * @param name        the name of the movie
 * @param releaseYear the year the movie was released
 * @param duration    the duration of the movie
 * @param rating      the rating of the movie
 * @param url         the URL to the movie poster
 */
@Schema(description = "A Data Transfer Object representing a movie from a studio.")
public record StudioMovieDTO(
        @Schema(description = "The unique identifier of the movie", example = "1") int id,

        @Schema(description = "The name of the movie", example = "Inception") String name,

        @Schema(description = "The year the movie was released", example = "2010") Short releaseYear,

        @Schema(description = "The duration of the movie", example = "2h 28m") String duration,

        @Schema(description = "The rating of the movie", example = "8.8") BigDecimal rating,

        @Schema(description = "The URL to the movie poster", example = "http://example.com/inception") String url) {
}
