package org.unito.iumtweb.postgresserver.people.dtos;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

/**
 * Data Transfer Object for person information.
 *
 * @param name                       the name of the person
 * @param rolesAsActor               the list of roles the person has as an
 *                                   actor
 * @param rolesAsCrewMember          the list of roles the person has as a crew
 *                                   member
 * @param remainingElementsPageActor the number of remaining elements in the
 *                                   actor page
 * @param remainingElementsPageCrew  the number of remaining elements in the
 *                                   crew page
 */
@Schema(description = "Data Transfer Object for person information.")
public record PersonInfoDTO(
        @Schema(description = "The name of the person") String name,

        @ArraySchema(schema = @Schema(implementation = PersonRoleDTO.class, description = "The list of roles the person has as an actor")) List<PersonRoleDTO> rolesAsActor,

        @ArraySchema(schema = @Schema(implementation = PersonRoleDTO.class, description = "The list of roles the person has as a crew member")) List<PersonRoleDTO> rolesAsCrewMember,

        @Schema(description = "The number of remaining elements in the actor page") Long remainingElementsPageActor,

        @Schema(description = "The number of remaining elements in the crew page") Long remainingElementsPageCrew) {
}