import displayError from "./error.js";

const loadMoreMoviesStudioBtn = document.getElementById("btn-load-more-movies-studio");
let moviesStudioPageNumber = 1;

let divButtonStudio = document.getElementById("div-button-studio");

/**
 * Generates a function to load more movies for a studio.
 * @param {HTMLElement} buttonElement - The button element to trigger loading more movies.
 * @param {HTMLElement} divButton - The div element to insert movies before.
 * @param {number} pageNumber - The current page number for loading movies.
 * @returns {Function} The function to load more movies.
 */
function generateLoadMoreMoviesFunction(buttonElement, divButton, pageNumber) {
    return async () => {
        if (buttonElement.classList.contains("loading"))
            return;

        buttonElement.classList.add("loading");

        try {
            const studioName = new URL(window.location.href).pathname.split('/')[2];
            const moviesStudio = await axios.get(`http://localhost:8080/api/studios/${studioName}/movies?page=${pageNumber}&size=12`);

            for (const movieStudio of moviesStudio.data[`movies`]) {

                let html = `<div class="col-12 col-sm-6 col-md-4 col-lg-3 col-xl-2"> 
                <a class="text-dark text-decoration-none card h-100 d-flex flex-column align-items-center p-3 card-hover-full"
                    href="/movie/${movieStudio['id']}">
                <img class="img-fluid rounded-3 mb-2" `;

                if (movieStudio['url']) html += `src="${movieStudio['url']}"`;
                else html += `src="/images/poster-not-found.png"`;

                html += `alt="${movieStudio['name']} Poster"
                    style="width: 100%; max-height: 250px; object-fit:contain;">
                    <div class="w-100 my-1">
                        <h5 class="card-title text-primary text-center">${movieStudio['name']}</h5>
                        <hr class="my-2 bg-secondary border-0" style="height: 2px;">`;

                if (movieStudio['releaseYear'] || movieStudio['duration'] || movieStudio['rating']) {
                    html += `<div>
                           <div class="d-flex dot-separated text-secondary ms-1 text-start">`;
                    if (movieStudio['releaseYear']) {
                        html += `<span>${movieStudio['releaseYear']} </span>`;
                    }
                    if (movieStudio['duration']) {
                        html += `<span>${movieStudio['duration']} </span>`;
                    }

                    html += `</div>
                        <div class="d-flex flex-wrap text-secondary ms-1 text-start">`;

                    if (movieStudio['rating']) {
                        html += `<span class="w-100 w-md-auto">Rating: ${movieStudio['rating']} / 5 ⭐</span>`;
                    }
                    html += `</div>
                       </div>`;
                }
                html += `</div>
                   </a>
                   </div>`;

                divButton.insertAdjacentHTML('beforebegin', html);
            }

            if (moviesStudio.data['remainingElementsPage'] === 0) {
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

loadMoreMoviesStudioBtn?.addEventListener("click",
    generateLoadMoreMoviesFunction(loadMoreMoviesStudioBtn, divButtonStudio, moviesStudioPageNumber));

