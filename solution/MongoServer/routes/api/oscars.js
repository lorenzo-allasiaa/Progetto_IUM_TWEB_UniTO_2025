// noinspection JSUnresolvedReference

import { Router } from 'express';
import Oscar from "../../db/models/oscar.js";
import OscarCeremony from "../../db/models/oscar_ceremony.js";

const oscars = Router();

/**
 * @swagger
 * /api/oscars/awards/{name}:
 *   get:
 *     summary: Get all winning Oscars for a candidate
 *     parameters:
 *       - in: path
 *         name: name
 *         required: true
 *         schema:
 *           type: string
 *         description: Name of the candidate
 *     responses:
 *       200:
 *         description: A list of winning Oscars
 *         content:
 *           application/json:
 *             schema:
 *               type: array
 *               items:
 *                 type: object
 *                 properties:
 *                   movie:
 *                     type: string
 *                   category:
 *                     type: string
 *             examples:
 *               application/json:
 *                 value:
 *                   - movie: "The Godfather"
 *                     category: "ACTOR IN A LEADING ROLE"
 *       500:
 *         description: Internal server error
 */
/**
 * Get all winning Oscars for a given candidate.
 * @route GET /awards/:name
 * @param {string} req.params.name - The name of the candidate.
 */
oscars.get("/awards/:name", async (req, res) => {
    const { name } = req.params;

    try {
        const oscars = await Oscar.find({ candidate: name, winner: true }, "movie category -_id", null);
        return res.json(oscars);
    } catch (error) {
        return res.status(500).send(error.message);
    }
});

/**
 * @swagger
 * /api/oscars/movie/{name}:
 *   get:
 *     summary: Get Oscar details for a movie
 *     parameters:
 *       - in: path
 *         name: name
 *         required: true
 *         schema:
 *           type: string
 *         description: Name of the movie
 *     responses:
 *       200:
 *         description: Oscar details for the movie
 *         content:
 *           application/json:
 *             schema:
 *               type: object
 *               properties:
 *                 ceremony:
 *                   type: string
 *                 year:
 *                   type: integer
 *                 oscars:
 *                   type: array
 *                   items:
 *                     type: object
 *                     properties:
 *                       category:
 *                         type: string
 *                       candidate:
 *                         type: string
 *                       winner:
 *                         type: boolean
 *             example:
 *               ceremony: 87
 *               year: 2015
 *               oscars:
 *                 - category: "MUSIC (Original Score)"
 *                   candidate: "Hans Zimmer"
 *                   winner: false
 *                 - category: "PRODUCTION DESIGN"
 *                   candidate: "Production Design: Nathan Crowley; Set Decoration: Gary Fettis"
 *                   winner: false
 *                 - category: "SOUND EDITING"
 *                   candidate: "Richard King"
 *                   winner: false
 *                 - category: "SOUND MIXING"
 *                   candidate: "Gary A. Rizzo, Gregg Landaker and Mark Weingarten"
 *                   winner: false
 *                 - category: "VISUAL EFFECTS"
 *                   candidate: "Paul Franklin, Andrew Lockley, Ian Hunter and Scott Fisher"
 *                   winner: true
 *       500:
 *         description: Internal server error
 */
/**
 * Get Oscar nominations and ceremony info for a given movie.
 * @route GET /movie/:name
 * @param {string} req.params.name - The name of the movie.
 *
 * @remarks The name of the movie is sanitized to prevent inconsistences between the datasets.
 */
oscars.get("/movie/:name", async (req, res) => {
    const { name } = req.params;

    try {
        const sanitizedMovie = name.replace(/[-:.\s]/g, '');
        const regexPattern = sanitizedMovie.split('').join('[-:.\\s]*');

        const oscars = await Oscar.find(
            { movie: new RegExp(`^${regexPattern}$`, 'i') },
            "-_id -movie",
            null
        );

        if (oscars.length > 0) {
            const oscarCeremony = await OscarCeremony.findOne(
                { ceremony: oscars[0].ceremony },
                "-_id",
                null
            );

            return res.json({
                ceremony: oscarCeremony.ceremony,
                year: oscarCeremony.year,
                oscars: oscars.map(o => ({
                    category: o.category,
                    candidate: o.candidate,
                    winner: o.winner
                }))
            });
        }

        return res.json({});
    } catch (error) {
        return res.status(500).send(error.message);
    }
});

export default oscars;