package org.unito.iumtweb.postgresserver.movies.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * A DTO for minimal movie information used in the index page.
 *
 * @param id        the unique identifier of the movie
 * @param name      the name of the movie
 * @param posterUrl the URL of the movie's poster
 */
@Schema(description = "A DTO for minimal movie information used in the index page.")
public record MovieMinInfoDTO(
        @Schema(description = "The unique identifier of the movie") int id,

        @Schema(description = "The name of the movie") String name,

        @Schema(description = "The URL of the movie's poster") String posterUrl) {
}
