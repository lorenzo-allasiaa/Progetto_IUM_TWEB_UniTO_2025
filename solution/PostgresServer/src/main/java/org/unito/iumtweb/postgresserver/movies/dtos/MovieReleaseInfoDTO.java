package org.unito.iumtweb.postgresserver.movies.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;

/**
 * Represents a DTO containing info about a movie release.
 * 
 * @param country The country for which the info is provided.
 * @param date    The date in which the movie has been released.
 * @param type    The type of release.
 * @param rating  The rating the movie has received in the country.
 */
@Schema(description = "Represents a DTO containing info about a movie release.")
public record MovieReleaseInfoDTO(
        @Schema(description = "The country for which the info is provided.") String country,

        @Schema(description = "The date on which the movie has been released.") LocalDate date,

        @Schema(description = "The type of release.") String type,

        @Schema(description = "The rating the movie has received in the country.") String rating) {
}
