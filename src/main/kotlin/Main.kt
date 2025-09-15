package org.example

import org.example.repository.LocationRepo
import org.example.repository.EmployeeRepo
import org.example.cli.locationMenu
import org.example.cli.employeeMenu

fun main() {
    // Repositories
    val locationRepo = LocationRepo()
    val employeeRepo = EmployeeRepo()

    // Seed some data (optional – comment out later)
    locationRepo.addLocation("Oslo", "Capital", 59.91, 10.75)
    locationRepo.addLocation("Trondheim", "NTNU city", 63.43, 10.39)
    employeeRepo.addEmployee("Mille", "Kirkeberg", "123", 2221.2)
    employeeRepo.addEmployee("Theodor", "Utvik", "456", 32423.3)

    println("=== Test Employee Menu ===")
    employeeMenu(employeeRepo, locationRepo)

    // If you want to test locations instead:
    // locationMenu(locationRepo)
}
