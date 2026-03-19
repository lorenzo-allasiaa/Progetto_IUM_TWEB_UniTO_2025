import { Router } from "express";
import axios from "axios";

const searchRouter = Router();

/**
 * @swagger
 * /search:
 *   get:
 *     summary: Search for movies, people, or studios.
 *     parameters:
 *       - in: query
 *         name: query
 *         schema:
 *           type: string
 *         required: true
 *         description: The search query.
 *       - in: query
 *         name: filter
 *         schema:
 *           type: string
 *           enum: [all, movies, people, studios]
 *         required: true
 *         description: The filter to apply.
 *       - in: query
 *         name: match
 *         schema:
 *           type: string
 *         required: true
 *         description: The match type.
 *     responses:
 *       200:
 *         description: A list of search results.
 *       400:
 *         description: Bad request.
 *       500:
 *         description: Internal server error.
 */
/**
 * Handles search requests.
 * @param {Object} req - The request object.
 * @param {Object} req.query - The query parameters.
 * @param {string} req.query.query - The search query.
 * @param {string} req.query.filter - The filter to apply (all, movies, people, studios).
 * @param {string} req.query.match - The match type.
 * @param {Object} res - The response object.
 */
searchRouter.get("/", async (req, res) => {
    const { query, filter, match } = req.query;

    if (!query || !filter || !match)
        return res.sendStatus(400);

    try {
        let result;
        switch (filter) {
            case "all":
                result = await axios.get(`http://localhost:8080/api/search/${query}?page=0&size=5&match=${match}`);
                break;
            case "movies":
                result = await axios.get(`http://localhost:8080/api/search/movies/${query}?page=0&size=5&match=${match}`);
                break;
            case "people":
                result = await axios.get(`http://localhost:8080/api/search/people/${query}?page=0&size=5&match=${match}`);
                break;
            case "studios":
                result = await axios.get(`http://localhost:8080/api/search/studios/${query}?page=0&size=5&match=${match}`);
                break;
        }

        return res.render("search", {
            title: `Search - "${query}"`,
            searchQuery: query,
            searchFilter: filter,
            searchMatch: match,
            searchMovies: result.data["movies"],
            searchPeople: result.data["people"],
            searchStudios: result.data["studios"],
            remainingMoviesToQuery: result.data["remainingMoviesToQuery"] ?? 0,
            remainingPeopleToQuery: result.data["remainingPeopleToQuery"] ?? 0,
            remainingStudiosToQuery: result.data["remainingStudiosToQuery"] ?? 0
        });
    }
    catch (error) {
        const statusCode = error.response?.status ?? 500;

        return res.status(statusCode).render("errors", {
            layout: "empty",
            title: "Error",
            code: statusCode,
            message: error.message || "Internal Server Error",
        });
    }
});

/**
 * @swagger
 * /search/random:
 *   get:
 *     summary: Get a random movie, person, or studio.
 *     parameters:
 *       - in: query
 *         name: filter
 *         schema:
 *           type: string
 *           enum: [all, movies, people, studios]
 *         required: true
 *         description: The filter to apply.
 *     responses:
 *       302:
 *         description: Redirect to the random result.
 *       400:
 *         description: Bad request.
 *       500:
 *         description: Internal server error.
 */
/**
 * Handles random search requests.
 * @param {Object} req - The request object.
 * @param {Object} req.query - The query parameters.
 * @param {string} req.query.filter - The filter to apply (all, movies, people, studios).
 * @param {Object} res - The response object.
 */
searchRouter.get('/random', async (req, res) => {
    let { filter } = req.query;
    let originalFilter = filter;

    if (!filter)
        return res.sendStatus(400);

    if (filter === "all") {
        filter = ['movies', 'people', 'studios'][Math.floor(Math.random() * 3)];
    }

    try {
        const random = await axios.get(`http://localhost:8080/api/search/${filter}/random`);

        switch (filter) {
            case "movies":
                return res.redirect(`/movie/${random.data}?filter=${originalFilter}`);
            case "people":
                return res.redirect(`/person/${random.data}?filter=${originalFilter}`);
            case "studios":
                return res.redirect(`/studio/${random.data}?filter=${originalFilter}`);
        }

        return res.sendStatus(500);
    }
    catch (error) {
        return res.status(500).json({ message: error.message });
    }
})

export default searchRouter;