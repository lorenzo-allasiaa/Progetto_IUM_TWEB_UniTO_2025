const errorDiv = document.getElementById("alert-error");
const errorText = document.getElementById("alert-error-text");

let hideTimeout;

/**
 * Displays an error message in a designated error div element.
 * If an error message is already being displayed, it will reset the timer and display the new message after a short delay.
 * @param {string} text - The error message to display.
 */
export default function displayError(text) {
    if (errorDiv.classList.contains('show')) {
        clearTimeout(hideTimeout);
        errorDiv.classList.remove('show');
        setTimeout(() => displayError(text), 200);
        return;
    }

    errorText.innerText = text;
    errorDiv.classList.add("show");
    hideTimeout = setTimeout(() => {
        errorDiv.classList.remove("show");
    }, 5000);
}
