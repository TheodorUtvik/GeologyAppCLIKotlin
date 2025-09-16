package org.example

import org.example.model.Shift
import org.example.repository.EmployeeRepo
import org.example.repository.LocationRepo
import org.example.repository.MineralRepo
import org.example.service.MineralService
import org.example.cli.mainMenu

fun main() {
    val employeeRepo = EmployeeRepo()
    val locationRepo = LocationRepo()
    val mineralRepo = MineralRepo()
    val mineralService = MineralService(mineralRepo)

    // === Seed Locations ===
    val oslo = locationRepo.addLocation("Oslo", "Capital with diverse geology", 59.91, 10.75)
    val trondheim = locationRepo.addLocation("Trondheim", "NTNU city, surrounded by fjords", 63.43, 10.39)
    val gjovik = locationRepo.addLocation("Gjøvik", "Town by Mjøsa lake", 60.8, 10.7)

    // === Seed Minerals ===
    val quartz = mineralRepo.addMineral("Quartz", "Vitreous", "Colorless", 7.0, "Conchoidal")
    val feldspar = mineralRepo.addMineral("Feldspar", "Vitreous", "White", 6.0, "Uneven")
    val garnet = mineralRepo.addMineral("Garnet", "Vitreous/Resinous", "Red", 6.5, "Conchoidal")
    val calcite = mineralRepo.addMineral("Calcite", "Vitreous", "White", 3.0, "Conchoidal")
    val mica = mineralRepo.addMineral("Mica", "Pearly", "Black", 2.5, "Basal")

    // Assign some minerals to locations
    oslo.minerals.addAll(listOf(quartz.id, feldspar.id))
    trondheim.minerals.addAll(listOf(garnet.id, mica.id))
    gjovik.minerals.addAll(listOf(calcite.id, quartz.id))

    // === Seed Employees ===
    val mille = employeeRepo.addEmployee("Mille", "Kirkeberg", "12345678", 220.0)
    val theodor = employeeRepo.addEmployee("Theodor", "Utvik", "87654321", 300.0)
    val anna = employeeRepo.addEmployee("Anna", "Nilsen", "55555555", 250.0)

    // Assign locations to employees
    mille.locations.add(oslo.id)
    theodor.locations.add(trondheim.id)
    anna.locations.addAll(listOf(oslo.id, gjovik.id))

    // Assign some shifts
    mille.shifts.add(Shift("Monday", "08:00", "16:00"))
    mille.shifts.add(Shift("Wednesday", "09:00", "17:00"))
    theodor.shifts.add(Shift("Friday", "10:00", "18:00"))
    anna.shifts.add(Shift("Tuesday", "07:30", "15:30"))
    anna.shifts.add(Shift("Thursday", "08:00", "16:00"))

    // === Start Application ===
    println("=== Geological Field App ===")
    mainMenu(employeeRepo, locationRepo, mineralRepo, mineralService)
}
