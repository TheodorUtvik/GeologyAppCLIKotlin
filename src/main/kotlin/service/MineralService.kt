package org.example.service

import org.example.model.Mineral
import org.example.repository.MineralRepo

/**
 * Service class for managing minerals.
 * Provides methods to sort, filter, and search minerals.
 * Utilizes the MineralRepo for data access.
 */

class MineralService(private val repo: MineralRepo) {

    /**
     * Sorts the list of minerals by their name.
     * Minerals with null names are treated as empty strings for sorting purposes.
     * @return A list of minerals sorted by name.
     */
    fun sortByName(): List<Mineral> =
        repo.listAll().sortedBy { it.name ?: "" }

    /**
     * Filters minerals by name, returning those that contain the specified substring (case-insensitive).
     * @param name The substring to filter by.
     * @return A list of minerals whose names contain the specified substring.
     */
    fun filterByName(name: String): List<Mineral> =
        repo.listAll().filter { it.name?.contains(name, ignoreCase = true) == true }

    /**
     * Filters minerals by color, returning those that match the specified color (case-insensitive).
     * @param color The color to filter by.
     * @return A list of minerals that match the specified color.
     */
    fun filterByColor(color: String): List<Mineral> =
        repo.listAll().filter { it.color?.equals(color, ignoreCase = true) == true }

    /**
     * Filters minerals by fracture type, returning those that match the specified fracture (case-insensitive).
     * @param fracture The fracture type to filter by.
     * @return A list of minerals that match the specified fracture type.
     */
    fun filterByFracture(fracture: String): List<Mineral> =
        repo.listAll().filter { it.fracture?.equals(fracture, ignoreCase = true) == true }

    /**
     * Filters minerals by hardness range, returning those with hardness within the specified range.
     * Minerals with null hardness are excluded from the results.
     * @param min The minimum hardness value (inclusive).
     * @param max The maximum hardness value (inclusive).
     * @return A list of minerals with hardness within the specified range.
     */
    fun filterByHardness(min: Double, max: Double): List<Mineral> =
        repo.listAll().filter { it.hardness != null && it.hardness!! in min..max }

    /**
     * Searches for a mineral by its exact name (case-insensitive).
     * @param name The name of the mineral to search for.
     * @return The Mineral object if found, otherwise null.
     */
    fun searchByName(name: String): Mineral? =
        repo.listAll().find { it.name?.equals(name, ignoreCase = true) == true }
}
