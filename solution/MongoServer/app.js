import express from 'express';
import cors from 'cors';
import dotenv from 'dotenv';
dotenv.config();
import { movieDatabaseConnect } from "./db/movie.js";
import reviewsRouter from "./routes/api/reviews.js";
import oscarsRouter from "./routes/api/oscars.js";
import chatRouter from "./routes/api/chats.js";
import swaggerUi from 'swagger-ui-express';
import swaggerJsdoc from 'swagger-jsdoc';

// Initialize app
const app = express();
const port = process.env.PORT;

// Setup database
await movieDatabaseConnect();

const corsOptions = {
    origin: "http://localhost:3000",
    methods: "GET,POST,PUT,DELETE",
    allowedHeaders: "Content-Type,Authorization",
};

app.use(cors(corsOptions));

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
            url: "http://localhost:3001",
            description: "Express server link with MongoDB ",
        }
    ]
}

const swaggerSpec = swaggerJsdoc({
    swaggerDefinition,
    apis: ["./routes/api/*.js"]
})

app.use("/api-docs", swaggerUi.serve, swaggerUi.setup(swaggerSpec));

app.use('/api/reviews', reviewsRouter);
app.use('/api/oscars', oscarsRouter);
app.use('/api/chats', chatRouter);

// Starts the server
app.listen(port, () => {
    console.log(`MongoDB server listening on port http://localhost:${port}`);
});