package org.example.cli

import org.example.repository.EmployeeRepo
import org.example.repository.LocationRepo
import org.example.repository.MineralRepo
import org.example.service.MineralService

/**
 * Main menu for the CLI application.
 * Allows navigation to Employee, Location, and Mineral menus.
 */

fun mainMenu(
    empRepo: EmployeeRepo,
    locRepo: LocationRepo,
    minRepo: MineralRepo,
    minService: MineralService
) {
    while (true) {
        println("\n=== Main Menu ===")
        println("1. Employee Menu")
        println("2. Location Menu")
        println("3. Mineral Menu")
        println("0. Exit")

        when (readLine()?.toIntOrNull()) {
            1 -> employeeMenu(empRepo, locRepo)
            2 -> locationMenu(locRepo, minRepo)
            3 -> mineralMenu(minRepo, minService)
            0 -> {
                println("Exiting application. Goodbye!")
                return
            }
            else -> println("Invalid choice")
        }
    }
}
