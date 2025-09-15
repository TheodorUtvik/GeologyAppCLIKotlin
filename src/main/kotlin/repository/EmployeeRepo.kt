package org.example.repository


import org.example.model.Employee

class EmployeeRepo {
    private val employees = mutableListOf<Employee>()
    private var nextId = 1

    fun addEmployee(firstName: String, lastName: String, phone: String, hourlyWage: Double): Employee {
        val employee = Employee(nextId++, firstName, lastName, phone, hourlyWage)
        employees.add(employee)
        return employee
    }

    fun listAll(): List<Employee> = employees.toList()


    fun getById(id: Int): Employee? = employees.find { it.id == id }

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

    fun deleteEmployee(id: Int): Boolean = employees.removeIf { it.id == id }

    fun sortByLastName(): List<Employee> = employees.sortedBy { it.lastName }

    fun getByLocation(locationId: Int): List<Employee> =
        employees.filter { it.locations.contains(locationId) }


}
