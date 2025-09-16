package org.example

import org.example.repository.LocationRepo
import org.example.repository.EmployeeRepo
import org.example.cli.locationMenu
import org.example.cli.employeeMenu
import org.example.cli.mineralMenu
import org.example.repository.MineralRepo

fun main() {
    // Repositories
    val locationRepo = LocationRepo()
    val employeeRepo = EmployeeRepo()
    val mineralRepo = MineralRepo()

    // Seed some data (optional – comment out later)
    locationRepo.addLocation("Oslo", "Capital", 59.91, 10.75)
    locationRepo.addLocation("Trondheim", "NTNU city", 63.43, 10.39)

    employeeRepo.addEmployee("Mille", "Kirkeberg", "123", 2221.2)
    employeeRepo.addEmployee("Theodor", "Utvik", "456", 32423.3)

    mineralRepo.addMineral("Quartz", "Vitreous", "Colorless", 7.0, "Conchoidal")
    mineralRepo.addMineral("Feldspar", "Vitreous", "White", 6.0, "Uneven")
    mineralRepo.addMineral("Garnet", "Vitreous/Resinous", "Red", 6.5, "Conchoidal")


    //println("=== Test Employee Menu ===")
    //employeeMenu(employeeRepo, locationRepo)

    // If you want to test locations instead:
    locationMenu(locationRepo, mineralRepo)

    //println("=== Mineral Repo ===")
    //mineralMenu(mineralRepo)
}
