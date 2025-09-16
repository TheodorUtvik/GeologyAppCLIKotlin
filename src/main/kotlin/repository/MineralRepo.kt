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
}
