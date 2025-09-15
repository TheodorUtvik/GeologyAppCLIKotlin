package org.example.repository
import org.example.model.Location

/**
 * CRUD for location
 * - add
 * - listAll
 * - delete
 * - update
 */

class LocationRepo {

    private val locations = mutableListOf<Location>()
    private var nextId = 1


    fun addLocation(name: String, description: String, latitude: Double, longitude: Double): Location  {
        val location = Location(nextId++, name, description, latitude, longitude)
        locations.add(location)
        return location
    }

    fun listAll() : List<Location>  = locations.toList()

    // fun listIdAndName() : List<Location> = locations.indexOfFirst { }

    fun updateLocation(id: Int, newName: String, newDescription: String, newLat: Double, newLon: Double): Boolean {
        val index = locations.indexOfFirst { it.id == id }
        if (index != -1) {
            val updated =  Location(id, newName, newDescription, newLat, newLon)
            locations[index] = updated
            return true
        }
        return false
    }

    fun deleteLocation(id: Int) {
        locations.removeIf { it.id == id }
    }

    fun getById(id: Int): Location? = locations.find { it.id == id }

    fun addMineralToLocation(locationId: Int, mineralId: Int): Boolean {
        val loc = getById(locationId)
        return if (loc != null) {
            loc.minerals.add(mineralId)
            true
        } else false
    }


}


