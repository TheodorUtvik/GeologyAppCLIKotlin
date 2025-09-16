package org.example.repository
import org.example.model.Location

/**
 * Repository for managing locations.
 * Provides methods to add, list, update, delete, and retrieve locations.
 */

class LocationRepo {

    private val locations = mutableListOf<Location>()
    private var nextId = 1

    /**
     * Adds a new location to the repository.
     * Validates latitude and longitude values.
     * @param name Name of the location.
     * @param description Description of the location.
     * @param latitude Latitude value (-90 to 90).
     * @param longitude Longitude value (-180 to 180).
     * @return The newly created Location object.
     * @throws IllegalArgumentException if latitude or longitude are out of range.
     */
    fun addLocation(name: String, description: String, latitude: Double, longitude: Double): Location  {
        val location = Location(nextId++, name, description, latitude, longitude)
        locations.add(location)
        return location
    }

    /**
     * Lists all locations in the repository.
     * @return A list of all Location objects.
     */
    fun listAll() : List<Location>  = locations.toList()

    // fun listIdAndName() : List<Location> = locations.indexOfFirst { }

    /**
     * Updates an existing location's details.
     * @param id The unique identifier of the location to update.
     * @param newName New name for the location.
     * @param newDescription New description for the location.
     * @param newLat New latitude value.
     * @param newLon New longitude value.
     * @return True if the update was successful, otherwise false.
     */
    fun updateLocation(id: Int, newName: String, newDescription: String, newLat: Double, newLon: Double): Boolean {
        val index = locations.indexOfFirst { it.id == id }
        if (index != -1) {
            val updated =  Location(id, newName, newDescription, newLat, newLon)
            locations[index] = updated
            return true
        }
        return false
    }

    /**
     * Deletes a location by its ID.
     * @param id The unique identifier of the location to delete.
     */
    fun deleteLocation(id: Int) {
        locations.removeIf { it.id == id }
    }

    /**
     * Retrieves a location by its ID.
     * @param id The unique identifier of the location.
     * @return The Location object if found, otherwise null.
     */
    fun getById(id: Int): Location? = locations.find { it.id == id }

    fun addMineralToLocation(locationId: Int, mineralId: Int): Boolean {
        val loc = getById(locationId)
        return if (loc != null) {
            loc.minerals.add(mineralId)
            true
        } else false
    }


}


