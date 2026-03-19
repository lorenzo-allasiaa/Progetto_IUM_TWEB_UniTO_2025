import { Server } from 'socket.io';
import axios from 'axios';

/**
 * Sets up the Socket.IO server.
 * @param {Object} server - The HTTP server instance.
 * @returns {Server} The Socket.IO server instance.
 */
export default function setupSocketIo(server) {
    const io = new Server(server);

    io.on('connection', async (socket) => {
        /**
         * Event listener for joining a room.
         * @param {string} roomName - The name of the room to join.
         * @param {string} username - The username of the user joining the room.
         */
        socket.on('join', async (roomName, username) => {
            try {
                socket.join(roomName);
                await axios.post("http://localhost:3001/api/chats/userSetOnline", { roomName, username });
                io.sockets.to(roomName).emit('joined', username);
            } catch (e) {
                socket.emit('error', { message: 'Failed to join room. Please try again later.' });
            }
        });

        /**
         * Event listener for sending a message.
         * @param {Object} data - The message data.
         * @param {string} data.sender - The sender of the message.
         * @param {string} data.message - The message content.
         * @param {string} roomName - The name of the room to send the message to.
         */
        socket.on('message', async (data, roomName) => {
            try {
                await axios.post("http://localhost:3001/api/chats/insertMsg", { sender: data.sender, message: data.message, room: roomName });
                io.sockets.to(roomName).emit('messageReceived', data);
            } catch (e) {
                socket.emit('error', { message: 'Message could not be sent. Please try again.' });
            }
        });

        /**
         * Event listener for leaving a room.
         * @param {string} roomName - The name of the room to leave.
         * @param {string} username - The username of the user leaving the room.
         */
        socket.on('leave', async (roomName, username) => {
            try {
                await axios.post("http://localhost:3001/api/chats/userSetOffline", { roomName, username });
            } catch (e) {
                socket.emit('error', { message: 'Error leaving the room. Try again later.' });
            }
        });

    });

    return io;
}