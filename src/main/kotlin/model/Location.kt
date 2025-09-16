package org.example.model

/**
 * Data class representing a geographical location.
 * - `id`: Unique identifier for the location.
 * - `name`: Name of the location.
 * - `description`: Description of the location.
 * - `latitude`: Latitude coordinate (-90 to 90).
 * - `longitude`: Longitude coordinate (-180 to 180).
 * - `minerals`: List of mineral IDs found at this location.
 *
 * Latitude and longitude are validated to ensure they fall within acceptable ranges.
 */

data class Location  (
    val id : Int,
    var name : String,
    var description : String,
    val latitude : Double,
    val longitude : Double,
    val minerals: MutableList<Int> = mutableListOf()
) {
    /**
     * Initializer block to validate latitude and longitude.
     * Throws IllegalArgumentException if values are out of range.
     */
    init {
        require(latitude in -90.0..90.0) {"latitude must be between -90 and 90.0..90.0"}
        require(longitude in -180.0..180.0) {"longitude must be between -180 and 90.0..180.0"}
    }
}

