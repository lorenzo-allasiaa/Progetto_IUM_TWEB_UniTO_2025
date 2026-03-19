package org.unito.iumtweb.postgresserver.movies.dtos;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Represents a DTO containing information about a movie language.
 *
 * @param type The type of language.
 * @param name The language name.
 */
@Schema(description = "DTO containing information about a movie language")
public record MovieLanguageInfoDTO(
        @Schema(description = "The type of language") String type,
        @Schema(description = "The language name") String name) {
}
