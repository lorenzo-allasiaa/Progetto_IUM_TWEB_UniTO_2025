// noinspection JSUnresolvedReference

import displayError from "./error.js";

const topMoviesContainer = document.querySelector('div:has(>#top-movies-container)');
const latestMoviesContainer = document.querySelector('div:has(>#latest-movies-container)');

let topMoviesScrollInterval;
let latestMoviesScrollInterval;
let topMoviesFetching = false;
let latestMoviesFetching = false;

/**
 * Event listener for the window load event.
 * Fetches top and latest movies from the server and displays them in their respective containers.
 * Starts automatic scrolling for the movie containers.
 */
window.addEventListener('load', async () => {
    try {
        const res = await Promise.all([
            axios.get(`http://localhost:8080/api/movie/top?size=20`),
            axios.get(`http://localhost:8080/api/movie/latest?size=20`)
        ]);

        const topMovies = res[0].data;
        topMovies.forEach(movie => {
            topMoviesContainer.lastElementChild.innerHTML += `
                <a class="movie-container pseudo-link text-dark text-decoration-none" href="/movie/${movie.id}">
                    <img src="${movie.posterUrl}" alt="Poster">
                    <h5 class="">${movie.name}</h5>
                </a>
            `
        })

        const latestMovies = res[1].data;
        latestMovies.forEach(movie => {
            latestMoviesContainer.lastElementChild.innerHTML += `
                <a class="movie-container pseudo-link text-dark text-decoration-none" href="/movie/${movie.id}">
                    <img src="${movie.posterUrl}" alt="Poster">
                    <h5 class="">${movie.name}</h5>
                </a>
            `
        })

        topMoviesContainer.classList.remove('loading');
        latestMoviesContainer.classList.remove('loading');

        setTimeout(() => {
            topMoviesScrollInterval = setInterval(() => {
                topMoviesContainer.scrollLeft += 1
            }, 50);

            latestMoviesScrollInterval = setInterval(() => {
                latestMoviesContainer.scrollLeft += 1
            }, 50);
        }, 1500);

    } catch (error) {
        displayError(error);
    }
});

/**
 * Generates event listeners for a movie container to handle scrolling and fetching more movies.
 * @param {HTMLElement} movieContainer - The movie container element.
 * @param {string} containerName - The name of the container ('top' or 'latest').
 */
function generateEventListenersForMovieContainer(movieContainer, containerName) {

    /**
     * Event listener for the movie container scroll event.
     * Fetches more movies from the server when the user scrolls near the end of the container.
     * @param {Event} e - The scroll event.
     */
    movieContainer.addEventListener('scroll', async () => {
        if ((containerName === 'top' && topMoviesFetching) || (containerName === 'latest' && latestMoviesFetching))
            return;

        const scrollLeft = movieContainer.scrollLeft;
        const maxScrollLeft = movieContainer.scrollWidth - movieContainer.clientWidth;
        const scrollPercentage = (scrollLeft / maxScrollLeft) * 100;

        if (scrollPercentage >= 80) {
            if (containerName === 'top') topMoviesFetching = true;
            else if (containerName === 'latest') latestMoviesFetching = true;

            try {
                const movies = await axios.get(`http://localhost:8080/api/movie/${containerName}?size=10`);

                movies.data.forEach(movie => {
                    movieContainer.lastElementChild.innerHTML += `
                        <a class="movie-container pseudo-link text-dark text-decoration-none" href="/movie/${movie.id}">
                            <img src="${movie.posterUrl}" alt="Poster">
                            <h5 class="">${movie.name}</h5>
                        </a>
                    `
                });
            } catch (error) {
                displayError(error);
            }

            if (containerName === 'top') topMoviesFetching = false;
            else if (containerName === 'latest') latestMoviesFetching = false;
        }
    });

    /**
     * Event listener for the mouseenter event on the movie container's parent node.
     * Stops the automatic scrolling of the movie container when the mouse enters the container.
     */
    movieContainer.parentNode.addEventListener('mouseenter', () => clearInterval(
        containerName === 'top'
            ? topMoviesScrollInterval
            : latestMoviesScrollInterval
    ));

    /**
     * Event listener for the mouseleave event on the movie container's parent node.
     * Restarts the automatic scrolling of the movie container when the mouse leaves the container.
     */
    movieContainer.parentNode.addEventListener('mouseleave', () => {
        if (containerName === 'top') {
            topMoviesScrollInterval = setInterval(() => {
                movieContainer.scrollLeft += 1
            }, 50);
        }
        else if (containerName === 'latest') {
            latestMoviesScrollInterval = setInterval(() => {
                movieContainer.scrollLeft += 1
            }, 50);
        }
    });
}

generateEventListenersForMovieContainer(topMoviesContainer, 'top');
generateEventListenersForMovieContainer(latestMoviesContainer, 'latest');