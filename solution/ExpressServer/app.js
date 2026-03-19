// noinspection JSUnresolvedReference

import express from 'express';

import handlebarsEngine from './modules/handlebarsEngine.js'
import setupSocketIo from "./modules/socketIo.js";

import http from 'http';

import indexRouter from "./routes/index.js";
import personRouter from "./routes/person.js";
import movieRouter from "./routes/movie.js";
import searchRouter from "./routes/search.js";
import studioRouter from "./routes/studio.js";
import movieFilterRouter from "./routes/movieFilter.js";
import swaggerUi from 'swagger-ui-express';
import swaggerJsdoc from 'swagger-jsdoc';

import dotenv from 'dotenv';
dotenv.config();

// Initialize app
const app = express();
const port = process.env.PORT;

const server = http.createServer(app);

setupSocketIo(server);

// Setup app rendering engine
app.engine('handlebars', handlebarsEngine);

// App settings
app.set('view engine', 'handlebars');
app.set('views', "./views");

// Setup middleware
app.use(express.urlencoded({ extended: true }));
app.use(express.static("./public"));
app.use(express.json());

const swaggerDefinition = {
    openapi: "3.0.0",
    info: {
        title: "Movie DB",
        version: "1.0.0",
        description: "A website to explore movies, actors, crews and studios.",
    },
    servers: [
        {
            url: "http://localhost:3000",
            description: "Main server "
        }
    ]
}

const swaggerSpec = swaggerJsdoc({
    swaggerDefinition,
    apis: ["./routes/*.js"]
})
app.use("/api-docs", swaggerUi.serve, swaggerUi.setup(swaggerSpec));

app.use("/", indexRouter);
app.use("/person", personRouter);
app.use("/movie", movieRouter);
app.use("/search", searchRouter);
app.use("/studio", studioRouter);
app.use("/explore/movies", movieFilterRouter);

// Fall back route
app.all('*', (req, res, next) => {
    const error = new Error(`Cannot GET ${req.originalUrl}`);
    error.status = 404;
    next(error);
});

// Error handler
app.use((err, req, res, _) => {
    const statusCode = err.status ?? 500;

    return res.status(statusCode).render("errors", {
        layout: "empty",
        title: "Error",
        code: statusCode,
        message: err.message ?? "Internal Server Error",
    });
});

// Starts the server
server.listen(port, () => {
    console.log(`Listening on port http://localhost:${port}`);
});