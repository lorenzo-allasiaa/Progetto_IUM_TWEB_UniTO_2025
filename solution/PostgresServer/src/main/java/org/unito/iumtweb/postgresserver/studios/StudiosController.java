package org.unito.iumtweb.postgresserver.studios;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.unito.iumtweb.postgresserver.studios.dtos.StudioInfoDTO;

/**
 * Represents a REST controller which provides server endpoints to interact with
 * studios-related data.
 */
@Tag(name = "Studios", description = "Endpoints for querying studios")
@RestController
@RequestMapping("/api/studios")
@RequiredArgsConstructor(onConstructor_ = { @Autowired })
public final class StudiosController {
    /**
     * The service layer for handling studio-related business logic.
     */
    private final StudiosService studiosService;

    /**
     * Get studio information by name.
     *
     * @param name the name of the studio
     * @return ResponseEntity containing the studio information or a 404 status if
     *         not found
     */
    @Operation(summary = "Get studio information by name", description = "Returns detailed information about a studio given its name.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Found the studio", content = {
                    @Content(mediaType = "application/json", schema = @Schema(implementation = StudioInfoDTO.class), examples = @ExampleObject("""
                            {
                              "movies": [
                                {
                                  "id": 1112403,
                                  "name": "Hellboy II: The Golden Army - Zinco Epilogue",
                                  "releaseYear": 2008,
                                  "duration": "6min",
                                  "rating": null,
                                  "url": "https://a.ltrbxd.com/resized/film-poster/3/1/9/2/3/0/319230-hellboy-ii-the-golden-army-zinco-epilogue-0-230-0-345-crop.jpg?v=b4348ce7d4"
                                },
                                {
                                  "id": 1168101,
                                  "name": "Russell Brand: Live",
                                  "releaseYear": 2006,
                                  "duration": "1h 16min",
                                  "rating": null,
                                  "url": "https://a.ltrbxd.com/resized/film-poster/4/2/0/3/1/42031-russell-brand-live-0-230-0-345-crop.jpg?v=1b40301dd3"
                                },
                                {
                                  "id": 1513911,
                                  "name": "Yes We Can! - The Barack Obama Story",
                                  "releaseYear": 2009,
                                  "duration": "1h 6min",
                                  "rating": null,
                                  "url": "https://a.ltrbxd.com/resized/film-poster/6/4/8/0/1/4/648014-yes-we-can-the-barack-obama-story-0-230-0-345-crop.jpg?v=d6a6c3c622"
                                },
                                {
                                  "id": 1642768,
                                  "name": "Santa Cut",
                                  "releaseYear": 2011,
                                  "duration": "1h 36min",
                                  "rating": null,
                                  "url": null
                                }
                              ],
                              "remainingElementsPage": 0
                            }
                            """)), }),
            @ApiResponse(responseCode = "404", description = "Studio not found", content = @Content)
    })
    @GetMapping("/{name}")
    public ResponseEntity<StudioInfoDTO> getStudioInfoByName(@PathVariable String name) {
        return studiosService.getStudioInfo(name)
                .map(ResponseEntity::ok)
                .orElseGet(ResponseEntity.notFound()::build);
    }

    /**
     * Get movies by studio.
     *
     * @param name the name of the studio
     * @param page the page number for pagination
     * @param size the size of the page for pagination
     * @return StudioInfoDTO containing the list of movies produced by the studio
     */
    @Operation(summary = "Get movies by studio", description = "Returns a paginated list of movies produced by the specified studio.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Found the movies", content = {
                    @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = StudioInfoDTO.class)), examples = @ExampleObject("""
                                                {
                              "movies": [
                                {
                                  "id": 1112403,
                                  "name": "Hellboy II: The Golden Army - Zinco Epilogue",
                                  "releaseYear": 2008,
                                  "duration": "6min",
                                  "rating": null,
                                  "url": "https://a.ltrbxd.com/resized/film-poster/3/1/9/2/3/0/319230-hellboy-ii-the-golden-army-zinco-epilogue-0-230-0-345-crop.jpg?v=b4348ce7d4"
                                },
                                {
                                  "id": 1168101,
                                  "name": "Russell Brand: Live",
                                  "releaseYear": 2006,
                                  "duration": "1h 16min",
                                  "rating": null,
                                  "url": "https://a.ltrbxd.com/resized/film-poster/4/2/0/3/1/42031-russell-brand-live-0-230-0-345-crop.jpg?v=1b40301dd3"
                                }
                              ],
                              "remainingElementsPage": 2
                            }
                            """)) }),
            @ApiResponse(responseCode = "404", description = "Studio not found", content = @Content)
    })
    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/{name}/movies")
    public StudioInfoDTO getMoviesByStudio(@PathVariable String name, @RequestParam int page, @RequestParam int size) {
        return studiosService.getMoviesByStudio(name, page, size);
    }
}
