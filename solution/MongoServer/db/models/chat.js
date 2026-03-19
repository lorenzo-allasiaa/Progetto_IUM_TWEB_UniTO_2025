import mongoose from "mongoose";

/**
 * Schema for messages through with the chat.
 * @property {string} message - The message content.
 * @property {string} sender - The sender of the message.
 * @property {string} room - The room where the message was sent
 * @property {Date} date - The date when the message was sent.
 * 
 * @remarks The room name is formatted as <type>/<id>, where <type> is either 'movie',
 * 'person' or 'studio', and <id> is the identifier of the entity (the movie id for a movie,
 * the person name for a person, and the studio name for a studio).
 */
const chatSchema = new mongoose.Schema(
    {
        message: { type: String, required: true },
        sender: { type: String, required: true },
        room: { type: String, required: true },
        date: { type: Date, default: Date.now },
    }
);

/**
 * Model for chat messages.
 */
const chatModel = mongoose.model("Chat", chatSchema, 'chats');

export default chatModel;