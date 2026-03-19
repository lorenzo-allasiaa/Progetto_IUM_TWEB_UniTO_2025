package org.unito.iumtweb.postgresserver.people.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

/**
 * Data Transfer Object for Person Role.
 *
 * @param id          the unique identifier of the person role
 * @param name        the name of the person role
 * @param releaseYear the release year of the role
 * @param duration    the duration of the role
 * @param rating      the rating of the role
 * @param url         the URL associated with the role
 * @param roles       the roles associated with the person
 */
@Schema(description = "Data Transfer Object for Person Role")
public record PersonRoleDTO(
        @Schema(description = "The unique identifier of the person role") int id,

        @Schema(description = "The name of the person role") String name,

        @Schema(description = "The release year of the role") Short releaseYear,

        @Schema(description = "The duration of the role") String duration,

        @Schema(description = "The rating of the role") BigDecimal rating,

        @Schema(description = "The URL associated with the role") String url,

        @Schema(description = "The roles associated with the person") String roles) {
}
