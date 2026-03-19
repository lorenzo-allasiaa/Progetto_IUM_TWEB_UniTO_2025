import mongoose from "mongoose";

/**
 * Schema for a movie review.
 * @property {string} movie_title - The title of the movie being reviewed.
 * @property {string} [critic_name] - The name of the critic.
 * @property {boolean} [top_critic=false] - Whether the critic is a top critic.
 * @property {string} publisher_name - The name of the publisher.
 * @property {string} review_type - The type of the review, either "Fresh" or "Rotten".
 * @property {string} [review_score] - The score of the review.
 * @property {Date} review_date - The date of the review.
 * @property {string} [review_content] - The content of the review.
 */
const reviewSchema = new mongoose.Schema(
    {
        movie_title: { type: String, required: true },
        critic_name: String,
        top_critic: { type: Boolean, default: false },
        publisher_name: { type: String, required: true },
        review_type: { type: String, required: true, enumerable: ["Fresh", "Rotten"] },
        review_score: String,
        review_date: { type: Date, required: true },
        review_content: String,
    }
);

/**
 * Model for reviews.
 */
const reviewModel = mongoose.model("Review", reviewSchema, 'reviews');

export default reviewModel;