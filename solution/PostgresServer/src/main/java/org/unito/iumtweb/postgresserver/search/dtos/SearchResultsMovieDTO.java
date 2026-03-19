package org.unito.iumtweb.postgresserver.search.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * A DTO representing the search results for a movie.
 *
 * @param id             the unique identifier of the movie
 * @param name           the name of the movie
 * @param posterImageUrl the URL of the movie's poster image
 * @param releaseYear    the release year of the movie
 * @param duration       the duration of the movie
 */
@Schema(description = "A DTO representing the search results for a movie.")
public record SearchResultsMovieDTO(
        @Schema(description = "The unique identifier of the movie") int id,

        @Schema(description = "The name of the movie") String name,

        @Schema(description = "The URL of the movie's poster image") String posterImageUrl,

        @Schema(description = "The release year of the movie") Short releaseYear,

        @Schema(description = "The duration of the movie") String duration) {
}
