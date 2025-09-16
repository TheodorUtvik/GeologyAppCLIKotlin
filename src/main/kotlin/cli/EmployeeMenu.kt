package org.example.cli

import org.example.model.Employee
import org.example.model.Shift
import org.example.repository.EmployeeRepo
import org.example.repository.LocationRepo
import org.example.service.PayrollService

/**
 * Menu for managing employees in a CLI application.
 * Allows adding, updating, deleting, listing, and assigning locations/shifts to employees.
 * Also includes payroll calculations.
 *
 * @param empRepo Repository for employee data.
 * @param locRepo Repository for location data.
 */


fun employeeMenu(empRepo: EmployeeRepo, locRepo: LocationRepo) {

    val payroll = PayrollService()

    /**
     * Main loop for the employee menu.
     */
    while (true) {
        println("\n=== Employee Menu ===")
        println("1. Add Employee")
        println("2. Update Employee")
        println("3. Delete Employee")
        println("4. List All Employees")
        println("5. Show Employee by ID")
        println("6. Sort by Last Name")
        println("7. Assign Location to Employee")
        println("8. Assign Shift to Employee")
        println("9. Calculate paycheck for employee")
        println("10. Calculate paycheck for all employees")
        println("0. Back")

        /**
         * Handle user input for menu selection to activate repo methods.
         */
        when (readLine()?.toIntOrNull()) {
            1 -> {
                println("First name:"); val first = readLine().orEmpty()
                println("Last name:"); val last = readLine().orEmpty()
                println("Phone:"); val phone = readLine().orEmpty()
                println("Hourly wage:"); val wage = readLine()?.toDoubleOrNull() ?: 0.0

                // Show available locations
                val allLocations = locRepo.listAll()
                if (allLocations.isNotEmpty()) {
                    println("Available Locations:")
                    allLocations.forEach { println("ID=${it.id}, ${it.name}") }
                    println("Enter location IDs (comma-separated), or leave blank for none:")
                    val emp = empRepo.addEmployee(first, last, phone, wage)
                    println("Added: $emp")
                } else {
                    println("No locations exist yet — employee will have no assigned location.")
                    val emp = empRepo.addEmployee(first, last, phone, wage)
                    println("Added: $emp")
                }
            }

            2 -> { // Update
                println("Enter ID to update:")
                val id = readLine()?.toIntOrNull()
                if (id != null) {
                    val emp = empRepo.getById(id)
                    if (emp == null) {
                        println("No employee found with ID $id")
                    } else {
                        println("Current: $emp")
                        println("New first name:"); val newFirst = readLine().orEmpty()
                        println("New last name:"); val newLast = readLine().orEmpty()
                        println("New phone:"); val newPhone = readLine().orEmpty()
                        println("New hourly wage:"); val newWage = readLine()?.toDoubleOrNull() ?: emp.hourlyWage
                        val updated = empRepo.updateEmployee(id, newFirst, newLast, newPhone, newWage)
                        println("Update success? $updated")
                    }
                }
            }

            3 -> { // Delete
                println("Enter ID to delete:")
                val id = readLine()?.toIntOrNull()
                if (id != null) {
                    val deleted = empRepo.deleteEmployee(id)
                    println("Deleted? $deleted")
                }
            }

            4 -> { // List all
                val all = empRepo.listAll()
                if (all.isEmpty()) {
                    println("No employees found.")
                } else {
                    all.forEach { printEmployee(it, locRepo) } // pretty-print with location names
                }
            }


            5 -> { // Show by ID
                println("Enter ID:")
                val id = readLine()?.toIntOrNull()
                val emp = id?.let { empRepo.getById(it) }
                if (emp != null) {
                    printEmployee(emp, locRepo) // shows location names
                } else {
                    println("Not found")
                }
            }


            6 -> { // Sort by last name
                val sorted = empRepo.sortByLastName()
                if (sorted.isEmpty()) println("No employees found.")
                else sorted.forEach { println(it) }
            }

            7 -> { // Assign location
                println("Enter Employee ID:")
                val empId = readLine()?.toIntOrNull()
                val employee = empId?.let { empRepo.getById(it) }
                if (employee == null) {
                    println("No employee found.")
                } else {
                    println("Available Locations:")
                    val locations = locRepo.listAll()
                    if (locations.isEmpty()) {
                        println("No locations exist.")
                    } else {
                        locations.forEach { println("ID=${it.id}, ${it.name}") }
                        println("Enter Location ID to assign:")
                        val locId = readLine()?.toIntOrNull()
                        val location = locId?.let { id -> locations.find { it.id == id } }
                        if (location != null) {
                            employee.locations.add(location.id)
                            println("Assigned ${location.name} to ${employee.firstName} ${employee.lastName}")
                        } else {
                            println("Invalid location ID.")
                        }
                    }
                }
            }

            8 -> {
                println("Enter Employee ID:")
                val empId = readLine()?.toIntOrNull()
                val employee = empId?.let { empRepo.getById(it) }

                if (employee == null) {
                    println("No employee found.")
                } else {
                    println("Enter day of week (e.g., Monday):")
                    val day = readLine().orEmpty()

                    println("Enter start time (HH:mm):")
                    val start = readLine().orEmpty()

                    println("Enter end time (HH:mm):")
                    val end = readLine().orEmpty()

                    val shift = Shift(day, start, end)
                    employee.shifts.add(shift)

                    println("Added shift $day $start–$end to ${employee.firstName} ${employee.lastName}")
                }
            }

            9 -> { // Check paycheck for one employee
                val allEmp = empRepo.listAll()
                if (allEmp.isEmpty()) {
                    println("No employees found.")
                } else {
                    println("Available employees:")
                    allEmp.forEach { emp ->
                        println("ID=${emp.id}, Name=${emp.firstName} ${emp.lastName}")
                    }

                    println("Enter Employee ID:")
                    val empId = readLine()?.toIntOrNull()
                    val employee = empId?.let { empRepo.getById(it) }
                    if (employee != null) {
                        val pay = payroll.calculatePaycheck(employee)
                        println("Paycheck for ${employee.firstName} ${employee.lastName}: ${pay}kr.")
                    } else {
                        println("Employee not found.")
                    }
                }
            }


            10 -> { // Calculate paycheck for all.
                val all = empRepo.listAll()
                if (all.isEmpty()) {
                    println("No employees found.")
                } else {
                    val result = payroll.calculateAll(all)
                    result.forEach { (emp, pay) ->
                        println("${emp.firstName} ${emp.lastName}: $pay")
                    }
                }
            }



            0 -> return
            else -> println("Invalid choice")
        }
    }
}

/**
 * Pretty-print an employee, resolving location IDs to names.
 *
 * @param emp The employee to print.
 * @param locRepo Repository to look up location names.
 */
fun printEmployee(emp: Employee, locRepo: LocationRepo) {
    val locationNames = if (emp.locations.isEmpty()) "None"
    else emp.locations.mapNotNull { id -> locRepo.getById(id)?.name }.joinToString(", ")

    val shiftDetails = if (emp.shifts.isEmpty()) "None"
    else emp.shifts.joinToString("; ") { "${it.dayOfWeek} ${it.startTime}-${it.endTime}" }

    println(
        "Employee(id=${emp.id}, name=${emp.firstName} ${emp.lastName}, " +
                "phone=${emp.phone}, hourlyWage=${emp.hourlyWage}, " +
                "locations=$locationNames, shifts=$shiftDetails)"
    )
}


