// noinspection JSUnresolvedReference

import displayError from "./error.js";

const movieList = document.getElementById("movies-list");
const peopleList = document.getElementById("people-list");
const studioList = document.getElementById("studios-list");

const loadMoreMoviesBtn = document.getElementById("btn-load-more-movies");
const loadMorePeopleBtn = document.getElementById('btn-load-more-people');
const loadMoreStudiosBtn = document.getElementById("btn-load-more-studios");

let moviesPageNumber = 1;
let peoplePageNumber = 1;
let studiosPageNumber = 1;

/**
 * Generates the HTML for a movie element.
 * @param {Object} data - The movie data.
 * @param {string} data.id - The movie ID.
 * @param {string} data.posterImageUrl - The URL of the movie poster image.
 * @param {string} data.name - The name of the movie.
 * @param {number} [data.releaseYear] - The release year of the movie.
 * @param {number} [data.duration] - The duration of the movie.
 * @returns {string} The HTML string for the movie element.
 */
function generateMovieElement(data) {
    let html = `
        <a class="w-100 text-dark text-center text-sm-start text-decoration-none p-2 rounded-3 d-flex flex-column flex-sm-row gap-2 align-items-center card-hover-full"
           href="/movie/${data['id']}">
            <img class="img-fluid rounded-3" width="80" src="${data['posterImageUrl'] || "/images/poster-not-found.png"}"
                 alt="${data['name']} Poster">
            <div class="d-flex flex-column align-items-center align-items-sm-start">
            <h5 class="m-0">${data['name']}</h5>
    `;

    if (data['releaseYear'] || data['duration']) {
        html += `<div class="d-flex dot-separated text-secondary ms-2">`

        if (data['releaseYear']) {
            html += `<span>${data['releaseYear']}</span>`
        }

        if (data['duration']) {
            html += `<span>${data['duration']}</span>`
        }
        html += `</div>`
    }

    html += `
            </div>
        </a>
    `

    return html;
}

/**
 * Generates the HTML for a person element.
 * @param {Object} data - The person data.
 * @param {string} data.name - The name of the person.
 * @param {number} data.numMovies - The number of movies the person has been in.
 * @param {string} data.topRoles - The top roles of the person.
 * @returns {string} The HTML string for the person element.
 */
function generatePersonElement(data) {
    return `
        <a class="w-100 text-dark text-decoration-none p-2 rounded-3 d-flex flex-column card-hover-full" 
           href="/actors/${data['name']}">
            <h5 class="m-0">${data['name']}</h5>
            <div class="d-flex dot-separated text-secondary ms-2">
                <span>${data['numMovies']} ${data['numMovies'] === 1 ? "movie" : "movies"}</span>
                <span>${data['topRoles']}</span>
            </div>
        </a>        
        `;
}

/**
 * Generates the HTML for a studio element.
 * @param {Object} data - The studio data.
 * @param {string} data.name - The name of the studio.
 * @param {number} data.numMovies - The number of movies produced by the studio.
 * @returns {string} The HTML string for the studio element.
 */
function generateStudioElement(data) {
    return `
        <a class="w-100 text-dark text-decoration-none p-2 rounded-3 d-flex flex-column card-hover-full"
           href="/studio/${data['name']}">
            <h5 class="m-0">${data['name']}</h5>
            <span class="text-secondary ms-2">${data['numMovies']} ${data['numMovies'] === 1 ? "movie" : "movies"}</span>
        </a>       
        `;
}

/**
 * Generates a function to load more entities (movies, people, or studios).
 * @param {HTMLElement} buttonElement - The button element to trigger loading more entities.
 * @param {string} filter - The type of entities to load ("movies", "people", or "studios").
 * @param {HTMLElement} listElement - The list element to append the loaded entities.
 * @param {Function} generateElementFunction - The function to generate the HTML for an entity.
 * @returns {Function} The function to load more entities.
 */
function generateLoadMoreFunction(buttonElement, filter, listElement, generateElementFunction) {
    return async () => {
        if (buttonElement.classList.contains("loading"))
            return;

        buttonElement.classList.add("loading");

        try {
            let pageNumber;
            switch (filter) {
                case "movies":
                    pageNumber = moviesPageNumber;
                    break;
                case "people":
                    pageNumber = peoplePageNumber;
                    break;
                case "studios":
                    pageNumber = studiosPageNumber;
                    break;
            }

            const searchQuery = new URLSearchParams(window.location.search);
            const entities = await axios.get(`http://localhost:8080/api/search/${filter}/${searchQuery.get('query')}?page=${pageNumber}&size=5`);

            switch (filter) {
                case "movies":
                    moviesPageNumber++;
                    break;
                case "people":
                    peoplePageNumber++;
                    break;
                case "studios":
                    studiosPageNumber++;
                    break;
            }

            for (const entity of entities.data[filter])
                listElement.innerHTML += generateElementFunction(entity);

            if (entities.data[`remaining${filter[0].toUpperCase() + filter.slice(1)}ToQuery`] === 0) {
                buttonElement.classList.add("end");
                return;
            }
        } catch (error) {
            displayError(error.message);
        }

        buttonElement.classList.remove("loading");
    }
}

loadMoreMoviesBtn?.addEventListener("click",
    generateLoadMoreFunction(loadMoreMoviesBtn, "movies", movieList, generateMovieElement));

loadMorePeopleBtn?.addEventListener("click",
    generateLoadMoreFunction(loadMorePeopleBtn, "people", peopleList, generatePersonElement))

loadMoreStudiosBtn?.addEventListener("click",
    generateLoadMoreFunction(loadMoreStudiosBtn, "studios", studioList, generateStudioElement));
