package org.example.repository

import org.example.model.Employee

/**
 * Repository for managing Employee data.
 * Provides CRUD operations and additional functionalities like sorting and filtering.
 */

class EmployeeRepo {
    private val employees = mutableListOf<Employee>()
    private var nextId = 1

    /**
     * Adds a new employee to the repository.
     * @param firstName Employee's first name.
     * @param lastName Employee's last name.
     * @param phone Contact phone number.
     * @param hourlyWage Employee's hourly wage.
     * @return The newly created Employee object.
     */
    fun addEmployee(firstName: String, lastName: String, phone: String, hourlyWage: Double): Employee {
        val employee = Employee(nextId++, firstName, lastName, phone, hourlyWage)
        employees.add(employee)
        return employee
    }

    /**
     * Lists all employees in the repository.
     * @return A list of all Employee objects.
     */
    fun listAll(): List<Employee> = employees.toList()

    /**
     * Retrieves an employee by their ID.
     * @param id The unique identifier of the employee.
     * @return The Employee object if found, otherwise null.
     */
    fun getById(id: Int): Employee? = employees.find { it.id == id }

    /**
     * Updates an existing employee's details.
     * @param id The unique identifier of the employee to update.
     * @param newFirst New first name.
     * @param newLast New last name.
     * @param newPhone New phone number.
     * @param newWage New hourly wage.
     * @return True if the update was successful, otherwise false.
     */
    fun updateEmployee(id: Int, newFirst: String, newLast: String, newPhone: String, newWage: Double): Boolean {
        val index = employees.indexOfFirst { it.id == id }
        if (index != -1) {
            val old = employees[index]
            val updated = old.copy(
                firstName = newFirst,
                lastName = newLast,
                phone = newPhone,
                hourlyWage = newWage
            )
            employees[index] = updated
            return true
        }
        return false
    }

    /**
     * Deletes an employee by their ID.
     * @param id The unique identifier of the employee to delete.
     * @return True if the deletion was successful, otherwise false.
     */
    fun deleteEmployee(id: Int): Boolean = employees.removeIf { it.id == id }

    /**
     * Sorts employees by their last name.
     * @return A list of Employee objects sorted by last name.
     */
    fun sortByLastName(): List<Employee> = employees.sortedBy { it.lastName }

    fun getByLocation(locationId: Int): List<Employee> =
        employees.filter { it.locations.contains(locationId) }


}
