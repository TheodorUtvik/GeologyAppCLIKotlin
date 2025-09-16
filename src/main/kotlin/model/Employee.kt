package org.example.model

data class Employee(
    val id: Int,
    var firstName: String,
    var lastName: String,
    var phone: String,
    var hourlyWage: Double,
    val locations: MutableList<Int> = mutableListOf(), // store Location IDs
    val shifts: MutableList<Shift> = mutableListOf() // handle shifts
)
