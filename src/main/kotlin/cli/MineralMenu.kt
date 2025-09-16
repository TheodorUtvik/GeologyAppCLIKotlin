package org.example.cli

import org.example.repository.MineralRepo
import org.example.service.MineralService

/**
 * Menu for managing minerals.
 * Provides options to add, update, delete, list, sort, filter, and search minerals.
 *
 * @param minRepo Repository for mineral data.
 * @param minService Service for mineral operations.
 */

fun mineralMenu(minRepo: MineralRepo, minService: MineralService) {
    /**
     * Main loop for the mineral menu.
     */
    while (true) {
        println("\n=== Mineral Menu ===")
        println("1. Add Mineral")
        println("2. Update Mineral")
        println("3. Delete Mineral")
        println("4. List All Minerals")
        println("5. Sort by Name")
        println("6. Filter by Name")
        println("7. Filter by Color")
        println("8. Filter by Fracture")
        println("9. Filter by Hardness Range")
        println("10. Search by Name")
        println("0. Back")

        /**
         * Handle user input for menu selection to activate repo/service methods.
         */
        when (readLine()?.toIntOrNull()) {
            1 -> {
                println("Enter name (or leave blank if unknown):")
                val name = readLine().takeUnless { it.isNullOrBlank() }
                println("Enter luster:")
                val luster = readLine()
                println("Enter color:")
                val color = readLine()
                println("Enter hardness (1.0–10.0, or blank if unknown):")
                val hardness = readLine()?.toDoubleOrNull()
                println("Enter fracture:")
                val fracture = readLine()
                try {
                    val m = minRepo.addMineral(name, luster, color, hardness, fracture)
                    println("Added: $m")
                } catch (e: IllegalArgumentException) {
                    println("Error: ${e.message}")
                }
            }

            2 -> {
                println("Enter ID to update:")
                val id = readLine()?.toIntOrNull()
                if (id != null) {
                    val mineral = minRepo.getById(id)
                    if (mineral == null) {
                        println("Not found.")
                    } else {
                        println("Current: $mineral")
                        println("New name (blank to skip):")
                        val name = readLine().takeUnless { it.isNullOrBlank() }
                        println("New luster:")
                        val luster = readLine()
                        println("New color:")
                        val color = readLine()
                        println("New hardness (blank to skip):")
                        val hardness = readLine()?.toDoubleOrNull()
                        println("New fracture:")
                        val fracture = readLine()
                        val updated = minRepo.updateMineral(id, name, luster, color, hardness, fracture)
                        println("Update success? $updated")
                    }
                }
            }

            3 -> {
                println("Enter ID to delete:")
                val id = readLine()?.toIntOrNull()
                if (id != null) {
                    val deleted = minRepo.deleteMineral(id)
                    println("Deleted? $deleted")
                }
            }

            /**
             * filtering methods use the MineralService
             */
            4 -> minRepo.listAll().forEach { println(it) }
            5 -> minService.sortByName().forEach { println(it) }
            6 -> { println("Enter name:"); val n = readLine().orEmpty(); minService.filterByName(n).forEach { println(it) } }
            7 -> { println("Enter color:"); val c = readLine().orEmpty(); minService.filterByColor(c).forEach { println(it) } }
            8 -> { println("Enter fracture:"); val f = readLine().orEmpty(); minService.filterByFracture(f).forEach { println(it) } }
            9 -> {
                println("Enter min hardness:"); val min = readLine()?.toDoubleOrNull() ?: 1.0
                println("Enter max hardness:"); val max = readLine()?.toDoubleOrNull() ?: 10.0
                minService.filterByHardness(min, max).forEach { println(it) }
            }
            10 -> { println("Enter name:"); val n = readLine().orEmpty(); println(minService.searchByName(n) ?: "Not found") }
            0 -> return
            else -> println("Invalid choice")
        }
    }
}
