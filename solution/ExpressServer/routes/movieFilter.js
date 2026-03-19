import { Router } from 'express';
import axios from "axios";

/**
 * Express router to handle the movieFilter route.
 * @type {Router}
 */
const movieFilterRouter = Router();

/**
 * @swagger
 * /movie:
 *   get:
 *     summary: Retrieve and render the page of movies filtered by country, genre, or release year.
 *     parameters:
 *       - in: query
 *         name: country
 *         schema:
 *           type: string
 *         description: The country to filter movies by.
 *       - in: query
 *         name: genre
 *         schema:
 *           type: string
 *         description: The genre to filter movies by.
 *       - in: query
 *         name: releaseYear
 *         schema:
 *           type: string
 *         description: The release year to filter movies by.
 *     responses:
 *       200:
 *         description: The rendered page of movies filtered by the specified criteria.
 *       500:
 *         description: Internal Server Error.
 */

/**
 * Retrieve and render the page of movies filtered by country, genre, or release year.
 *
 * @route GET /movie
 * @param {string} req.query.country - The country to filter movies by.
 * @param {string} req.query.genre - The genre to filter movies by.
 * @param {string} req.query.releaseYear - The release year to filter movies by.
 * @returns The rendered page of movies filtered by the specified criteria.
 */
movieFilterRouter.get("/", async (req, res) => {
    try {
        const { country, genre, releaseYear } = req.query;
        let description = " ";
        let value = " ";

        let filterParams = '';
        if (country) {
            filterParams += `country=${country}&`;
            value = "country";
            description = `All movies filtered by country = '${country}' `;
        }
        if (genre) {
            filterParams += `genre=${genre}&`;
            value = "genre";
            description = `All movies filtered by genre = '${genre}' `;
        }
        if (releaseYear) {
            filterParams += `releaseYear=${releaseYear}&`;
            value = "releaseYear";
            description = `All movies filtered by release year = '${releaseYear}' `;
        }

        const moviesWithFilter = await axios.get(`http://localhost:8080/api/movie/explore/movies?${filterParams}page=0&size=24`);

        res.render("movieFilter", {
            title: "Movies filtered by " + value,
            description: description,
            MoviesWithFilter: moviesWithFilter.data['movies'],
            remainingElements: moviesWithFilter.data['remainingElements'],
        });
    } catch (error) {
        const statusCode = error.response?.status ?? 500;

        return res.status(statusCode).render("errors", {
            layout: "empty",
            title: "Error",
            code: statusCode,
            message: error.message || "Internal Server Error",
        });
    }
});

export default movieFilterRouter;