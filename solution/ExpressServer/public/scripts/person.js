import displayError from "./error.js";

/**
 * Button to load more movies in which the person has acted.
 * @type {HTMLElement}
 */
const loadMoreMoviesActorBtn = document.getElementById("btn-load-more-movies-actor");

/**
 * Button to load more movies in which the person was part of the crew.
 * @type {HTMLElement}
 */
const loadMoreMoviesCrewBtn = document.getElementById("btn-load-more-movies-crew");

/**
 * Page number for loading more movies in which the person has acted.
 * @type {number}
 */
let moviesActorPageNumber = 1;

/**
 * Page number for loading more movies in which the person was part of the crew.
 * @type {number}
 */
let moviesCrewPageNumber = 1;

/**
 * Div element containing the button to load more movies in which the person has acted.
 * @type {HTMLElement}
 */
let divButtonActor = document.getElementById("div-button-actor");

/**
 * Div element containing the button to load more movies in which the person was part of the crew.
 * @type {HTMLElement}
 */
let divButtonCrew = document.getElementById("div-button-crew");

/**
 * Generates a function to load more movies for a person (actor or crew).
 * @param {HTMLElement} buttonElement - The button element to trigger loading more movies.
 * @param {HTMLElement} divButtonPerson - The div element containing the button.
 * @param {number} pageNumber - The current page number for loading more movies.
 * @param {string} person - The person's role type ("actor" or "crew").
 * @returns {Function} The function to load more movies.
 */
function generateLoadMorePersonFunction(buttonElement, divButtonPerson, pageNumber, person) {
    return async () => {
        if (buttonElement.classList.contains("loading"))
            return;

        buttonElement.classList.add("loading");

        let dataName, remainingPageName;
        switch (person) {
            case "actor":
                dataName = "Actor";
                remainingPageName = "Actor";
                break;

            case "crew":
                dataName = "CrewMember";
                remainingPageName = "Crew";
                break;
        }

        try {
            const personName = new URL(window.location.href).pathname.split('/')[2];
            const moviesPerson = await axios.get(`http://localhost:8080/api/person/${personName}/roles/${person}?page=${pageNumber}&size=12`);
            for (const moviePerson of moviesPerson.data[`rolesAs${dataName}`]) {

                let html = `<div class="col-12 col-sm-6 col-md-4 col-lg-3 col-xl-2"> 
                <a class="text-dark text-decoration-none card h-100 d-flex flex-column align-items-center p-3 card-hover-full"
                    href="/movie/${moviePerson['id']}">
                <img class="img-fluid rounded-3 mb-2" `;

                if (moviePerson['url']) html += `src="${moviePerson['url']}"`;
                else html += `src="/images/poster-not-found.png"`;

                html += `alt="${moviePerson['name']} Poster"
                    style="width: 100%; max-height: 250px; object-fit:contain;">
                    <div class="w-100 my-1">
                        <h5 class="card-title text-primary text-center">${moviePerson['name']}</h5>
                        <hr class="my-2 bg-secondary border-0" style="height: 2px;">`;

                if (moviePerson['releaseYear'] || moviePerson['duration'] || moviePerson['rating'] || moviePerson['roles']) {
                    html += `<div>
                           <div class="d-flex dot-separated text-secondary ms-1 text-start">`;
                    if (moviePerson['releaseYear']) {
                        html += `<span>${moviePerson['releaseYear']} </span>`;
                    }
                    if (moviePerson['duration']) {
                        html += `<span>${moviePerson['duration']} </span>`;
                    }

                    html += `</div>
                        <div class="d-flex flex-wrap text-secondary ms-1 text-start">`;

                    if (moviePerson['rating']) {
                        html += `<span class="w-100 w-md-auto">Rating: ${moviePerson['rating']} / 5 ⭐</span>`;
                    }
                    if (moviePerson['roles']) {

                        html += `<span class="w-100 w-md-auto">Role: ${moviePerson['roles']}</span>`
                    }
                    html += `</div>
                       </div>`;
                }
                html += `</div>
                   </a>
                   </div>`;

                divButtonPerson.insertAdjacentHTML('beforebegin', html);
            }

            if (moviesPerson.data[`remainingElementsPage${remainingPageName}`] === 0) {
                buttonElement.classList.add("end");
                return;
            }

            pageNumber++;
        } catch (error) {
            displayError(error);
        }

        buttonElement.classList.remove("loading");
    }
}

loadMoreMoviesActorBtn?.addEventListener("click",
    generateLoadMorePersonFunction(loadMoreMoviesActorBtn, divButtonActor, moviesActorPageNumber, "actor"));

loadMoreMoviesCrewBtn?.addEventListener("click",
    generateLoadMorePersonFunction(loadMoreMoviesCrewBtn, divButtonCrew, moviesCrewPageNumber, "crew"));
