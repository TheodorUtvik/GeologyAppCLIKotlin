package org.example.model

/**
 * Data class representing a work shift.
 * - `dayOfWeek`: Day of the week for the shift (e.g., "Monday").
 * - `startTime`: Start time of the shift (e.g., "09:00").
 * - `endTime`: End time of the shift (e.g., "17:00").
 */

data class Shift(
    val dayOfWeek: String,     // could also use DayOfWeek
    val startTime: String,     // simplify as String for now (HH:mm)
    val endTime: String
)
