import displayError from "./error.js";

const loadMoreMoviesBtn = document.getElementById("btn-load-more-movies-filter");
let moviesPageNumber = 1;

let divButton = document.getElementById("div-button-movie-filter");

/**
 * Generates a function to load more movies based on the filter.
 * @param {HTMLElement} buttonElement - The button element to trigger loading more movies.
 * @param {HTMLElement} divButton - The div element to insert new movies before.
 * @param {number} pageNumber - The current page number for pagination.
 */
function generateLoadMoreMoviesFilterFunction(buttonElement, divButton, pageNumber) {
    return async () => {
        if (buttonElement.classList.contains("loading"))
            return;

        buttonElement.classList.add("loading");

        try {
            let queryString = window.location.search;

            let filterParam = queryString.match(/country=[^&]+/) || queryString.match(/genre=[^&]+/) || queryString.match(/releaseYear=[^&]+/);
            const moviesFilter = await axios.get(`http://localhost:8080/api/movie/explore/movies?${filterParam}&page=${pageNumber}&size=24`);

            for (const movieFilter of moviesFilter.data['movies']) {

                let html = `<div class="col-12 col-sm-6 col-md-4 col-lg-3 col-xl-2"> 
                <a class="text-dark text-decoration-none card h-100 d-flex flex-column align-items-center p-3 card-hover-full"
                    href="/movie/${movieFilter['id']}">
                <img class="img-fluid rounded-3 mb-2" `;

                if (movieFilter['url']) html += `src="${movieFilter['url']}"`;
                else html += `src="/images/poster-not-found.png"`;

                html += `alt="${movieFilter['name']} Poster"
                    style="width: 100%; max-height: 250px; object-fit:contain;">
                    <div class="w-100 my-1">
                        <h5 class="card-title text-primary text-center">${movieFilter['name']}</h5>
                        <hr class="my-2 bg-secondary border-0" style="height: 2px;">`;

                if (movieFilter['releaseYear'] || movieFilter['duration'] || movieFilter['rating']) {
                    html += `<div>
                           <div class="d-flex dot-separated text-secondary ms-1 text-start">`;
                    if (movieFilter['releaseYear']) {
                        html += `<span>${movieFilter['releaseYear']} </span>`;
                    }
                    if (movieFilter['duration']) {
                        html += `<span>${movieFilter['duration']} </span>`;
                    }

                    html += `</div>
                        <div class="d-flex flex-wrap text-secondary ms-1 text-start">`;

                    if (movieFilter['rating']) {
                        html += `<span class="w-100 w-md-auto">Rating: ${movieFilter['rating']} / 5 ⭐</span>`;
                    }
                    html += `</div>
                       </div>`;
                }
                html += `</div>
                   </a>
                   </div>`;

                divButton.insertAdjacentHTML('beforebegin', html);
            }

            if (moviesFilter.data['remainingElements'] === 0) {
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

loadMoreMoviesBtn?.addEventListener("click",
    generateLoadMoreMoviesFilterFunction(loadMoreMoviesBtn, divButton, moviesPageNumber));
