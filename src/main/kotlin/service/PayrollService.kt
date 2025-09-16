package org.example.service

import org.example.model.Employee
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import kotlin.math.max

class PayrollService {
    private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")

    /** Calculate total hours in all shifts for an employee */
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

    /** Paycheck for one employee */
    fun calculatePaycheck(employee: Employee): Double {
        val hours = calculateHours(employee)
        return hours * employee.hourlyWage
    }

    /** Paycheck for all employees */
    fun calculateAll(employees: List<Employee>): Map<Employee, Double> {
        return employees.associateWith { calculatePaycheck(it) }
    }
}
