// noinspection JSUnresolvedReference

const searchFilter = document.getElementById("search-filter");
const searchInput = document.getElementById("search-input");
const inputActionBtn = document.getElementById("search-input-action-btn");
const exactMatchBtn = document.getElementById("exact-match-btn");
const searchForm = document.getElementById("search-form");
const randomSearchButton = document.getElementById("random-search-button");

/**
 * Updates the placeholder text of the search input based on the selected filter value.
 * @param {string} value - The selected filter value.
 */
function updateSearchPlaceholder(value) {
    switch (value) {
        case "all":
            searchInput.placeholder = "Search for anything...";
            break;
        case "movies":
            searchInput.placeholder = "Search for movies...";
            break;
        case "people":
            searchInput.placeholder = "Search for people...";
            break;
        case "studios":
            searchInput.placeholder = "Search for studios...";
            break;
    }
}

/**
 * Event listener for the search filter change event.
 * Updates the search input placeholder based on the selected filter value.
 */
searchFilter.addEventListener('change', function () { updateSearchPlaceholder(this.value); });

/**
 * Event listener for the search input event.
 * Toggles the search input action button icon between search and clear based on the input value.
 */
searchInput.addEventListener('input', () => {
    if (searchInput.value !== "") {
        inputActionBtn.classList.remove('bi-search');
        inputActionBtn.classList.add('bi-x-lg');
    } else {
        inputActionBtn.classList.add('bi-search');
        inputActionBtn.classList.remove('bi-x-lg');
    }
});

/**
 * Event listener for the search input action button click event.
 * Clears the search input value and resets the action button icon to search.
 */
inputActionBtn.addEventListener("click", () => {
    searchInput.value = "";
    inputActionBtn.classList.add('bi-search');
    inputActionBtn.classList.remove('bi-x-lg');
});

/**
 * Event listener for the exact match button click event.
 * Toggles the 'selected' class on the exact match button.
 */
exactMatchBtn.addEventListener("click", () => {
    exactMatchBtn.classList.toggle('selected');
});

/**
 * Event listener for the search form submit action.
 * This function is triggered when the user submits the search form.
 * It prevents the default form submission, constructs a search URL
 * with the specified filters, search query, and match type, then redirects
 * the browser to the constructed search results page.
 * @param {Event} e - The submit event triggered when the user submits the search form.
 */
searchForm.addEventListener("submit", (e) => {
    // Prevent the default form submission behavior
    e.preventDefault();

    const match = exactMatchBtn.classList.contains('selected') ? 'exact' : 'contains';

    // Construct the URL with the search parameters
    window.location.href = `/search?filter=${encodeURIComponent(searchFilter.value)}&query=${encodeURIComponent(searchInput.value)}&match=${encodeURIComponent(match)}`;
});

/**
 * Event listener for the random search button click event.
 * Redirects the browser to a random search results page with the selected filter.
 */
randomSearchButton.addEventListener('click', () => {
    window.location.href = `/search/random?filter=${encodeURIComponent(searchFilter.value)}`;
});

/**
 * Initializes the search input placeholder based on the current search filter value.
 */
updateSearchPlaceholder(searchFilter.value);