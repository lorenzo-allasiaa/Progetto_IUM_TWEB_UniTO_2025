package org.unito.iumtweb.postgresserver.search;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.unito.iumtweb.postgresserver.search.dtos.SearchResultsDTO;

/**
 * Represents a REST controller which provides server endpoints to interact with
 * search logic.
 */
@Tag(name = "Search", description = "Endpoints for querying general data")
@RestController
@RequiredArgsConstructor(onConstructor_ = { @Autowired })
@RequestMapping("/api/search")
public final class SearchController {
    /**
     * The service layer for handling search logic.
     */
    private final SearchService searchService;

    /**
     * Searches all entities based on the query.
     *
     * @param query the search query
     * @param page  the page number for pagination
     * @param size  the size of the page for pagination
     * @param match the match type (default is "contains")
     * @return the search results
     */
    @Operation(summary = "Search all entities", description = "Searches all entities based on the query.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successful search", content = @Content(mediaType = "application/json", schema = @Schema(implementation = SearchResultsDTO.class), examples = @ExampleObject("""
                                        {
                      "movies": [
                        {
                          "id": 1000007,
                          "name": "Interstellar",
                          "posterImageUrl": "https://a.ltrbxd.com/resized/film-poster/1/1/7/6/2/1/117621-interstellar-0-230-0-345-crop.jpg?v=7ad89e6666",
                          "releaseYear": 2014,
                          "duration": "2h 49min"
                        },
                        {
                          "id": 1000830,
                          "name": "Interview with the Vampire",
                          "posterImageUrl": "https://a.ltrbxd.com/resized/film-poster/5/1/4/9/6/51496-interview-with-the-vampire-0-230-0-345-crop.jpg?v=25c5aebf77",
                          "releaseYear": 1994,
                          "duration": "2h 3min"
                        },
                        {
                          "id": 1004827,
                          "name": "Interstella 5555: The 5tory of the 5ecret 5tar 5ystem",
                          "posterImageUrl": "https://a.ltrbxd.com/resized/film-poster/4/5/6/5/4/45654-interstella-5555-the-5tory-of-the-5ecret-5tar-5ystem-0-230-0-345-crop.jpg?v=5b837bee6d",
                          "releaseYear": 2003,
                          "duration": "1h 6min"
                        },
                        {
                          "id": 1007422,
                          "name": "Interiors",
                          "posterImageUrl": "https://a.ltrbxd.com/resized/film-poster/4/2/0/3/5/42035-interiors-0-230-0-345-crop.jpg?v=ac2e646852",
                          "releaseYear": 1978,
                          "duration": "1h 33min"
                        },
                        {
                          "id": 1010521,
                          "name": "Internal Affairs",
                          "posterImageUrl": "https://a.ltrbxd.com/resized/film-poster/4/5/6/4/3/45643-internal-affairs-0-230-0-345-crop.jpg?v=c9357425c2",
                          "releaseYear": 1990,
                          "duration": "1h 55min"
                        }
                      ],
                      "people": [
                        {
                          "name": "International Velvet",
                          "topRoles": "Actor",
                          "numMovies": 10
                        },
                        {
                          "name": "Intersect",
                          "topRoles": "Producer",
                          "numMovies": 3
                        },
                        {
                          "name": "International Chrysis",
                          "topRoles": "Actor",
                          "numMovies": 3
                        },
                        {
                          "name": "International Jitterbugs",
                          "topRoles": "Actor",
                          "numMovies": 1
                        },
                        {
                          "name": "Intergalactic Gary",
                          "topRoles": "Actor",
                          "numMovies": 1
                        }
                      ],
                      "studios": [
                        {
                          "name": "Interscope Communications",
                          "numMovies": 54
                        },
                        {
                          "name": "Interfilm",
                          "numMovies": 43
                        },
                        {
                          "name": "Intermedia",
                          "numMovies": 40
                        },
                        {
                          "name": "Intermezzo Films",
                          "numMovies": 24
                        },
                        {
                          "name": "International Film Service",
                          "numMovies": 23
                        }
                      ],
                      "remainingMoviesToQuery": 3974,
                      "remainingPeopleToQuery": 1439,
                      "remainingStudiosToQuery": 2161
                    }
                                        """))),
            @ApiResponse(responseCode = "400", description = "Invalid parameters supplied"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })

    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/{query}")
    public SearchResultsDTO searchAll(
            @PathVariable String query,
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam(defaultValue = "contains") String match) {
        return searchService.searchEntities(query, SearchFilter.ALL, page, size, match);
    }

    /**
     * Searches movies based on the query.
     *
     * @param query the search query
     * @param page  the page number for pagination
     * @param size  the size of the page for pagination
     * @param match the match type (default is "contains")
     * @return the search results
     */
    @Operation(summary = "Search movies", description = "Searches movies based on the query.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successful search", content = @Content(mediaType = "application/json", schema = @Schema(implementation = SearchResultsDTO.class), examples = @ExampleObject("""
                                      {
                    "movies": [
                      {
                        "id": 1000007,
                        "name": "Interstellar",
                        "posterImageUrl": "https://a.ltrbxd.com/resized/film-poster/1/1/7/6/2/1/117621-interstellar-0-230-0-345-crop.jpg?v=7ad89e6666",
                        "releaseYear": 2014,
                        "duration": "2h 49min"
                      },
                      {
                        "id": 1000830,
                        "name": "Interview with the Vampire",
                        "posterImageUrl": "https://a.ltrbxd.com/resized/film-poster/5/1/4/9/6/51496-interview-with-the-vampire-0-230-0-345-crop.jpg?v=25c5aebf77",
                        "releaseYear": 1994,
                        "duration": "2h 3min"
                      },
                      {
                        "id": 1004827,
                        "name": "Interstella 5555: The 5tory of the 5ecret 5tar 5ystem",
                        "posterImageUrl": "https://a.ltrbxd.com/resized/film-poster/4/5/6/5/4/45654-interstella-5555-the-5tory-of-the-5ecret-5tar-5ystem-0-230-0-345-crop.jpg?v=5b837bee6d",
                        "releaseYear": 2003,
                        "duration": "1h 6min"
                      },
                      {
                        "id": 1007422,
                        "name": "Interiors",
                        "posterImageUrl": "https://a.ltrbxd.com/resized/film-poster/4/2/0/3/5/42035-interiors-0-230-0-345-crop.jpg?v=ac2e646852",
                        "releaseYear": 1978,
                        "duration": "1h 33min"
                      },
                      {
                        "id": 1010521,
                        "name": "Internal Affairs",
                        "posterImageUrl": "https://a.ltrbxd.com/resized/film-poster/4/5/6/4/3/45643-internal-affairs-0-230-0-345-crop.jpg?v=c9357425c2",
                        "releaseYear": 1990,
                        "duration": "1h 55min"
                      }
                    ],
                    "people": null,
                    "studios": null,
                    "remainingMoviesToQuery": 3974,
                    "remainingPeopleToQuery": null,
                    "remainingStudiosToQuery": null

                                      """))),
            @ApiResponse(responseCode = "400", description = "Invalid parameters supplied"),
            @ApiResponse(responseCode = "500", description = "Internal server error")

    })

    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/movies/{query}")
    public SearchResultsDTO searchMovies(
            @PathVariable String query,
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam(defaultValue = "contains") String match) {
        return searchService.searchEntities(query, SearchFilter.MOVIES, page, size, match);
    }

    /**
     * Searches people based on the query.
     *
     * @param query the search query
     * @param page  the page number for pagination
     * @param size  the size of the page for pagination
     * @param match the match type (default is "contains")
     * @return the search results
     */
    @Operation(summary = "Search people", description = "Searches people based on the query.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successful search", content = @Content(mediaType = "application/json", schema = @Schema(implementation = SearchResultsDTO.class), examples = @ExampleObject("""
                                        {
                      "movies": null,
                      "people": [
                        {
                          "name": "International Velvet",
                          "topRoles": "Actor",
                          "numMovies": 10
                        },
                        {
                          "name": "Intersect",
                          "topRoles": "Producer",
                          "numMovies": 3
                        },
                        {
                          "name": "International Chrysis",
                          "topRoles": "Actor",
                          "numMovies": 3
                        },
                        {
                          "name": "International Jitterbugs",
                          "topRoles": "Actor",
                          "numMovies": 1
                        },
                        {
                          "name": "Intergalactic Gary",
                          "topRoles": "Actor",
                          "numMovies": 1
                        }
                      ],
                      "studios": null,
                      "remainingMoviesToQuery": null,
                      "remainingPeopleToQuery": 1439,
                      "remainingStudiosToQuery": null
                    }
                                        """))),
            @ApiResponse(responseCode = "400", description = "Invalid parameters supplied"),
            @ApiResponse(responseCode = "500", description = "Internal server error")

    })

    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/people/{query}")
    public SearchResultsDTO searchPeople(
            @PathVariable String query,
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam(defaultValue = "contains") String match) {
        return searchService.searchEntities(query, SearchFilter.PEOPLE, page, size, match);
    }

    /**
     * Searches studios based on the query.
     *
     * @param query the search query
     * @param page  the page number for pagination
     * @param size  the size of the page for pagination
     * @param match the match type (default is "contains")
     * @return the search results
     */
    @Operation(summary = "Search studios", description = "Searches studios based on the query.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successful search", content = @Content(mediaType = "application/json", schema = @Schema(implementation = SearchResultsDTO.class), examples = @ExampleObject("""
                                            {
                      "movies": null,
                      "people": null,
                      "studios": [
                        {
                          "name": "Interscope Communications",
                          "numMovies": 54
                        },
                        {
                          "name": "Interfilm",
                          "numMovies": 43
                        },
                        {
                          "name": "Intermedia",
                          "numMovies": 40
                        },
                        {
                          "name": "Intermezzo Films",
                          "numMovies": 24
                        },
                        {
                          "name": "International Film Service",
                          "numMovies": 23
                        }
                      ],
                      "remainingMoviesToQuery": null,
                      "remainingPeopleToQuery": null,
                      "remainingStudiosToQuery": 2161
                    }
                                            """))),
            @ApiResponse(responseCode = "400", description = "Invalid parameters supplied"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/studios/{query}")
    public SearchResultsDTO searchStudios(
            @PathVariable String query,
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam(defaultValue = "contains") String match) {
        return searchService.searchEntities(query, SearchFilter.STUDIOS, page, size, match);
    }

    /**
     * Fetches a random movie ID.
     *
     * @return the random movie ID
     */
    @Operation(summary = "Get random movie ID", description = "Fetches a random movie ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successful fetch", content = @Content(mediaType = "application/json", schema = @Schema(implementation = Integer.class, example = "12345"))),
            @ApiResponse(responseCode = "500", description = "Internal server error")

    })

    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/movies/random")
    public Integer randomMovieId() {
        return searchService.getRandomMovieId();
    }

    /**
     * Fetches a random person name.
     *
     * @return the random person name
     */
    @Operation(summary = "Get random person name", description = "Fetches a random person name.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successful fetch", content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class, example = "Will Smith"))),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/people/random")
    public String randomPersonName() {
        return searchService.getRandomPersonName();
    }

    /**
     * Fetches a random studio name.
     *
     * @return the random studio name
     */
    @Operation(summary = "Get random studio name", description = "Fetches a random studio name.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successful fetch", content = @Content(mediaType = "application/json", schema = @Schema(implementation = String.class, example = "Fox Studios"))),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/studios/random")
    public String randomStudioName() {
        return searchService.getRandomStudioName();
    }
}
