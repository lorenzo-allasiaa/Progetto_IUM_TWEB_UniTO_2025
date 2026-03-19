package org.unito.iumtweb.postgresserver.movies.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import org.unito.iumtweb.postgresserver.people.entities.Crew;

/**
 * Represents a DTO containing the name and the role of an {@link Crew} member
 * in a specific movie.
 * 
 * @param name The name of the crew member.
 * @param role The role of the crew member.
 */
@Schema(description = "DTO containing the name and the role of a Crew member in a specific movie.")
public record MovieCrewMemberInfoDTO(
        @Schema(description = "The name of the crew member.") String name,

        @Schema(description = "The role of the crew member.") String role) {
}
