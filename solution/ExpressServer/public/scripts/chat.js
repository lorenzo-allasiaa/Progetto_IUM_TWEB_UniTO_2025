// noinspection JSUnresolvedReference

import displayError from "./error.js";

const socket = io();

let userName = null;
let roomName = null;

let chatMessagePage = 1;
let chatMessageFetching = false;

const WHERE_END = 0;
const WHERE_START = 1;

const chatMessages = document.getElementById("chat-messages");
const usernameForm = document.getElementById("username-form");
const sendMessageForm = document.getElementById("messagebox-form");
const userMessage = document.getElementById("chat-messagebox");

/**
 * Fetches chat messages from the server.
 * @returns {Promise<void>}
 */
async function fetchMessages() {
    if (chatMessageFetching)
        return;

    const scrollTop = chatMessages.scrollTop;
    const maxScrollTop = chatMessages.scrollHeight - chatMessages.clientHeight;
    const scrollPercentage = (scrollTop / maxScrollTop) * 100;

    if (scrollPercentage <= -80) {
        chatMessageFetching = true;
        try {
            const res = await axios.get(`http://localhost:3001/api/chats/loadMsg?roomName=${roomName}&page=${chatMessagePage++}`);
            for (const message of res.data['messages']) {
                addMessage(message, WHERE_END);
            }

            chatMessageFetching = res.data['remainingToQuery'] <= 0;
        }
        catch (e) {
            displayError(e.message);
            chatMessageFetching = false;
        }
    }
}

/**
 * Adds a message to the chat.
 * @param {Object} data - The message data.
 * @param {string} data.sender - The sender of the message.
 * @param {string} data.message - The message content.
 * @param {number} where - The position to add the message (WHERE_END or WHERE_START).
 */
function addMessage(data, where) {
    const html = `<div class="message ${data.sender === userName ? "sent" : "received"}">
        <h6 class="m-0">${data.sender}</h6>
        <p class="m-0">${data.message}</p>
    </div>`

    chatMessages.innerHTML = (where === WHERE_END)
        ? chatMessages.innerHTML + html
        : html + chatMessages.innerHTML;

    chatMessages.scrollTop = chatMessages.scrollHeight;
}

/**
 * Handles the scrollbar event to load additional messages when scrolled.
 */
chatMessages.addEventListener('scroll', fetchMessages, true);


/**
 * Event listener for the username form submission.
 * Prevents the default form submission behavior, retrieves the username and room name,
 * checks the user's status, and either joins the chat room or displays an error message.
 * @param {Event} e - The form submission event.
 */
usernameForm.addEventListener('submit', async (e) => {
    e.preventDefault();

    userName = document.getElementById("username-txb").value;
    const url = new URL(window.location.href).pathname.split('/');
    roomName = `${url[1]}/${url[2].split('?')[0]}`;

    try {
        const res = await axios.get(`http://localhost:3001/api/chats/userStatus?roomName=${roomName}&username=${userName}`);

        if (res.data['status'] === 'offline') {
            socket.emit("join", roomName, userName);
        } else {
            document.getElementById('chat-dbg-label').style.display = 'block';
        }
    }
    catch (e) {
        displayError(e.message);
    }
})

/**
 * Event listener for the send message form submission.
 * Prevents the default form submission behavior, emits the message to the server,
 * logs the message to the console, and clears the message input field.
 * @param {Event} e - The form submission event.
 */
sendMessageForm.addEventListener('submit', (e) => {
    e.preventDefault();
    socket.emit('message', { sender: userName, message: userMessage.value }, roomName);
    console.log({ sender: userName, message: userMessage.value })
    userMessage.value = "";
})

/**
 * Event listener for the 'joined' event.
 * When a user joins the chat room, it displays the chat messages, hides the username form,
 * scrolls to the bottom of the chat, and loads previous messages from the server.
 * @param {string} username - The username of the user who joined.
 */
socket.on('joined', async (username) => {
    if (username === document.getElementById("username-txb").value) {
        chatMessages.parentElement.classList.replace('d-none', 'd-flex');
        usernameForm.classList.replace('d-flex', 'd-none')
        chatMessages.scrollTop = chatMessages.scrollHeight;

        try {
            const loadedMessages = await axios.get(`http://localhost:3001/api/chats/loadMsg?roomName=${roomName}`);
            for (const message of loadedMessages.data['messages']) {
                addMessage(message, WHERE_END);
            }

            chatMessageFetching = loadedMessages.data['remainingToQuery'] <= 0;
        } catch (e) {
            displayError(e.message);
        }
    }
});

/**
 * Event listener for the 'messageReceived' event.
 * Adds the received message to the chat at the start.
 * @param {Object} data - The data of the received message.
 */
socket.on('messageReceived', function (data) {
    addMessage(data, WHERE_START);
})

/**
 * Event listener for the 'error' event.
 * Displays the specified error
 * @param {Object} data - The data containing the message of the error.
 */
socket.on('error', function (data) {
    displayError(data['message']);
})


/**
 * Event listener for the window's beforeunload event.
 * Emits a 'leave' event to the server when the user is about to leave the page,
 * indicating that the user is leaving the chat room.
 */
window.addEventListener("beforeunload", () => {
    if (userName !== null && roomName !== null)
        socket.emit("leave", roomName, userName);
})