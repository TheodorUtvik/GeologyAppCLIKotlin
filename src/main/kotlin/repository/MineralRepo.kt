package org.example.repository

import org.example.model.Mineral

class MineralRepo {
    private val minerals = mutableListOf<Mineral>()
    private var nextId = 1

    fun addMineral(name: String?, luster: String?, color: String?, hardness: Double?, fracture: String?): Mineral {
        require(hardness == null || (hardness in 1.0..10.0)) { "Hardness must be 1.0–10.0 or null" }
        val mineral = Mineral(nextId++, name, luster, color, hardness, fracture)
        minerals.add(mineral)
        return mineral
    }

    fun listAll(): List<Mineral> = minerals.toList()

    fun getById(id: Int): Mineral? = minerals.find { it.id == id }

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

    fun deleteMineral(id: Int): Boolean = minerals.removeIf { it.id == id }

    // Sorting, filtering, searching
    fun sortByName(): List<Mineral> = minerals.sortedBy { it.name ?: "" }

    fun filterByName(name: String): List<Mineral> =
        minerals.filter { it.name?.contains(name, ignoreCase = true) == true }

    fun filterByColor(color: String): List<Mineral> =
        minerals.filter { it.color?.equals(color, ignoreCase = true) == true }

    fun filterByFracture(fracture: String): List<Mineral> =
        minerals.filter { it.fracture?.equals(fracture, ignoreCase = true) == true }

    fun filterByHardness(min: Double, max: Double): List<Mineral> =
        minerals.filter { it.hardness != null && it.hardness!! in min..max }

    fun searchByName(name: String): Mineral? =
        minerals.find { it.name?.equals(name, ignoreCase = true) == true }
}
