// noinspection JSCheckFunctionSignatures

import { Router } from 'express';
import Chat from "../../db/models/chat.js";

const chats = Router();

const onlineUsers = new Map();

/**
 * @swagger
 * /api/chats/userStatus:
 *   get:
 *     summary: Get user status
 *     parameters:
 *       - in: query
 *         name: roomName
 *         required: true
 *         schema:
 *           type: string
 *       - in: query
 *         name: username
 *         required: true
 *         schema:
 *           type: string
 *     responses:
 *       200:
 *         description: User status
 *         content:
 *           application/json:
 *             schema:
 *               type: object
 *               properties:
 *                 status:
 *                   type: string
 *             examples:
 *               application/json:
 *                 value:
 *                   status: "online"
 */
/**
 * Get the online status of a user in a specific room.
 * @route GET /userStatus
 * @param {string} req.query.roomName - The name of the room.
 * @param {string} req.query.username - The username of the user.
 * @returns {Object} The online status of the user.
 */
chats.get("/userStatus", (req, res) => {
    const { roomName, username } = req.query;

    return res.json({
        status: (onlineUsers.has(roomName) && onlineUsers.get(roomName).has(username))
            ? "online"
            : "offline"
    });
})

/**
 * @swagger
 * /api/chats/userSetOnline:
 *   post:
 *     summary: Set user online
 *     requestBody:
 *       required: true
 *       content:
 *         application/json:
 *           schema:
 *             type: object
 *             properties:
 *               roomName:
 *                 type: string
 *               username:
 *                 type: string
 *     responses:
 *       200:
 *         description: User set online
 *       400:
 *         description: User already online
 *         content:
 *           application/json:
 *             examples:
 *               application/json:
 *                 value:
 *                   message: "The user is already online"
 */
/**
 * Set a user as online in a specific room.
 * @route POST /userSetOnline
 * @param {string} req.body.roomName - The name of the room.
 * @param {string} req.body.username - The username of the user.
 * @returns {void}
 */
chats.post("/userSetOnline", (req, res) => {
    const { roomName, username } = req.body;

    if (onlineUsers.has(roomName) && onlineUsers.get(roomName).has(username))
        res.status(400).send("The user is already online");

    if (!onlineUsers.has(roomName))
        onlineUsers.set(roomName, new Set());

    onlineUsers.get(roomName).add(username);
    return res.sendStatus(200);
})

/**
 * @swagger
 * /api/chats/userSetOffline:
 *   post:
 *     summary: Set user offline
 *     requestBody:
 *       required: true
 *       content:
 *         application/json:
 *           schema:
 *             type: object
 *             properties:
 *               roomName:
 *                 type: string
 *               username:
 *                 type: string
 *     responses:
 *       200:
 *         description: User set offline
 *         content:
 *           application/json:
 *             examples:
 *               success:
 *                 value:
 *                   message: "User set offline successfully"
 */
/**
 * Set a user as offline in a specific room.
 * @route POST /userSetOffline
 * @param {string} req.body.roomName - The name of the room.
 * @param {string} req.body.username - The username of the user.
 */
chats.post("/userSetOffline", (req, res) => {
    const { roomName, username } = req.body;

    try {
        onlineUsers.get(roomName).delete(username);

        if (onlineUsers.get(roomName).size === 0)
            onlineUsers.delete(roomName);
    } catch (e) {
        console.log(`The user ${username} is already offline.`)
    }

    return res.sendStatus(200);
})

/**
 * @swagger
 * /api/chats/loadMsg:
 *   get:
 *     summary: Load messages
 *     parameters:
 *       - in: query
 *         name: roomName
 *         required: true
 *         schema:
 *           type: string
 *       - in: query
 *         name: page
 *         schema:
 *           type: integer
 *           default: 0
 *     responses:
 *       200:
 *         description: Loaded messages
 *         content:
 *           application/json:
 *             schema:
 *               type: object
 *               properties:
 *                 messages:
 *                   type: array
 *                   items:
 *                     type: object
 *                 remainingToQuery:
 *                   type: integer
 *             examples:
 *               application/json:
 *                 value:
 *                   messages:
 *                     - room: "movie/1000010"
 *                       sender: "user1"
 *                       message: "Hello!"
 *                   remainingToQuery: 10
 *       500:
 *         description: Server error
 */
/**
 * Load messages from a specific room, in pages of 15 messages.
 * @route GET /loadMsg
 * @param {string} req.query.roomName - The name of the room.
 * @param {number} [req.query.page=0] - The page number for pagination.
 */
chats.get("/loadMsg", async (req, res) => {
    const { roomName, page = 0 } = req.query;
    const size = 15;

    try {
        const messages = await Chat
            .find({ room: roomName }, "-_id -__v", null)
            .skip(page * size)
            .limit(size)
            .sort({ date: -1 });

        const totalMessages = await Chat.countDocuments({ room: roomName });

        return res.json({
            messages,
            remainingToQuery: totalMessages - (parseInt(page) + 1) * size
        });
    } catch (error) {
        return res.status(500).send(error.message);
    }
});

/**
 * @swagger
 * /api/chats/insertMsg:
 *   post:
 *     summary: Insert message
 *     requestBody:
 *       required: true
 *       content:
 *         application/json:
 *           schema:
 *             type: object
 *             properties:
 *               room:
 *                 type: string
 *               sender:
 *                 type: string
 *               message:
 *                 type: string
 *     responses:
 *       201:
 *         description: Message inserted
 *         content:
 *           application/json:
 *             examples:
 *               application/json:
 *                 value:
 *                   room: "general"
 *                   sender: "user1"
 *                   message: "Hello!"
 *       500:
 *         description: Server error
 */
/**
 * Insert a new message into a specific room.
 * @route POST /insertMsg
 * @param {string} req.body.room - The name of the room.
 * @param {string} req.body.sender - The sender of the message.
 * @param {string} req.body.message - The content of the message.
 */
chats.post("/insertMsg", async (req, res) => {
    const { room, sender, message } = req.body;

    try {
        const newMessage = new Chat({
            room: room,
            sender: sender,
            message: message,
        });

        await newMessage.save();
        return res.status(201).json(newMessage);

    } catch (error) {
        console.log(error);
        return res.status(500).send(error.message);
    }
});

export default chats;