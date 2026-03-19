import axios from "axios";

import { Router } from 'express';

/**
 * Express router to handle the movie route.
 * @type {Router}
 */
const movieRouter = Router();

/**
 * @swagger
 * /movie/{movieId}:
 *   get:
 *     summary: Retrieve and render the page of a movie by its ID.
 *     parameters:
 *       - in: path
 *         name: movieId
 *         required: true
 *         schema:
 *           type: string
 *         description: The unique identifier of the movie.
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
 *         description: The rendered page of the movie with the specified movieId.
 *       404:
 *         description: Movie not found.
 *       500:
 *         description: Internal Server Error.
 */

/**
 * Retrieve and renders the page of a movie by its ID.
 *
 * @route GET /movie/:movieId
 * @param {Object} req - The request object.
 * @param {Object} req.params - The request parameters.
 * @param {string} req.params.movieId - The unique identifier of the movie.
 * @param {Object} req.query - The query parameters.
 * @param {string} req.query.query - The previous search query.
 * @param {string} req.query.filter - The previous search filter.
 * @param {Object} res - The response object.
 * @returns The rendered page of the movie with the specified movieId.
 */
movieRouter.get('/:movieId', async (req, res) => {
    const { query, filter } = req.query;

    try {
        const movieInfo = await axios.get(`http://localhost:8080/api/movie/${req.params['movieId']}`)
        const oscars = await axios.get(`http://localhost:3001/api/oscars/movie/${movieInfo.data["name"]}`)
        const reviews = await axios.get(`http://localhost:3001/api/reviews/${movieInfo.data["name"]}?page=0&size=5`)

        res.render('movie', {
            docHasChat: true,
            title: `${movieInfo.data["name"]} (${movieInfo.data["releaseYear"]})`,
            additionalCss: ['movie'],
            searchQuery: query,
            searchFilter: filter,
            movieName: movieInfo.data["name"],
            movieReleaseYear: movieInfo.data["releaseYear"],
            movieCountries: movieInfo.data["countries"],
            movieDuration: movieInfo.data["duration"],
            moviePosterImageUrl: movieInfo.data["posterImageUrl"] ?? "/images/poster-not-found.png",
            movieTagline: movieInfo.data["tagline"],
            movieDescription: movieInfo.data["description"],
            movieRating: movieInfo.data["rating"],
            movieGenres: movieInfo.data["genres"],
            movieActors: movieInfo.data["actorCollection"],
            movieDirection: movieInfo.data["direction"],
            movieScreenplay: movieInfo.data["screenplay"],
            movieProduction: movieInfo.data["production"],
            movieCrew: movieInfo.data["crew"],
            movieStudios: movieInfo.data["studios"],
            movieLanguages: movieInfo.data["languages"],
            movieThemes: movieInfo.data["themes"],
            movieReleases: movieInfo.data["releases"],
            movieOscars: Object.keys(oscars.data).length === 0 || oscars.data["year"] !== movieInfo.data["releaseYear"] + 1 ? undefined : oscars.data,
            movieReviews: Object.keys(reviews.data).length === 0 ? undefined : reviews.data,
        });

    } catch (error) {
        const statusCode = error.response?.status ?? 500;

        if (statusCode === 404) {
            error.message = `A movie with the id ${req.params['movieId']} cannot be found`;
        }

        return res.status(statusCode).render("errors", {
            layout: "empty",
            title: "Error",
            code: statusCode,
            message: error.message || "Internal Server Error",
        });
    }
});

export default movieRouter;