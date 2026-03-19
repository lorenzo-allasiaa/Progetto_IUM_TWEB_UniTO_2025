package org.unito.iumtweb.postgresserver.movies.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

/**
 * Data Transfer Object for filtering movie information.
 *
 * @param id          the unique identifier of the movie
 * @param name        the name of the movie
 * @param releaseYear the release year of the movie
 * @param duration    the duration of the movie
 * @param rating      the rating of the movie
 * @param url         the URL of the movie poster image
 */
@Schema(description = "DTO for filtering movie information.")
public record MovieFilterInfoDTO(
        @Schema(description = "The unique identifier of the movie.") int id,

        @Schema(description = "The name of the movie.") String name,

        @Schema(description = "The release year of the movie.") Short releaseYear,

        @Schema(description = "The duration of the movie.") String duration,

        @Schema(description = "The rating of the movie.") BigDecimal rating,

        @Schema(description = "The URL of the movie poster image.") String url) {
}
