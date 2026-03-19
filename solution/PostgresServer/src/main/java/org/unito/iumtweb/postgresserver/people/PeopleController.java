package org.unito.iumtweb.postgresserver.people;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.unito.iumtweb.postgresserver.people.dtos.PersonInfoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Represents a REST controller which provides server endpoints to interact with
 * people-related data.
 */
@Tag(name = "People", description = "Endpoints for querying people data")
@RestController
@RequestMapping("/api/person")
@RequiredArgsConstructor(onConstructor_ = { @Autowired })
public final class PeopleController {
    /**
     * The service layer for handling people-related business logic.
     */
    private final PeopleService peopleService;

    /**
     * Retrieves actor information by name.
     *
     * @param name the name of the actor
     * @return ResponseEntity containing PersonInfoDTO if found, otherwise a 404
     *         response
     */
    @Operation(summary = "Get actor information by name", description = "Retrieve detailed information about an actor by their name.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Actor information retrieved successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PersonInfoDTO.class), examples = @ExampleObject("""
                                        {
                      "name": "Will Smith",
                      "rolesAsActor": [
                        {
                          "id": 1026600,
                          "name": "The Rise of the Nutters",
                          "releaseYear": 2007,
                          "duration": "1h",
                          "rating": 4.27,
                          "url": "https://a.ltrbxd.com/resized/film-poster/3/2/7/7/5/5/327755-the-rise-of-the-nutters-0-230-0-345-crop.jpg?v=f44a376df6",
                          "roles": "Phil Smith"
                        },
                        {
                          "id": 1000579,
                          "name": "The Pursuit of Happyness",
                          "releaseYear": 2006,
                          "duration": "1h 57min",
                          "rating": 3.88,
                          "url": "https://a.ltrbxd.com/resized/film-poster/5/1/0/6/1/51061-the-pursuit-of-happyness-0-230-0-345-crop.jpg?v=40e1747df3",
                          "roles": "Chris Gardner"
                        },
                        {
                          "id": 1003528,
                          "name": "In the Loop",
                          "releaseYear": 2009,
                          "duration": "1h 46min",
                          "rating": 3.88,
                          "url": "https://a.ltrbxd.com/resized/film-poster/3/9/3/8/6/39386-in-the-loop-0-230-0-345-crop.jpg?v=6f0853d247",
                          "roles": "New Advisor"
                        },
                        {
                          "id": 1017048,
                          "name": "The Fresh Prince of Bel-Air Reunion",
                          "releaseYear": 2020,
                          "duration": "1h 15min",
                          "rating": 3.81,
                          "url": "https://a.ltrbxd.com/resized/film-poster/6/6/0/3/9/7/660397-the-fresh-prince-of-bel-air-reunion-special-0-230-0-345-crop.jpg?v=419480f850",
                          "roles": "Self"
                        },
                        {
                          "id": 1000558,
                          "name": "Paddington",
                          "releaseYear": 2014,
                          "duration": "1h 36min",
                          "rating": 3.79,
                          "url": "https://a.ltrbxd.com/resized/film-poster/9/2/1/6/0/92160-paddington-0-230-0-345-crop.jpg?v=c7db8f284b",
                          "roles": "Geographer (Present Day)"
                        },
                        {
                          "id": 1013084,
                          "name": "Quincy",
                          "releaseYear": 2018,
                          "duration": "2h 4min",
                          "rating": 3.75,
                          "url": "https://a.ltrbxd.com/resized/film-poster/4/3/4/5/8/1/434581-quincy-0-230-0-345-crop.jpg?v=d85074f6b4",
                          "roles": "Self"
                        },
                        {
                          "id": 1000963,
                          "name": "King Richard",
                          "releaseYear": 2021,
                          "duration": "2h 24min",
                          "rating": 3.69,
                          "url": "https://a.ltrbxd.com/resized/film-poster/5/4/1/9/9/8/541998-king-richard-0-230-0-345-crop.jpg?v=7d41c2c664",
                          "roles": "Richard Williams"
                        },
                        {
                          "id": 1013561,
                          "name": "Howard",
                          "releaseYear": 2018,
                          "duration": "1h 33min",
                          "rating": 3.68,
                          "url": "https://a.ltrbxd.com/resized/film-poster/4/4/2/0/0/6/442006-howard-0-230-0-345-crop.jpg?v=1ffd5795d9",
                          "roles": "Genie / Mariner (archive footage)"
                        },
                        {
                          "id": 1038865,
                          "name": "Amend: The Fight for America",
                          "releaseYear": 2021,
                          "duration": "5h 48min",
                          "rating": 3.66,
                          "url": "https://a.ltrbxd.com/resized/film-poster/7/1/6/1/7/6/716176-amend-the-fight-for-america-0-230-0-345-crop.jpg?v=dcc1241a9c",
                          "roles": "Self — Host"
                        },
                        {
                          "id": 1000519,
                          "name": "Men in Black",
                          "releaseYear": 1997,
                          "duration": "1h 38min",
                          "rating": 3.65,
                          "url": "https://a.ltrbxd.com/resized/film-poster/5/1/5/1/4/51514-men-in-black-0-230-0-345-crop.jpg?v=b5749570bd",
                          "roles": "James Edwards / Agent J"
                        },
                        {
                          "id": 1057521,
                          "name": "Live 8",
                          "releaseYear": 2005,
                          "duration": "9h",
                          "rating": 3.6,
                          "url": "https://a.ltrbxd.com/resized/film-poster/2/2/7/2/5/22725-live-8-0-230-0-345-crop.jpg?v=a06ca6cca8",
                          "roles": "Self - Philadelphia"
                        },
                        {
                          "id": 1047957,
                          "name": "Lily Topples The World",
                          "releaseYear": 2021,
                          "duration": "1h 30min",
                          "rating": 3.53,
                          "url": "https://a.ltrbxd.com/resized/film-poster/7/1/3/2/2/9/713229-lily-topples-the-world-0-230-0-345-crop.jpg?v=8ea3f0db36",
                          "roles": "Self"
                        }
                      ],
                      "rolesAsCrewMember": [
                        {
                          "id": 1008053,
                          "name": "Patrick Melrose",
                          "releaseYear": 2018,
                          "duration": "5h",
                          "rating": 4.09,
                          "url": "https://a.ltrbxd.com/resized/film-poster/4/5/3/5/2/5/453525-patrick-melrose-0-230-0-345-crop.jpg?v=74fc746dcc",
                          "roles": "Art direction"
                        },
                        {
                          "id": 1003067,
                          "name": "Saving Face",
                          "releaseYear": 2004,
                          "duration": "1h 37min",
                          "rating": 3.97,
                          "url": "https://a.ltrbxd.com/resized/film-poster/3/9/7/1/1/39711-saving-face-0-230-0-345-crop.jpg?v=cc366a685a",
                          "roles": "Producer"
                        },
                        {
                          "id": 1007336,
                          "name": "Masters of the Air",
                          "releaseYear": 2024,
                          "duration": "9h 7min",
                          "rating": 3.92,
                          "url": "https://a.ltrbxd.com/resized/film-poster/1/1/1/6/0/8/6/1116086-masters-of-the-air-0-230-0-345-crop.jpg?v=8f4e96a920",
                          "roles": "Art direction"
                        },
                        {
                          "id": 1000579,
                          "name": "The Pursuit of Happyness",
                          "releaseYear": 2006,
                          "duration": "1h 57min",
                          "rating": 3.88,
                          "url": "https://a.ltrbxd.com/resized/film-poster/5/1/0/6/1/51061-the-pursuit-of-happyness-0-230-0-345-crop.jpg?v=40e1747df3",
                          "roles": "Producer"
                        },
                        {
                          "id": 1025718,
                          "name": "Free Angela and All Political Prisoners",
                          "releaseYear": 2012,
                          "duration": "1h 41min",
                          "rating": 3.82,
                          "url": "https://a.ltrbxd.com/resized/film-poster/9/6/0/8/4/96084-free-angela-and-all-political-prisoners-0-230-0-345-crop.jpg?v=75e7a4b90f",
                          "roles": "Executive producer"
                        },
                        {
                          "id": 1000963,
                          "name": "King Richard",
                          "releaseYear": 2021,
                          "duration": "2h 24min",
                          "rating": 3.69,
                          "url": "https://a.ltrbxd.com/resized/film-poster/5/4/1/9/9/8/541998-king-richard-0-230-0-345-crop.jpg?v=7d41c2c664",
                          "roles": "Producer"
                        },
                        {
                          "id": 1038865,
                          "name": "Amend: The Fight for America",
                          "releaseYear": 2021,
                          "duration": "5h 48min",
                          "rating": 3.66,
                          "url": "https://a.ltrbxd.com/resized/film-poster/7/1/6/1/7/6/716176-amend-the-fight-for-america-0-230-0-345-crop.jpg?v=dcc1241a9c",
                          "roles": "Executive producer"
                        },
                        {
                          "id": 1017269,
                          "name": "Charm City Kings",
                          "releaseYear": 2020,
                          "duration": "2h 5min",
                          "rating": 3.51,
                          "url": "https://a.ltrbxd.com/resized/film-poster/4/8/1/2/3/7/481237-charm-city-kings-0-230-0-345-crop.jpg?v=9c2a791981",
                          "roles": "Executive producer"
                        },
                        {
                          "id": 1008465,
                          "name": "The Secret Life of Bees",
                          "releaseYear": 2008,
                          "duration": "1h 54min",
                          "rating": 3.5,
                          "url": "https://a.ltrbxd.com/resized/film-poster/4/4/2/5/4/44254-the-secret-life-of-bees-0-230-0-345-crop.jpg?v=18f73a2c05",
                          "roles": "Producer"
                        },
                        {
                          "id": 1003021,
                          "name": "Seven Pounds",
                          "releaseYear": 2008,
                          "duration": "2h 3min",
                          "rating": 3.37,
                          "url": "https://a.ltrbxd.com/resized/film-poster/4/5/4/1/2/45412-seven-pounds-0-230-0-345-crop.jpg?v=eece8724b9",
                          "roles": "Producer"
                        },
                        {
                          "id": 1015085,
                          "name": "ATL",
                          "releaseYear": 2006,
                          "duration": "1h 45min",
                          "rating": 3.37,
                          "url": "https://a.ltrbxd.com/resized/film-poster/4/3/4/5/1/43451-atl-0-230-0-345-crop.jpg?v=1beafed197",
                          "roles": "Producer"
                        },
                        {
                          "id": 1005355,
                          "name": "Bad Boys: Ride or Die",
                          "releaseYear": 2024,
                          "duration": "1h 55min",
                          "rating": 3.33,
                          "url": "https://a.ltrbxd.com/resized/film-poster/5/0/1/9/2/9/501929-bad-boys-ride-or-die-0-230-0-345-crop.jpg?v=5572c8b363",
                          "roles": "Producer"
                        }
                      ],
                      "remainingElementsPageActor": 78,
                      "remainingElementsPageCrew": 32
                    }
                                        """))),
            @ApiResponse(responseCode = "404", description = "Actor not found", content = @Content)
    })

    @GetMapping("/{name}")
    public ResponseEntity<PersonInfoDTO> getActorInfoByName(@PathVariable String name) {
        return peopleService.getActorInfo(name)
                .map(ResponseEntity::ok)
                .orElseGet(ResponseEntity.notFound()::build);
    }

    /**
     * Retrieves actor roles by name with pagination.
     *
     * @param name the name of the actor
     * @param page the page number for pagination
     * @param size the size of the page for pagination
     * @return PersonInfoDTO containing actor roles
     */
    @Operation(summary = "Get actor roles by name with pagination", description = "Retrieve a paginated list of roles played by an actor.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Actor roles retrieved successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PersonInfoDTO.class), examples = @ExampleObject("""
                                        {
                      "name": null,
                      "rolesAsActor": [
                        {
                          "id": 1018958,
                          "name": "Made in America",
                          "releaseYear": 1993,
                          "duration": "1h 51min",
                          "rating": 2.58,
                          "url": "https://a.ltrbxd.com/resized/film-poster/4/4/7/8/0/44780-made-in-america-0-230-0-345-crop.jpg?v=db57da62c2",
                          "roles": "Tea Cake Walters"
                        },
                        {
                          "id": 1002800,
                          "name": "Gemini Man",
                          "releaseYear": 2019,
                          "duration": "1h 57min",
                          "rating": 2.37,
                          "url": "https://a.ltrbxd.com/resized/film-poster/3/8/5/5/1/9/385519-gemini-man-0-230-0-345-crop.jpg?v=f96e8d9f3a",
                          "roles": "Henry Brogen / Junior"
                        },
                        {
                          "id": 1010211,
                          "name": "Winter's Tale",
                          "releaseYear": 2014,
                          "duration": "1h 58min",
                          "rating": 2.37,
                          "url": "https://a.ltrbxd.com/resized/sm/upload/pp/pe/r0/xm/7svFBuWKSB1CQGHBW43z7x85vfD-0-230-0-345-crop.jpg?v=e986538c22",
                          "roles": "Judge"
                        },
                        {
                          "id": 1002579,
                          "name": "Bright",
                          "releaseYear": 2017,
                          "duration": "1h 57min",
                          "rating": 2.28,
                          "url": "https://a.ltrbxd.com/resized/film-poster/3/3/4/3/1/1/334311-bright-0-230-0-345-crop.jpg?v=b61946e0ea",
                          "roles": "Daryl Ward"
                        },
                        {
                          "id": 1003823,
                          "name": "Wild Wild West",
                          "releaseYear": 1999,
                          "duration": "1h 46min",
                          "rating": 2.2,
                          "url": "https://a.ltrbxd.com/resized/sm/upload/pm/hn/wh/hh/uqoluoavY8US144kUu9lb4mZpD-0-230-0-345-crop.jpg?v=08a4eb4700",
                          "roles": "Capt. James West"
                        }
                      ],
                      "rolesAsCrewMember": null,
                      "remainingElementsPageActor": 35,
                      "remainingElementsPageCrew": null
                    }
                                        """))),
            @ApiResponse(responseCode = "404", description = "Actor not found", content = @Content)
    })
    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/{name}/roles/actor")
    public PersonInfoDTO getActorRolesByName(@PathVariable String name, @RequestParam int page,
            @RequestParam int size) {
        return peopleService.getActorRolesByName(name, page, size);
    }

    /**
     * Retrieves crew roles by name with pagination.
     *
     * @param name the name of the crew member
     * @param page the page number for pagination
     * @param size the size of the page for pagination
     * @return PersonInfoDTO containing crew roles
     */
    @Operation(summary = "Get crew roles by name with pagination", description = "Retrieve a paginated list of roles held by a crew member.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Crew roles retrieved successfully", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PersonInfoDTO.class), examples = @ExampleObject("""
                                        {
                      "name": null,
                      "rolesAsActor": null,
                      "rolesAsCrewMember": [
                        {
                          "id": 1000963,
                          "name": "King Richard",
                          "releaseYear": 2021,
                          "duration": "2h 24min",
                          "rating": 3.69,
                          "url": "https://a.ltrbxd.com/resized/film-poster/5/4/1/9/9/8/541998-king-richard-0-230-0-345-crop.jpg?v=7d41c2c664",
                          "roles": "Producer"
                        },
                        {
                          "id": 1038865,
                          "name": "Amend: The Fight for America",
                          "releaseYear": 2021,
                          "duration": "5h 48min",
                          "rating": 3.66,
                          "url": "https://a.ltrbxd.com/resized/film-poster/7/1/6/1/7/6/716176-amend-the-fight-for-america-0-230-0-345-crop.jpg?v=dcc1241a9c",
                          "roles": "Executive producer"
                        },
                        {
                          "id": 1017269,
                          "name": "Charm City Kings",
                          "releaseYear": 2020,
                          "duration": "2h 5min",
                          "rating": 3.51,
                          "url": "https://a.ltrbxd.com/resized/film-poster/4/8/1/2/3/7/481237-charm-city-kings-0-230-0-345-crop.jpg?v=9c2a791981",
                          "roles": "Executive producer"
                        },
                        {
                          "id": 1008465,
                          "name": "The Secret Life of Bees",
                          "releaseYear": 2008,
                          "duration": "1h 54min",
                          "rating": 3.5,
                          "url": "https://a.ltrbxd.com/resized/film-poster/4/4/2/5/4/44254-the-secret-life-of-bees-0-230-0-345-crop.jpg?v=18f73a2c05",
                          "roles": "Producer"
                        },
                        {
                          "id": 1003021,
                          "name": "Seven Pounds",
                          "releaseYear": 2008,
                          "duration": "2h 3min",
                          "rating": 3.37,
                          "url": "https://a.ltrbxd.com/resized/film-poster/4/5/4/1/2/45412-seven-pounds-0-230-0-345-crop.jpg?v=eece8724b9",
                          "roles": "Producer"
                        }
                      ],
                      "remainingElementsPageActor": null,
                      "remainingElementsPageCrew": 34
                    }
                                        """))),
            @ApiResponse(responseCode = "404", description = "Crew member not found", content = @Content)
    })
    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/{name}/roles/crew")
    public PersonInfoDTO getCrewRolesByName(@PathVariable String name, @RequestParam int page, @RequestParam int size) {
        return peopleService.getCrewRolesByName(name, page, size);
    }
}
