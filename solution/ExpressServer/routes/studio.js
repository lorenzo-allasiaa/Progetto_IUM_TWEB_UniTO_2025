import { Router } from "express";
import axios from "axios";

/**
 * The `/studio` express router to handle studio-related operations.
 */
const studioRouter = Router();

/**
 * @swagger
 * /studio/{name}:
 *   get:
 *     summary: Retrieve and render the page of a studio by the name of the studio.
 *     parameters:
 *       - in: path
 *         name: name
 *         required: true
 *         schema:
 *           type: string
 *         description: The studio's name.
 *       - in: query
 *         name: query
 *         schema:
 *           type: string
 *         description: The previous search query.
 *       - in: query
 *         name: filter
 *         schema:
 *           type: string
 *         description: The previous search filter.
 *     responses:
 *       200:
 *         description: The rendered page of the studio with all the movies produced by the studio.
 *       404:
 *         description: A studio with the specified name cannot be found.
 *       500:
 *         description: Internal Server Error.
 */

/**
 * Retrieve and renders the page of a studio by the name of the studio.
 *
 * @route GET /studio/:name
 * @param {Object} req - The request object.
 * @param {string} req.params.name - The studio's name.
 * @param {Object} req.query - The query parameters.
 * @param {string} req.query.query - The previous search query.
 * @param {string} req.query.filter - The previous search filter.
 * @param {Object} res - The response object.
 * @returns The rendered page of the studio with all the movies produced by the studio.
 */
studioRouter.get('/:name', async (req, res) => {
    const { query, filter } = req.query;

    try {
        const studioInfo = await axios.get(`http://localhost:8080/api/studios/${req.params['name']}`);
        res.render("studio", {
            docHasChat: true,
            title: req.params['name'],
            searchQuery: query,
            searchFilter: filter,
            moviesOfTheStudio: studioInfo.data["movies"],
            remainingElements: studioInfo.data["remainingElementsPage"],
        });
    }
    catch (error) {
        const statusCode = error.response?.status ?? 500;

        if (statusCode === 404) {
            error.message = `A studio with the name ${req.params['name']} cannot be found`;
        }

        return res.status(statusCode).render("errors", {
            layout: "empty",
            title: "Error",
            code: statusCode,
            message: error.message || "Internal Server Error",
        });
    }
});

export default studioRouter;