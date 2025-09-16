import org.example.model.Shift
import org.example.repository.EmployeeRepo
import org.example.repository.LocationRepo
import org.example.service.PayrollService
import org.example.cli.employeeMenu

fun main() {
    val locationRepo = LocationRepo()
    val employeeRepo = EmployeeRepo()

    // Seed locations
    locationRepo.addLocation("Oslo", "Capital", 59.91, 10.75)
    locationRepo.addLocation("Trondheim", "NTNU city", 63.43, 10.39)

    // Seed employees
    val e1 = employeeRepo.addEmployee("Mille", "Kirkeberg", "123", 222.0)
    val e2 = employeeRepo.addEmployee("Theodor", "Utvik", "456", 300.0)

    e1.shifts.add(Shift("Monday", "08:00", "16:00"))   // 8h
    e1.shifts.add(Shift("Tuesday", "09:00", "17:00"))  // 8h
    e2.shifts.add(Shift("Friday", "10:00", "18:00"))   // 8h

    println("=== Test Employee Menu ===")
    employeeMenu(employeeRepo, locationRepo)
}
