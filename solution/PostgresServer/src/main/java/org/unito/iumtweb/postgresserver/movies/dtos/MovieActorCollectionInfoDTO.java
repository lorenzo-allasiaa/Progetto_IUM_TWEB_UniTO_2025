package org.unito.iumtweb.postgresserver.movies.dtos;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

/**
 * A DTO representing a collection of movie actors and the remaining number of
 * actors to query.
 *
 * @param actors           the list of movie actor information
 * @param remainingToQuery the number of actors remaining to be queried
 */
@Schema(description = "A DTO representing a collection of movie actors and the remaining number of actors to query.")
public record MovieActorCollectionInfoDTO(
        @ArraySchema(schema = @Schema(description = "The list of movie actor information", implementation = MovieActorInfoDTO.class)) List<MovieActorInfoDTO> actors,

        @Schema(description = "The number of actors remaining to be queried", example = "5") long remainingToQuery) {
}
