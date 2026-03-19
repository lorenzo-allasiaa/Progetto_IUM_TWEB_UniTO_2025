package org.unito.iumtweb.postgresserver.studios.dtos;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

/**
 * Data Transfer Object for studio information.
 *
 * @param movies                List of movies associated with the studio.
 * @param remainingElementsPage Number of remaining elements on the current
 *                              page.
 */
@Schema(description = "Data Transfer Object for studio information.")
public record StudioInfoDTO(
                @ArraySchema(schema = @Schema(implementation = StudioMovieDTO.class, description = "List of movies associated with the studio.")) List<StudioMovieDTO> movies,

                @Schema(description = "Number of remaining elements on the current page.") Long remainingElementsPage) {
}
