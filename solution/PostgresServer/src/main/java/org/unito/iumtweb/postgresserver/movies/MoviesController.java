package org.unito.iumtweb.postgresserver.movies;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.unito.iumtweb.postgresserver.movies.dtos.FilteredMoviesDTO;
import org.unito.iumtweb.postgresserver.movies.dtos.MovieActorCollectionInfoDTO;
import org.unito.iumtweb.postgresserver.movies.dtos.MovieInfoDTO;
import org.unito.iumtweb.postgresserver.movies.dtos.MovieMinInfoDTO;

import java.util.Set;

/**
 * Represents a REST controller which provides server endpoints to interact with
 * movies-related data.
 */
@Tag(name = "Movies", description = "Endpoints for querying movies")
@RestController
@RequestMapping("/api/movie")
@RequiredArgsConstructor(onConstructor_ = { @Autowired })
public final class MoviesController {
    /**
     * The service layer for handling movies-related business logic.
     */
    private final MoviesService movieService;

    /**
     * Retrieves movie information by movie ID.
     *
     * @param movieId the ID of the movie
     * @return ResponseEntity containing MovieInfoDTO if found, otherwise a 404
     *         response
     */
    @Operation(summary = "Get movie information by ID", description = "Retrieve detailed information about a movie by its ID.", responses = {
            @ApiResponse(responseCode = "200", description = "Movie found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MovieInfoDTO.class), examples = @ExampleObject(value = """
                    {
                      "name": "Pulp Fiction",
                      "releaseYear": 1994,
                      "tagline": "Just because you are a character doesn't mean you have character.",
                      "description": "A burger-loving hit man, his philosophical partner, a drug-addled gangster's moll and a washed-up boxer converge in this sprawling, comedic crime caper. Their adventures unfurl in three stories that ingeniously trip back and forth in time.",
                      "duration": "2h 34min",
                      "rating": 4.26,
                      "posterImageUrl": "https://a.ltrbxd.com/resized/film-poster/5/1/4/4/4/51444-pulp-fiction-0-230-0-345-crop.jpg?v=dee19a8077",
                      "actorCollection": {
                        "actors": [
                          {
                            "name": "Samuel L. Jackson",
                            "role": "Jules Winnfield"
                          },
                          {
                            "name": "Harvey Keitel",
                            "role": "The Wolf"
                          },
                          {
                            "name": "Steve Buscemi",
                            "role": "Buddy Holly"
                          },
                          {
                            "name": "Bruce Willis",
                            "role": "Butch Coolidge"
                          },
                          {
                            "name": "Christopher Walken",
                            "role": "Captain Koons"
                          },
                          {
                            "name": "Phil LaMarr",
                            "role": "Marvin"
                          },
                          {
                            "name": "Rosanna Arquette",
                            "role": "Jody"
                          },
                          {
                            "name": "John Travolta",
                            "role": "Vincent Vega"
                          },
                          {
                            "name": "Ving Rhames",
                            "role": "Marsellus Wallace"
                          },
                          {
                            "name": "Tim Roth",
                            "role": "Pumpkin"
                          }
                        ],
                        "remainingToQuery": 44
                      },
                      "genres": [
                        "Crime",
                        "Thriller"
                      ],
                      "themes": [
                        "Brutal, violent prison drama",
                        "Crime, drugs and gangsters",
                        "Crude humor and satire",
                        "Graphic violence and brutal revenge",
                        "Gritty crime and ruthless gangsters",
                        "Heists and thrilling action",
                        "Humanity and the world around us",
                        "Intense violence and sexual transgression",
                        "Violent action, guns, and crime"
                      ],
                      "direction": [
                        "Quentin Tarantino"
                      ],
                      "screenplay": [
                        "Quentin Tarantino"
                      ],
                      "production": [
                        "Lawrence Bender",
                        "Paul Hellerman"
                      ],
                      "crew": [
                        {
                          "name": "Andrzej Sekula",
                          "role": "Cinematography"
                        },
                        {
                          "name": "Audrey Futterman-Stern",
                          "role": "Hairstyling"
                        },
                        {
                          "name": "Betsy Heimann",
                          "role": "Costume design"
                        },
                        {
                          "name": "Bill Fletcher",
                          "role": "Hairstyling"
                        },
                        {
                          "name": "Bob Gorelick",
                          "role": "Camera operator"
                        },
                        {
                          "name": "Bob Weinstein",
                          "role": "Executive producer"
                        },
                        {
                          "name": "Cameron",
                          "role": "Stunts"
                        },
                        {
                          "name": "Catherine Rowe",
                          "role": "Sound"
                        },
                        {
                          "name": "Charles Collum",
                          "role": "Art direction"
                        },
                        {
                          "name": "Daniel Bradford",
                          "role": "Set decoration"
                        },
                        {
                          "name": "Danny DeVito",
                          "role": "Executive producer"
                        },
                        {
                          "name": "David Wasco",
                          "role": "Production design"
                        },
                        {
                          "name": "Dean Beville",
                          "role": "Sound"
                        },
                        {
                          "name": "Ezra Dweck",
                          "role": "Sound"
                        },
                        {
                          "name": "Francis R. Mahony III",
                          "role": "Assistant director"
                        },
                        {
                          "name": "Gary M. Zuckerbrod",
                          "role": "Casting"
                        },
                        {
                          "name": "Harvey Weinstein",
                          "role": "Executive producer"
                        },
                        {
                          "name": "Iain Jones",
                          "role": "Hairstyling"
                        },
                        {
                          "name": "Jeff Olan",
                          "role": "Casting"
                        },
                        {
                          "name": "Judee Flick",
                          "role": "Sound"
                        },
                        {
                          "name": "Kelly Kiernan",
                          "role": "Assistant director"
                        },
                        {
                          "name": "Ken King",
                          "role": "Sound"
                        },
                        {
                          "name": "Ken Lesco",
                          "role": "Stunts"
                        },
                        {
                          "name": "Kevin McTurk",
                          "role": "Special effects"
                        },
                        {
                          "name": "Larry Fioritto",
                          "role": "Special effects"
                        },
                        {
                          "name": "Linda Arnold",
                          "role": "Hairstyling"
                        },
                        {
                          "name": "Matthew C. Beville",
                          "role": "Sound"
                        },
                        {
                          "name": "Michael Levine",
                          "role": "Camera operator"
                        },
                        {
                          "name": "Michael Shamberg",
                          "role": "Executive producer"
                        },
                        {
                          "name": "Michelle Bühler",
                          "role": "Makeup"
                        },
                        {
                          "name": "Quentin Tarantino",
                          "role": "Story"
                        },
                        {
                          "name": "Richard N. Gladstein",
                          "role": "Executive producer"
                        },
                        {
                          "name": "Rick Ash",
                          "role": "Sound"
                        },
                        {
                          "name": "Roger Avary",
                          "role": "Story"
                        },
                        {
                          "name": "Ronnie Yeskel",
                          "role": "Casting"
                        },
                        {
                          "name": "Ruth Lambert",
                          "role": "Casting"
                        },
                        {
                          "name": "Sally Menke",
                          "role": "Editor"
                        },
                        {
                          "name": "Samantha Gore",
                          "role": "Art direction"
                        },
                        {
                          "name": "Sandy Reynolds-Wasco",
                          "role": "Set decoration"
                        },
                        {
                          "name": "Stacey Sher",
                          "role": "Executive producer"
                        },
                        {
                          "name": "Stephen Hunter Flick",
                          "role": "Sound"
                        },
                        {
                          "name": "Terry Jackson",
                          "role": "Stunts"
                        },
                        {
                          "name": "Thomas L. Bellissimo",
                          "role": "Makeup"
                        },
                        {
                          "name": "Vance Trussell",
                          "role": "Lighting"
                        }
                      ],
                      "studios": [
                        "A Band Apart",
                        "Jersey Films",
                        "Miramax"
                      ],
                      "countries": [
                        "USA"
                      ],
                      "languages": [
                        {
                          "type": "Primary language",
                          "name": "English"
                        },
                        {
                          "type": "Spoken language",
                          "name": "English"
                        },
                        {
                          "type": "Spoken language",
                          "name": "French"
                        },
                        {
                          "type": "Spoken language",
                          "name": "Spanish"
                        }
                      ],
                      "releases": [
                        {
                          "country": "USA",
                          "date": "1994-09-23",
                          "type": "Premiere",
                          "rating": "R"
                        },
                        {
                          "country": "USA",
                          "date": "1994-10-14",
                          "type": "Theatrical",
                          "rating": "R"
                        },
                        {
                          "country": "USA",
                          "date": "1995-07-25",
                          "type": "Physical",
                          "rating": "R"
                        },
                        {
                          "country": "USA",
                          "date": "2022-12-06",
                          "type": "Physical",
                          "rating": "R"
                        },
                        {
                          "country": "France",
                          "date": "1994-05-21",
                          "type": "Premiere",
                          "rating": null
                        },
                        {
                          "country": "Mexico",
                          "date": "1994-09-10",
                          "type": "Theatrical",
                          "rating": "C"
                        },
                        {
                          "country": "South Korea",
                          "date": "1994-09-10",
                          "type": "Theatrical",
                          "rating": "18"
                        },
                        {
                          "country": "Japan",
                          "date": "1994-10-08",
                          "type": "Theatrical",
                          "rating": null
                        },
                        {
                          "country": "Czechia",
                          "date": "1994-10-13",
                          "type": "Theatrical",
                          "rating": null
                        },
                        {
                          "country": "Slovakia",
                          "date": "1994-10-13",
                          "type": "Theatrical",
                          "rating": null
                        },
                        {
                          "country": "Canada",
                          "date": "1994-10-14",
                          "type": "Theatrical",
                          "rating": "18A"
                        },
                        {
                          "country": "Norway",
                          "date": "1994-10-21",
                          "type": "Theatrical",
                          "rating": "18"
                        },
                        {
                          "country": "UK",
                          "date": "1994-10-21",
                          "type": "Theatrical",
                          "rating": "18"
                        },
                        {
                          "country": "France",
                          "date": "1994-10-26",
                          "type": "Theatrical",
                          "rating": "16"
                        },
                        {
                          "country": "Denmark",
                          "date": "1994-10-28",
                          "type": "Theatrical",
                          "rating": "15"
                        },
                        {
                          "country": "Ireland",
                          "date": "1994-10-28",
                          "type": "Theatrical",
                          "rating": "18"
                        },
                        {
                          "country": "Italy",
                          "date": "1994-10-28",
                          "type": "Theatrical",
                          "rating": "VM18"
                        },
                        {
                          "country": "Germany",
                          "date": "1994-11-03",
                          "type": "Theatrical",
                          "rating": "16"
                        },
                        {
                          "country": "Slovenia",
                          "date": "1994-11-03",
                          "type": "Theatrical",
                          "rating": null
                        },
                        {
                          "country": "Switzerland",
                          "date": "1994-11-04",
                          "type": "Theatrical",
                          "rating": "16"
                        },
                        {
                          "country": "Belgium",
                          "date": "1994-11-09",
                          "type": "Theatrical",
                          "rating": null
                        },
                        {
                          "country": "Australia",
                          "date": "1994-11-24",
                          "type": "Theatrical",
                          "rating": null
                        },
                        {
                          "country": "Portugal",
                          "date": "1994-11-25",
                          "type": "Theatrical",
                          "rating": "M/16"
                        },
                        {
                          "country": "Sweden",
                          "date": "1994-11-25",
                          "type": "Theatrical",
                          "rating": "15"
                        },
                        {
                          "country": "Netherlands",
                          "date": "1994-12-01",
                          "type": "Theatrical",
                          "rating": "16"
                        },
                        {
                          "country": "Taiwan",
                          "date": "1994-12-09",
                          "type": "Theatrical",
                          "rating": "R-18"
                        },
                        {
                          "country": "Finland",
                          "date": "1994-12-22",
                          "type": "Theatrical",
                          "rating": "18"
                        },
                        {
                          "country": "Spain",
                          "date": "1995-01-13",
                          "type": "Theatrical",
                          "rating": "18"
                        },
                        {
                          "country": "Argentina",
                          "date": "1995-02-16",
                          "type": "Theatrical",
                          "rating": "18"
                        },
                        {
                          "country": "Peru",
                          "date": "1995-02-24",
                          "type": "Theatrical",
                          "rating": "18"
                        },
                        {
                          "country": "Chile",
                          "date": "1995-03-01",
                          "type": "Theatrical",
                          "rating": "18"
                        },
                        {
                          "country": "Greece",
                          "date": "1995-03-01",
                          "type": "Theatrical",
                          "rating": "16"
                        },
                        {
                          "country": "Brazil",
                          "date": "1995-03-03",
                          "type": "Theatrical",
                          "rating": "18"
                        },
                        {
                          "country": "El Salvador",
                          "date": "1995-03-10",
                          "type": "Theatrical",
                          "rating": null
                        },
                        {
                          "country": "Hong Kong",
                          "date": "1995-03-23",
                          "type": "Theatrical",
                          "rating": "III"
                        },
                        {
                          "country": "Uruguay",
                          "date": "1995-03-31",
                          "type": "Theatrical",
                          "rating": null
                        },
                        {
                          "country": "Hungary",
                          "date": "1995-04-13",
                          "type": "Theatrical",
                          "rating": "18"
                        },
                        {
                          "country": "Turkey",
                          "date": "1995-04-14",
                          "type": "Theatrical",
                          "rating": null
                        },
                        {
                          "country": "Poland",
                          "date": "1995-05-19",
                          "type": "Theatrical",
                          "rating": "15"
                        },
                        {
                          "country": "Sweden",
                          "date": "1995-06-01",
                          "type": "Physical",
                          "rating": "15"
                        },
                        {
                          "country": "Philippines",
                          "date": "1995-06-14",
                          "type": "Theatrical",
                          "rating": "R-18"
                        },
                        {
                          "country": "Lithuania",
                          "date": "1995-11-10",
                          "type": "Theatrical",
                          "rating": "N-16"
                        },
                        {
                          "country": "Estonia",
                          "date": "1995-11-24",
                          "type": "Theatrical",
                          "rating": null
                        },
                        {
                          "country": "Russian Federation",
                          "date": "1995-12-27",
                          "type": "Theatrical",
                          "rating": null
                        },
                        {
                          "country": "France",
                          "date": "1996-05-31",
                          "type": "Physical",
                          "rating": null
                        },
                        {
                          "country": "France",
                          "date": "1999-03-09",
                          "type": "Physical",
                          "rating": null
                        },
                        {
                          "country": "Sweden",
                          "date": "2001-06-20",
                          "type": "Physical",
                          "rating": "15"
                        },
                        {
                          "country": "Netherlands",
                          "date": "2002-12-06",
                          "type": "TV",
                          "rating": "16"
                        },
                        {
                          "country": "Czechia",
                          "date": "2007-09-06",
                          "type": "Physical",
                          "rating": null
                        },
                        {
                          "country": "Sweden",
                          "date": "2008-12-03",
                          "type": "Physical",
                          "rating": "15"
                        },
                        {
                          "country": "France",
                          "date": "2009-03-19",
                          "type": "Physical",
                          "rating": null
                        },
                        {
                          "country": "Singapore",
                          "date": "2011-04-18",
                          "type": "Physical",
                          "rating": "R21"
                        },
                        {
                          "country": "Netherlands",
                          "date": "2011-10-17",
                          "type": "Physical",
                          "rating": "16"
                        },
                        {
                          "country": "Chile",
                          "date": "2014-01-01",
                          "type": "Physical",
                          "rating": "14"
                        },
                        {
                          "country": "France",
                          "date": "2015-06-30",
                          "type": "Digital",
                          "rating": null
                        },
                        {
                          "country": "Japan",
                          "date": "2018-01-01",
                          "type": "Physical",
                          "rating": "PG12"
                        },
                        {
                          "country": "New Zealand",
                          "date": "2020-08-01",
                          "type": "Digital",
                          "rating": "18"
                        },
                        {
                          "country": "China",
                          "date": "2024-04-18",
                          "type": "Premiere",
                          "rating": null
                        }
                      ]
                    }"""))),
            @ApiResponse(responseCode = "404", description = "Movie not found", content = @Content)
    })
    @GetMapping("/{movieId}")
    public ResponseEntity<MovieInfoDTO> getMovieInfoByMovieId(@PathVariable int movieId) {
        return movieService
                .getMovieInfo(movieId)
                .map(ResponseEntity::ok)
                .orElseGet(ResponseEntity.notFound()::build);
    }

    /**
     * Retrieves a list of movies based on filter criteria.
     *
     * @param country     the country of the movies
     * @param genre       the genre of the movies
     * @param releaseYear the release year of the movies
     * @param page        the page number for pagination
     * @param size        the number of items per page
     * @return a list of MovieFilterInfoDTO matching the filter criteria
     */
    @Operation(summary = "Get movies by filter", description = "Retrieve a list of movies based on filter criteria such as country, genre, and release year.", responses = {
            @ApiResponse(responseCode = "200", description = "Movies found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = FilteredMoviesDTO.class), examples = @ExampleObject(value = """
                    {
                      "movies": [
                        {
                          "id": 1001985,
                          "name": "Love Exposure",
                          "releaseYear": 2008,
                          "duration": "3h 57min",
                          "rating": 4.37,
                          "url": "https://a.ltrbxd.com/resized/film-poster/3/3/6/8/6/33686-love-exposure-0-230-0-345-crop.jpg?v=c3299bb506"
                        },
                        {
                          "id": 1002503,
                          "name": "Dear Zachary: A Letter to a Son About His Father",
                          "releaseYear": 2008,
                          "duration": "1h 35min",
                          "rating": 4.34,
                          "url": "https://a.ltrbxd.com/resized/film-poster/4/2/2/6/0/42260-dear-zachary-a-letter-to-a-son-about-his-father-0-230-0-345-crop.jpg?v=31149d7c56"
                        },
                        {
                          "id": 1002438,
                          "name": "Still Walking",
                          "releaseYear": 2008,
                          "duration": "1h 54min",
                          "rating": 4.32,
                          "url": "https://a.ltrbxd.com/resized/sm/upload/9n/4k/7a/cy/yRCXzT7N02a1UdAybfom6omWlTH-0-230-0-345-crop.jpg?v=dae0940aaf"
                        },
                        {
                          "id": 1004391,
                          "name": "The Beaches of Agnès",
                          "releaseYear": 2008,
                          "duration": "1h 50min",
                          "rating": 4.28,
                          "url": "https://a.ltrbxd.com/resized/film-poster/2/5/7/4/3/25743-the-beaches-of-agnes-0-230-0-345-crop.jpg?v=037e5131de"
                        },
                        {
                          "id": 1010580,
                          "name": "Kaiba",
                          "releaseYear": 2008,
                          "duration": "4h 48min",
                          "rating": 4.26,
                          "url": "https://a.ltrbxd.com/resized/film-poster/6/3/6/8/2/8/636828-kaiba-0-230-0-345-crop.jpg?v=976b1bcf8b"
                        }
                      ],
                      "remainingElements": 15195
                    }"""))),
            @ApiResponse(responseCode = "400", description = "Invalid filter criteria", content = @Content)
    })
    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/explore/movies")
    public FilteredMoviesDTO getMoviesByFilter(
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) Short releaseYear,
            @RequestParam int page,
            @RequestParam int size) {
        return movieService.getMoviesFilter(country, genre, releaseYear, page, size);
    }

    /**
     * Retrieves a list of actors for a specific movie by movie ID.
     *
     * @param movieId the ID of the movie
     * @param page    the page number for pagination
     * @param size    the number of items per page
     * @return a MovieActorCollectionInfoDTO containing the actors of the movie
     */
    @Operation(summary = "Get movie actors by movie ID", description = "Retrieve a list of actors for a specific movie by its ID.", responses = {
            @ApiResponse(responseCode = "200", description = "Actors found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MovieActorCollectionInfoDTO.class), examples = @ExampleObject(value = """
                    {
                      "actors": [
                        {
                          "name": "Eric Stoltz",
                          "role": "Lance"
                        },
                        {
                          "name": "Maria de Medeiros",
                          "role": "Fabienne"
                        },
                        {
                          "name": "Quentin Tarantino",
                          "role": "Jimmie Dimmick"
                        },
                        {
                          "name": "Uma Thurman",
                          "role": "Mia Wallace"
                        },
                        {
                          "name": "Emil Sitka",
                          "role": "Hold Hands You Lovebirds (archive footage)"
                        },
                        {
                          "name": "Amanda Plummer",
                          "role": "Honey Bunny"
                        },
                        {
                          "name": "Frank Whaley",
                          "role": "Brett"
                        },
                        {
                          "name": "Kathy Griffin",
                          "role": "Kathy Griffin"
                        },
                        {
                          "name": "Peter Greene",
                          "role": "Zed"
                        },
                        {
                          "name": "Alexis Arquette",
                          "role": "Fourth Man"
                        }
                      ],
                      "remainingToQuery": 34
                    }"""))),
            @ApiResponse(responseCode = "404", description = "Movie not found", content = @Content)
    })
    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/{movieId}/actors")
    public MovieActorCollectionInfoDTO getMovieActorsByMovieId(@PathVariable int movieId, @RequestParam int page,
            @RequestParam int size) {
        return movieService.getMovieActors(movieId, page, size);
    }

    /**
     * Retrieves a set of random top movies.
     *
     * @param size the number of movies to retrieve
     * @return a set of MovieMinInfoDTO containing the top movies
     */
    @Operation(summary = "Get random top movies", description = "Retrieve a set of random top movies.", responses = {
            @ApiResponse(responseCode = "200", description = "Top movies found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MovieMinInfoDTO.class), examples = @ExampleObject("""
                    [
                      {
                        "id": 1000840,
                        "name": "The Elephant Man",
                        "posterUrl": "https://a.ltrbxd.com/resized/film-poster/5/0/6/5/3/50653-the-elephant-man-0-230-0-345-crop.jpg?v=18fe6f5ee5"
                      },
                      {
                        "id": 1001807,
                        "name": "A Bronx Tale",
                        "posterUrl": "https://a.ltrbxd.com/resized/film-poster/5/0/9/3/2/50932-a-bronx-tale-0-230-0-345-crop.jpg?v=70eaa993de"
                      },
                      {
                        "id": 1017806,
                        "name": "Endless",
                        "posterUrl": "https://a.ltrbxd.com/resized/film-poster/3/4/6/0/2/6/346026-endless-0-230-0-345-crop.jpg?v=5cddf4c3bb"
                      },
                      {
                        "id": 1019239,
                        "name": "Love",
                        "posterUrl": "https://a.ltrbxd.com/resized/film-poster/2/2/5/6/7/22567-love-0-230-0-345-crop.jpg?v=6181d13618"
                      },
                      {
                        "id": 1010261,
                        "name": "The Battle of Chile: Part I",
                        "posterUrl": "https://a.ltrbxd.com/resized/film-poster/1/0/2/3/0/5/102305-the-battle-of-chile-part-i-0-230-0-345-crop.jpg?v=6156081128"
                      }
                    ]
                    """))),
            @ApiResponse(responseCode = "400", description = "Invalid request", content = @Content)
    })
    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/top")
    public Set<MovieMinInfoDTO> getRandomTopMoviesInfo(@RequestParam int size) {
        return movieService.generateRandomTopMovies(size);
    }

    /**
     * Retrieves a set of random latest movies.
     *
     * @param size the number of movies to retrieve
     * @return a set of MovieMinInfoDTO containing the latest movies
     */
    @Operation(summary = "Get random latest movies", description = "Retrieve a set of random latest movies.", responses = {
            @ApiResponse(responseCode = "200", description = "Latest movies found", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MovieMinInfoDTO.class), examples = @ExampleObject("""
                    [
                      {
                        "id": 1520459,
                        "name": "Your Silence Became My Revenge",
                        "posterUrl": "https://a.ltrbxd.com/resized/film-poster/1/0/9/1/1/0/0/1091100-your-silence-became-my-revenge-0-230-0-345-crop.jpg?v=03ab585a27"
                      },
                      {
                        "id": 1555370,
                        "name": "Imbroda, el legado del maestro",
                        "posterUrl": "https://a.ltrbxd.com/resized/film-poster/1/1/3/8/4/4/0/1138440-imbroda-el-legado-del-maestro-0-230-0-345-crop.jpg?v=9f18b866fa"
                      },
                      {
                        "id": 1582547,
                        "name": "GALA",
                        "posterUrl": "https://a.ltrbxd.com/resized/film-poster/1/1/5/4/4/3/1/1154431-gala-0-230-0-345-crop.jpg?v=9022094dfe"
                      },
                      {
                        "id": 1848477,
                        "name": "Les Enfants du déluge",
                        "posterUrl": "https://a.ltrbxd.com/resized/film-poster/1/1/8/2/1/5/7/1182157-les-enfants-du-deluge-0-230-0-345-crop.jpg?v=2cf8f1fd47"
                      },
                      {
                        "id": 1444658,
                        "name": "Geophagia",
                        "posterUrl": "https://a.ltrbxd.com/resized/film-poster/1/1/5/5/2/4/6/1155246-geophagia-0-230-0-345-crop.jpg?v=2ea9cf1595"
                      }
                    ]
                    """))),
            @ApiResponse(responseCode = "400", description = "Invalid request", content = @Content)
    })
    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/latest")
    public Set<MovieMinInfoDTO> getRandomLatestMoviesInfo(@RequestParam int size) {
        return movieService.generateRandomLatestMovies(size);
    }
}
