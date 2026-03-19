import mongoose from "mongoose";

/**
 * Schema for the info about an oscar nomination.
 * @property {number} ceremony - The ceremony number.
 * @property {string} category - The category of the award.
 * @property {string} candidate - The candidate for the award.
 * @property {string} [movie] - The movie associated with the candidate.
 * @property {boolean} winner - Whether the candidate won the award.
 */
const oscarSchema = new mongoose.Schema(
    {
        ceremony: { type: Number, required: true },
        category: { type: String, required: true },
        candidate: { type: String, required: true },
        movie: String,
        winner: { type: Boolean, required: true }
    }
);

/**
 * Model for oscar nominations.
 */
const oscarModel = mongoose.model("Oscar", oscarSchema);

export default oscarModel;
