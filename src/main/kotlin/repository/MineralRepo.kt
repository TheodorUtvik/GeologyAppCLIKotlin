package org.example.repository

import org.example.model.Mineral

/**
 * Repository for managing minerals.
 * Provides methods to add, list, get, update, and delete minerals.
 */

class MineralRepo {
    private val minerals = mutableListOf<Mineral>()
    private var nextId = 1

    /**
     * Adds a new mineral to the repository.
     * Validates hardness value if provided.
     * @param name Name of the mineral (nullable).
     * @param luster Luster of the mineral (nullable).
     * @param color Color of the mineral (nullable).
     * @param hardness Hardness value (1.0 to 10.0, or null).
     * @param fracture Fracture type (nullable).
     * @return The newly created Mineral object.
     * @throws IllegalArgumentException if hardness is out of range.
     */
    fun addMineral(name: String?, luster: String?, color: String?, hardness: Double?, fracture: String?): Mineral {
        require(hardness == null || (hardness in 1.0..10.0)) { "Hardness must be 1.0–10.0 or null" }
        val mineral = Mineral(nextId++, name, luster, color, hardness, fracture)
        minerals.add(mineral)
        return mineral
    }

    /**
     * Lists all minerals in the repository.
     * @return A list of all Mineral objects.
     */
    fun listAll(): List<Mineral> = minerals.toList()

    /**
     * Retrieves a mineral by its ID.
     * @param id The unique identifier of the mineral.
     * @return The Mineral object if found, otherwise null.
     */
    fun getById(id: Int): Mineral? = minerals.find { it.id == id }

    /**
     * Updates an existing mineral's details.
     * Validates hardness value if provided.
     * @param id The unique identifier of the mineral to update.
     * @param name New name (nullable).
     * @param luster New luster (nullable).
     * @param color New color (nullable).
     * @param hardness New hardness value (1.0 to 10.0, or null).
     * @param fracture New fracture type (nullable).
     * @return True if the update was successful, otherwise false.
     * @throws IllegalArgumentException if hardness is out of range.
     */
    fun updateMineral(id: Int, name: String?, luster: String?, color: String?, hardness: Double?, fracture: String?): Boolean {
        val index = minerals.indexOfFirst { it.id == id }
        if (index != -1) {
            require(hardness == null || (hardness in 1.0..10.0)) { "Hardness must be 1.0–10.0 or null" }
            minerals[index] = minerals[index].copy(
                name = name,
                luster = luster,
                color = color,
                hardness = hardness,
                fracture = fracture
            )
            return true
        }
        return false
    }

    /**
     * Deletes a mineral by its ID.
     * @param id The unique identifier of the mineral to delete.
     * @return True if a mineral was deleted, otherwise false.
     */
    fun deleteMineral(id: Int): Boolean = minerals.removeIf { it.id == id }
}
