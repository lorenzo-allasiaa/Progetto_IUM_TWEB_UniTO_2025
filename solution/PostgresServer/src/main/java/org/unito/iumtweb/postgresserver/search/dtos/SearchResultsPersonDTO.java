package org.unito.iumtweb.postgresserver.search.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * A DTO representing the search results for a person.
 *
 * @param name      the name of the person
 * @param topRoles  the top roles of the person
 * @param numMovies the number of movies the person has been involved in
 */
@Schema(description = "A DTO representing the search results for a person.")
public record SearchResultsPersonDTO(
        @Schema(description = "The name of the person") String name,

        @Schema(description = "The top roles of the person") String topRoles,

        @Schema(description = "The number of movies the person has been involved in") int numMovies) {
}
