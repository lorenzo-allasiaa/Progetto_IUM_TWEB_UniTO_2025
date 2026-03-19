package org.unito.iumtweb.postgresserver.movies.dtos;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.util.List;

/**
 * A DTO representing detailed information about a movie.
 *
 * @param name            The name of the movie.
 * @param releaseYear     The year the movie was released.
 * @param tagline         The tagline of the movie.
 * @param description     A brief description of the movie.
 * @param duration        The duration of the movie.
 * @param rating          The rating of the movie.
 * @param posterImageUrl  The URL of the movie's poster image.
 * @param actorCollection A collection of actors in the movie.
 * @param genres          A list of genres the movie belongs to.
 * @param themes          A list of themes present in the movie.
 * @param direction       A list of directors of the movie.
 * @param screenplay      A list of screenplay writers of the movie.
 * @param production      A list of producers of the movie.
 * @param crew            A list of crew members involved in the movie.
 * @param studios         A list of studios that produced the movie.
 * @param countries       A list of countries where the movie was produced.
 * @param languages       A list of languages the movie is available in.
 * @param releases        A list of release information for the movie.
 */
@Schema(description = "A DTO representing detailed information about a movie.")
public record MovieInfoDTO(
        @Schema(description = "The name of the movie.") String name,
        @Schema(description = "The year the movie was released.") Short releaseYear,
        @Schema(description = "The tagline of the movie.") String tagline,
        @Schema(description = "A brief description of the movie.") String description,
        @Schema(description = "The duration of the movie.") String duration,
        @Schema(description = "The rating of the movie.") BigDecimal rating,
        @Schema(description = "The URL of the movie's poster image.") String posterImageUrl,
        @Schema(description = "A collection of actors in the movie.") MovieActorCollectionInfoDTO actorCollection,
        @ArraySchema(schema = @Schema(description = "A list of genres the movie belongs to.", implementation = String.class)) List<String> genres,
        @ArraySchema(schema = @Schema(description = "A list of themes present in the movie.", implementation = String.class)) List<String> themes,
        @ArraySchema(schema = @Schema(description = "A list of directors of the movie.", implementation = String.class)) List<String> direction,
        @ArraySchema(schema = @Schema(description = "A list of screenplay writers of the movie.", implementation = String.class)) List<String> screenplay,
        @ArraySchema(schema = @Schema(description = "A list of producers of the movie.", implementation = String.class)) List<String> production,
        @ArraySchema(schema = @Schema(description = "A list of crew members involved in the movie.", implementation = MovieCrewMemberInfoDTO.class)) List<MovieCrewMemberInfoDTO> crew,
        @ArraySchema(schema = @Schema(description = "A list of studios that produced the movie.", implementation = String.class)) List<String> studios,
        @ArraySchema(schema = @Schema(description = "A list of countries where the movie was produced.", implementation = String.class)) List<String> countries,
        @ArraySchema(schema = @Schema(description = "A list of languages the movie is available in.", implementation = MovieLanguageInfoDTO.class)) List<MovieLanguageInfoDTO> languages,
        @ArraySchema(schema = @Schema(description = "A list of release information for the movie.", implementation = MovieReleaseInfoDTO.class)) List<MovieReleaseInfoDTO> releases) {
}
