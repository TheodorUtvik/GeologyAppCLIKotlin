package org.example
import org.example.repository.LocationRepo
import org.example.cli.locationMenu

fun main() {

    val repo = LocationRepo()
    //val locationMenu = LocationMenu()

    // Add locations
    repo.addLocation("Oslo", "Capital", 59.91, 10.75)
    repo.addLocation("Trondheim", "NTNU city", 63.43, 10.39)

    println("Initial list:")
    println(repo.listAll())

    // Update Trondheim’s description + coordinates
    //val updated = repo.updateLocation(l2.id, "Trondheim", "Student city", 63.44, 10.40)

    //println("\nUpdate success? $updated")

    //println("\nAfter update:")
    //println(repo.listAll())


    locationMenu(repo) // TODO Retry loop for only lat and lon
}