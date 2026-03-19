import mongoose from "mongoose";

/**
 * Schema for the info of an oscar ceremony.
 * @property {number} ceremony - The ceremony number.
 * @property {number} year - The year of the ceremony.
 */
const oscarCeremonySchema = new mongoose.Schema({
    ceremony: { type: Number, required: true },
    year: { type: Number, required: true }
});

/**
 * Model for oscar ceremonies.
 */
const oscarCeremonyModel = mongoose.model('OscarCeremony', oscarCeremonySchema, "oscar_ceremonies");

export default oscarCeremonyModel;