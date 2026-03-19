import { Router } from "express";
import axios from "axios";

/**
 * The `/person` express router to handle person-related operations.
 */
const personRouter = Router();

/**
 * @swagger
 * /person/{name}:
 *   get:
 *     summary: Retrieve and render the page of a person by name.
 *     parameters:
 *       - in: path
 *         name: name
 *         required: true
 *         description: The person's name.
 *         schema:
 *           type: string
 *       - in: query
 *         name: query
 *         required: false
 *         description: The previous search query.
 *         schema:
 *           type: string
 *       - in: query
 *         name: filter
 *         required: false
 *         description: The previous search filter.
 *         schema:
 *           type: string
 *     responses:
 *       200:
 *         description: The rendered page of the person with all the movies they acted in or were in the crew.
 *       404:
 *         description: A person with the specified name cannot be found.
 *       500:
 *         description: Internal Server Error.
 */

/**
 * Retrieve and renders the page of a person by name.
 *
 * @route GET /person/:name
 * @param {Object} req.params - The request parameters.
 * @param {string} req.params.name - The person's name.
 * @param {Object} req.query - The query parameters.
 * @param {string} req.query.query - The previous search query.
 * @param {string} req.query.filter - The previous search filter.
 * @param {Object} res - The response object.
 * @returns The rendered page of the person with all the movies he acted in or was in the crew.
 */
personRouter.get('/:name', async (req, res) => {
    const { query, filter } = req.query;

    try {
        const actorInfo = await axios.get(`http://localhost:8080/api/person/${req.params['name']}`);
        const oscars = await axios.get(`http://localhost:3001/api/oscars/awards/${req.params['name']}`);
        res.render("person", {
            docHasChat: true,
            title: req.params['name'],
            searchQuery: query,
            searchFilter: filter,
            personName: actorInfo.data["name"],
            MoviesWithRoleMovie: actorInfo.data["rolesAsActor"],
            MoviesWithRoleCrew: actorInfo.data["rolesAsCrewMember"],
            remainingElementsInActor: actorInfo.data["remainingElementsPageActor"],
            remainingElementsInCrew: actorInfo.data["remainingElementsPageCrew"],
            actorOscars: Object.keys(oscars.data).length === 0 ? undefined : oscars.data,
        });

    }
    catch (error) {
        const statusCode = error.response?.status ?? 500;

        if (statusCode === 404) {
            error.message = `A person with the name ${req.params['name']} cannot be found`;
        }

        return res.status(statusCode).render("errors", {
            layout: "empty",
            title: "Error",
            code: statusCode,
            message: error.message || "Internal Server Error",
        });
    }
});

export default personRouter;