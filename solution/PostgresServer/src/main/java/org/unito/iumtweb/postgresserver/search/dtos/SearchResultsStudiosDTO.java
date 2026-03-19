package org.unito.iumtweb.postgresserver.search.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * A DTO representing the search results for studios.
 *
 * @param name      the name of the studio
 * @param numMovies the number of movies produced by the studio
 */
@Schema(description = "A DTO representing the search results for studios.")
public record SearchResultsStudiosDTO(
        @Schema(description = "The name of the studio") String name,

        @Schema(description = "The number of movies produced by the studio") int numMovies) {
}
