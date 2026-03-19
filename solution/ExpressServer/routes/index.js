import { Router } from "express";

/**
 * Express router to handle the index route.
 * @type {Router}
 */
const indexRouter = Router();

/**
 * @swagger
 * /:
 *   get:
 *     summary: Render the index page
 *     responses:
 *       200:
 *         description: Successfully rendered the index page
 */

/**
 * Route serving index page.
 * @route GET /
 * @returns {undefined} Renders the index page with the specified layout.
 */
indexRouter.get('/', (_, res) => {
    return res.render('index', {
        layout: 'index',
    });
})

export default indexRouter;