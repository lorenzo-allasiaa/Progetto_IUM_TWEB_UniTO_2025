// noinspection JSUnresolvedReference

import displayError from "./error.js";

const loadMoreActorsBtn = document.getElementById("btn-load-more-actors");
let actorsPageNumber = 1;

/**
 * Event listener for the "Load More Actors" button click.
 * Fetches additional actors from the server and appends them to the actor list.
 */
loadMoreActorsBtn?.addEventListener('click', async () => {
    if (loadMoreActorsBtn.classList.contains("loading"))
        return;

    loadMoreActorsBtn.classList.add("loading");

    try {
        const movieId = new URL(window.location.href).pathname.split('/')[2];
        const actors = await axios.get(`http://localhost:8080/api/movie/${movieId}/actors?page=${actorsPageNumber}&size=5`);

        for (const actor of actors.data['actors']) {
            loadMoreActorsBtn.insertAdjacentHTML('beforebegin', `
                <a class="actor-card" href="/person/${actor['name']}">
                    <h6 class="m-0">${actor['name']}</h6>
                    <span>${actor['role']}</span>
                </a>
            `);

        }

        if (actors.data['remainingToQuery'] === 0) {
            loadMoreActorsBtn.classList.add("end");
            return;
        }

        actorsPageNumber++;
    } catch (error) {
        displayError(error);
    }

    loadMoreActorsBtn.classList.remove("loading");
});

const expandCrewsButton = document.getElementById('btn-expand-crews');
const crewsDiv = document.getElementById('crews-container');
const studiosCard = document.getElementById('studios-card');
let crewsExpanded = false;

/**
 * Event listener for the window resize event.
 * Adjusts the maximum height of the crews container based on the window width.
 */
if (studiosCard) {
    window.addEventListener('resize', () => {
        if (!crewsExpanded)
            return;

        if (window.innerWidth >= 768) {
            crewsDiv.style.maxHeight = crewsExpanded ? `${Math.max(parseInt(window.getComputedStyle(studiosCard).getPropertyValue('height')), 180)}px` : '0px';
        } else {
            crewsDiv.style.maxHeight = "180px";
        }
    });
}

/**
 * Event listener for the "Expand Crews" button click.
 * Toggles the expansion of the crews container.
 */
expandCrewsButton?.addEventListener('click', () => {
    expandCrewsButton.classList.toggle("expanded");
    crewsExpanded = !crewsExpanded;

    if (studiosCard && window.innerWidth >= 768) {
        crewsDiv.style.maxHeight = crewsExpanded ? `${Math.max(parseInt(window.getComputedStyle(studiosCard).getPropertyValue('height')), 180)}px` : '0px';
    } else {
        crewsDiv.style.maxHeight = crewsExpanded ? "180px" : "0px";
    }
});

const excolReleasesBtn = document.getElementById("excol-releases-btn");
const releasesGrid = document.querySelector(".releases-grid");
let releasesGridExpanded = false;

/**
 * Event listener for the "Expand/Collapse Releases" button click.
 * Toggles the expansion of the releases grid.
 */
excolReleasesBtn?.addEventListener('click', () => {
    releasesGridExpanded = !releasesGridExpanded;

    if (releasesGridExpanded) {
        excolReleasesBtn.children[0].innerText = "Collapse";
        excolReleasesBtn.children[1].classList.remove("bi-chevron-down");
        excolReleasesBtn.children[1].classList.add("bi-chevron-up");

        releasesGrid.style.maxHeight = "fit-content";
    } else {
        excolReleasesBtn.children[0].innerText = "Expand";
        excolReleasesBtn.children[1].classList.remove("bi-chevron-up");
        excolReleasesBtn.children[1].classList.add("bi-chevron-down");

        releasesGrid.style.maxHeight = "300px";
    }
})

const loadMoreReviewsBtn = document.getElementById("btn-load-more-reviews");
const reviewsDiv = document.getElementById("reviews-container");
let reviewsPage = 1;

/**
 * Event listener for the "Load More Reviews" button click.
 * Fetches additional reviews from the server and appends them to the reviews list.
 */
loadMoreReviewsBtn?.addEventListener('click', async () => {
    if (loadMoreReviewsBtn.classList.contains("loading"))
        return;

    loadMoreReviewsBtn.classList.add("loading");

    try {
        const reviews = await axios.get(`http://localhost:3001/api/reviews/${document.getElementById('movie-name').innerText}?page=${reviewsPage}&size=5`);

        for (const review of reviews.data['reviews']) {
            let html = `
                <div class="review-container mx-2">
                    <div class="d-flex flex-column">
                        <h5 class="m-0">${review['publisher_name']}</h5>`

            if (review['critic_name']) {
                html += `
                        <h6 class="m-0 ms-1 text-secondary d-flex align-items-baseline gap-1">
                            <span style="font-size: 0.75rem" class="fst-italic">By </span>
                            <span>
                                ${review['critic_name']} ${review['top_critic'] ? "💎" : ""}
                            </span>
                        </h6>
                `
            }

            html += `
                    </div>
                    <div class="mx-3 d-flex flex-column flex-md-row gap-2 align-items-center">
                        <div class="d-flex flex-column align-items-center justify-content-center rounded-3 review-score
                            ${review['review_type'] === "Rotten" ? "bg-danger" : "bg-success"}
                        ">
                            <span class="fs-3">
                                ${review['review_type'] === "Rotten" ? "👎" : "👍"}
                            </span>
                            <span class="text-light fw-bold">${review['review_score'] ? review['review_score'] : ""}</span>
                        </div>
                        <div class="d-flex flex-column">
                            <span style="font-size: 0.75rem" class="text-secondary">
                                ${new Date(review['review_date']).toLocaleDateString()}
                            </span>
                            <p class="m-0">${review['review_content'] ?? ""}</p>
                        </div>
                    </div>
                </div>
            `;

            reviewsDiv.innerHTML += html;
        }

        if (reviews.data['remainingToQuery'] === 0) {
            loadMoreReviewsBtn.classList.add("end");
            return;
        }

        reviewsPage++;
    } catch (error) {
        displayError(error);
    }

    loadMoreReviewsBtn.classList.remove("loading");
})