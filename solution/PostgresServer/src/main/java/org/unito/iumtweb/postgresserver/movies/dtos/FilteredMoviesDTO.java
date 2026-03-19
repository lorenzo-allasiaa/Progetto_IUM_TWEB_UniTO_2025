package org.unito.iumtweb.postgresserver.movies.dtos;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

/**
 * DTO representing a filtered list of movies and the count of remaining
 * elements.
 * 
 * @param movies            List of filtered movies.
 * @param remainingElements Number of remaining elements to be queried.
 */
@Schema(description = "DTO representing a filtered list of movies and the count of remaining elements")
public record FilteredMoviesDTO(
        @ArraySchema(schema = @Schema(description = "Number of remaining elements after the filter is applied.", implementation = MovieFilterInfoDTO.class)) List<MovieFilterInfoDTO> movies,
        @Schema(description = "Number of remaining elements after the filter is applied") Long remainingElements) {
}
