package org.unito.iumtweb.postgresserver.search.dtos;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

/**
 * DTO for search results.
 *
 * @param movies                  List of movies matching the search criteria.
 * @param people                  List of people matching the search criteria.
 * @param studios                 List of studios matching the search criteria.
 * @param remainingMoviesToQuery  Number of remaining movies to query.
 * @param remainingPeopleToQuery  Number of remaining people to query.
 * @param remainingStudiosToQuery Number of remaining studios to query.
 */
@Schema(description = "DTO for search results.")
public record SearchResultsDTO(
        @ArraySchema(schema = @Schema(implementation = SearchResultsMovieDTO.class, description = "List of movies matching the search criteria.")) List<SearchResultsMovieDTO> movies,

        @ArraySchema(schema = @Schema(implementation = SearchResultsPersonDTO.class, description = "List of people matching the search criteria.")) List<SearchResultsPersonDTO> people,

        @ArraySchema(schema = @Schema(implementation = SearchResultsStudiosDTO.class, description = "List of studios matching the search criteria.")) List<SearchResultsStudiosDTO> studios,

        @Schema(description = "Number of remaining movies to query.") Long remainingMoviesToQuery,

        @Schema(description = "Number of remaining people to query.") Long remainingPeopleToQuery,

        @Schema(description = "Number of remaining studios to query.") Long remainingStudiosToQuery) {
}
