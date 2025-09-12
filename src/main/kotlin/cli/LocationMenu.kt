package org.example.cli
import org.example.repository.LocationRepo

fun locationMenu(repo: LocationRepo) {
    while (true) {
        println("\n === Location Menu ===")
        println("1. Add Location")
        println("2. Update Location")
        println("3. Delete Location")
        println("4. List All Locations")
        println("0. Back to Main Menu")

        when (readLine()?.toIntOrNull()) { // Add location
            1 -> {
                while (true) {
                    println("Enter name (or 'q' to cancel): ")
                    val name = readLine().orEmpty()
                    if (name.lowercase() == "q") break  // go back to menu

                    println("Enter description: ")
                    val description = readLine().orEmpty()

                    println("Enter latitude (-90 to 90): ")
                    val latitude = readLine()?.toDoubleOrNull()

                    println("Enter longitude (-180 to 180): ")
                    val longitude = readLine()?.toDoubleOrNull()

                    if (latitude != null && longitude != null) {
                        try {
                            val added = repo.addLocation(name, description, latitude, longitude)
                            println("Added: $added")
                            break   // exit retry loop once success
                        } catch (e: IllegalArgumentException) {
                            println("Error: ${e.message}")
                            println("Please try again.\n")
                        }
                    } else {
                        println("Invalid input, please enter valid numbers.\n")
                    }
                }
            }

            2 -> { // Update location
                while (true) {
                    println("Enter ID for location to change: ")
                    val updateID = readLine()?.toIntOrNull()
                    if (updateID != null) {
                        println("Enter name (or 'q' to cancel): ")
                        val name = readLine().orEmpty()
                        if (name.lowercase() == "q") break  // go back to menu

                        println("Enter description: ")
                        val description = readLine().orEmpty()

                        println("Enter latitude (-90 to 90): ")
                        val latitude = readLine()?.toDoubleOrNull()

                        println("Enter longitude (-180 to 180): ")
                        val longitude = readLine()?.toDoubleOrNull()

                        if (latitude != null && longitude != null) {
                            try {
                                val update = repo.updateLocation(updateID, name, description, latitude, longitude)
                                println("Updated: $update")
                                break   // exit retry loop once success
                            } catch (e: IllegalArgumentException) {
                                println("Error: ${e.message}")
                                println("Please try again.\n")
                            }
                        } else {
                            println("Invalid input, please enter valid numbers.\n")
                        }
                    }
                }
            }


            3 -> {
                val all = repo.listAll()
                if (all.isEmpty()) {
                    println("No locations found")
                } else {
                    all.forEach { println(it) }
                }
                println("Enter ID for which to Delete: ")
                val id = readLine()?.toIntOrNull()
                if (id != null) {
                    repo.deleteLocation(id)
                }
            }


            4 -> {
                val all = repo.listAll()
                if (all.isEmpty()) {
                    println("No locations found")
                } else {
                    all.forEach { println(it) }
                }
            }

            0 -> return
            else -> println("Invalid choice")
        }
    }
}