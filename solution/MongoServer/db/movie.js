import mongoose from "mongoose";

/**
 * The url to the MongoDB movie database.
 */
const url = "mongodb://localhost:27017/movie";

/**
 * Connects to the MongoDB movie database.
 * The connection object if successful, otherwise {@code null}
 */
export async function movieDatabaseConnect() {
    try {
        const connection = await mongoose.connect(url);
        console.log("MongoDB connected");
        return connection;
    } catch (err) {
        console.error(err);
        process.exit(1);
    }
}