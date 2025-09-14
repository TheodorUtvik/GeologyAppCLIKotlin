package org.example.cli

import org.example.repository.EmployeeRepo

fun employeeMenu(repo: EmployeeRepo) {
    while (true) {
        println("\n=== Employee Menu ===")
        println("1. Add Employee")
        println("2. Update Employee")
        println("3. Delete Employee")
        println("4. List All Employees")
        println("5. Show Employee by ID")
        println("6. Sort by Last Name")
        println("7. Workers at Location")
        println("0. Back")

        when (readLine()?.toIntOrNull()) {
            1 -> {
                println("First name:"); val first = readLine().orEmpty()
                println("Last name:"); val last = readLine().orEmpty()
                println("Phone:"); val phone = readLine().orEmpty()
                println("Hourly wage:"); val wage = readLine()?.toDoubleOrNull() ?: 0.0
                val emp = repo.addEmployee(first, last, phone, wage)
                println("Added: $emp")
            }
            2 -> println("TODO: Update employee")
            3 -> println("TODO: Delete employee")
            4 -> repo.listAll().forEach { println(it) }
            5 -> {
                println("Enter ID:"); val id = readLine()?.toIntOrNull()
                val emp = id?.let { repo.getById(it) }
                println(emp ?: "Not found")
            }
            6 -> repo.sortByLastName().forEach { println(it) }
            7 -> {
                println("Enter location ID:"); val locId = readLine()?.toIntOrNull()
                if (locId != null) repo.getByLocation(locId).forEach { println(it) }
            }
            0 -> return
            else -> println("Invalid choice")
        }
    }
}
