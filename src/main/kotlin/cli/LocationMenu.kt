package org.example.cli
import org.example.repository.LocationRepo

fun locationMenu(repo: LocationRepo) {
    while (true) {
        println("\n === Location Menu ===")
        println("1. Add Location")
        println("2. Update Location")
        println("3. Delete Location")
        println("4. List All Locations")
        println("5. Show Minerals at Location")
        println("6. Assign Mineral to Location")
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

            5 -> {
                println("Enter location ID:")
                val locId = readLine()?.toIntOrNull()
                val location = locId?.let { repo.getById(it) }
                if (location != null) {
                    if (location.minerals.isEmpty()) {
                        println("No minerals recorded at ${location.name}")
                    } else {
                        println("Minerals at ${location.name}: ${location.minerals}")
                        // Later, if you pass MineralRepo here, you could resolve IDs to names
                    }
                } else {
                    println("Location not found.")
                }
            }

            6 -> { // Assign mineral to location
                println("Enter Location ID:")
                val locId = readLine()?.toIntOrNull()
                println("Enter Mineral ID:")
                val mineralId = readLine()?.toIntOrNull()

                if (locId != null && mineralId != null) {
                    val success = repo.addMineralToLocation(locId, mineralId)
                    println(if (success) "Assigned Mineral $mineralId to Location $locId" else "Failed: Location not found")
                }
            }


            0 -> return
            else -> println("Invalid choice")
        }
    }
}