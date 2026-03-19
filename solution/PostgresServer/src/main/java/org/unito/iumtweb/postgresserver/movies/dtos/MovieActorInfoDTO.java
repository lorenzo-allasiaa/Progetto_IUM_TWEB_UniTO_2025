package org.unito.iumtweb.postgresserver.movies.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Represents a DTO containing information about a movie actor.
 *
 * @param name The name of the actor.
 * @param role The role played by the actor in the movie.
 */
@Schema(description = "DTO containing information about a movie actor")
public record MovieActorInfoDTO(
        @Schema(description = "The name of the actor") String name,

        @Schema(description = "The role played by the actor in the movie") String role) {
}
