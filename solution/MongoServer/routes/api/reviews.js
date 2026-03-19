// noinspection JSCheckFunctionSignatures

import { Router } from 'express';
import Review from "../../db/models/review.js";

const reviews = Router();


/**
 * @swagger
 * /api/reviews/{movie}:
 *   get:
 *     summary: Retrieve reviews for a specific movie
 *     parameters:
 *       - in: path
 *         name: movie
 *         required: true
 *         schema:
 *           type: string
 *         description: The title of the movie
 *       - in: query
 *         name: page
 *         schema:
 *           type: integer
 *           default: 0
 *         description: The page number for pagination
 *       - in: query
 *         name: size
 *         schema:
 *           type: integer
 *           default: 10
 *         description: The number of reviews for page
 *     responses:
 *       200:
 *         description: A list of reviews
 *         content:
 *           application/json:
 *             schema:
 *               type: object
 *               properties:
 *                 reviews:
 *                   type: array
 *                   items:
 *                     type: object
 *                     properties:
 *                       critic_name:
 *                         type: string
 *                       top_critic:
 *                         type: boolean
 *                       publisher_name:
 *                         type: string
 *                       review_type:
 *                         type: string
 *                       review_score:
 *                         type: string
 *                       review_date:
 *                         type: string
 *                         format: date-time
 *                       review_content:
 *                         type: string
 *                 remainingToQuery:
 *                   type: integer
 *             example:
 *               reviews:
 *                 - critic_name: "Eric Eisenberg"
 *                   top_critic: false
 *                   publisher_name: "CinemaBlend"
 *                   review_type: "Rotten"
 *                   review_score: "2.5/5"
 *                   review_date: "2014-10-27T00:00:00.000Z"
 *                   review_content: "Nolan's aesthetically beautiful, large-scale sci-fi drama is admirable in its ideas and style, but lacking in its storytelling and execution."
 *               remainingToQuery: 354
 *       500:
 *         description: Internal server error
 */
/**
 * Get reviews for a specific movie.
 *
 * @route GET /:movie
 * @param {string} req.params.movie - The title of the movie.
 * @param {number} [req.query.page=0] - The page number for pagination.
 * @param {number} [req.query.size=10] - The number of reviews per page.
 *
 * @remarks The name of the movie is sanitized to prevent inconsistences between the datasets.
 */
reviews.get("/:movie", async (req, res) => {
    const { movie } = req.params;
    const { page = 0, size = 10 } = req.query;

    try {
        const sanitizedMovie = movie.replace(/[-:.\s]/g, '');
        const regexPattern = sanitizedMovie.split('').join('[-:.\\s]*');

        const totalReviews = await Review.countDocuments({
            movie_title: new RegExp(`^${regexPattern}$`, 'i')
        });

        const reviews = await Review
            .find(
                { movie_title: new RegExp(`^${regexPattern}$`, 'i') },
                "-_id -movie_title",
                null
            )
            .skip(page * size)
            .limit(size);

        return res.json({
            reviews,
            remainingToQuery: totalReviews - (parseInt(page) + 1) * parseInt(size)
        });
    } catch (error) {
        return res.status(500).send(error.message);
    }
});

export default reviews;
