package org.example.model

/**
 * Data class representing an employee.
 * - `id`: Unique identifier for the employee.
 * - `firstName`: Employee's first name.
 * - `lastName`: Employee's last name.
 * - `phone`: Contact phone number.
 * - `hourlyWage`: Employee's hourly wage.
 * - `locations`: List of location IDs where the employee works.
 * - `shifts`: List of shifts assigned to the employee.
 */

data class Employee(
    val id: Int,
    var firstName: String,
    var lastName: String,
    var phone: String,
    var hourlyWage: Double,
    val locations: MutableList<Int> = mutableListOf(), // store Location IDs
    val shifts: MutableList<Shift> = mutableListOf() // handle shifts
)
