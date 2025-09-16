package org.example.service

import org.example.model.Mineral
import org.example.repository.MineralRepo

class MineralService(private val repo: MineralRepo) {

    fun sortByName(): List<Mineral> =
        repo.listAll().sortedBy { it.name ?: "" }

    fun filterByName(name: String): List<Mineral> =
        repo.listAll().filter { it.name?.contains(name, ignoreCase = true) == true }

    fun filterByColor(color: String): List<Mineral> =
        repo.listAll().filter { it.color?.equals(color, ignoreCase = true) == true }

    fun filterByFracture(fracture: String): List<Mineral> =
        repo.listAll().filter { it.fracture?.equals(fracture, ignoreCase = true) == true }

    fun filterByHardness(min: Double, max: Double): List<Mineral> =
        repo.listAll().filter { it.hardness != null && it.hardness!! in min..max }

    fun searchByName(name: String): Mineral? =
        repo.listAll().find { it.name?.equals(name, ignoreCase = true) == true }
}
