package org.example.service

import org.example.model.Employee
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import kotlin.math.max

/**
 * Service class for payroll calculations.
 * Provides methods to calculate paychecks for employees based on their shifts and hourly wage.
 */

class PayrollService {
    private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")

    /**
     * Calculate total hours worked for an employee based on their shifts.
     * Handles overnight shifts (e.g., 22:00–06:00).
     * Invalid time formats are logged and ignored.
     * @param employee The employee whose hours are to be calculated.
     * @return Total hours worked.
     */
    private fun calculateHours(employee: Employee): Double {
        var totalHours = 0.0
        for (shift in employee.shifts) {
            try {
                val start = LocalTime.parse(shift.startTime, timeFormatter)
                val end = LocalTime.parse(shift.endTime, timeFormatter)

                // handle overnight shift (e.g., 22:00–06:00)
                val hours = if (end.isAfter(start)) {
                    (end.toSecondOfDay() - start.toSecondOfDay()) / 3600.0
                } else {
                    ((24 * 3600) - start.toSecondOfDay() + end.toSecondOfDay()) / 3600.0
                }

                totalHours += max(hours, 0.0)
            } catch (e: Exception) {
                println("Invalid time format for shift: ${shift.startTime}-${shift.endTime}")
            }
        }
        return totalHours
    }

    /**
     * Calculate paycheck for a single employee.
     * @param employee The employee whose paycheck is to be calculated.
     * @return The calculated paycheck amount.
     */
    fun calculatePaycheck(employee: Employee): Double {
        val hours = calculateHours(employee)
        return hours * employee.hourlyWage
    }

    /**
     * Calculate paychecks for a list of employees.
     * @param employees The list of employees.
     * @return A map of employees to their calculated paycheck amounts.
     */
    fun calculateAll(employees: List<Employee>): Map<Employee, Double> {
        return employees.associateWith { calculatePaycheck(it) }
    }
}
