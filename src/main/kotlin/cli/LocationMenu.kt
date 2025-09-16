package org.example.cli
import org.example.repository.LocationRepo
import org.example.repository.MineralRepo

/**
 * Handles the Location Menu in the CLI application.
 * Allows users to add, update, delete, list locations,
 * show minerals at a location, and assign minerals to locations.
 *
 * @param repo Repository for location data.
 * @param minRepo Repository for mineral data.
 */

fun locationMenu(repo: LocationRepo, minRepo: MineralRepo) {
    /**
     * Main loop for the location menu.
     */
    while (true) {
        println("\n === Location Menu ===")
        println("1. Add Location")
        println("2. Update Location")
        println("3. Delete Location")
        println("4. List All Locations")
        println("5. Show Minerals at Location")
        println("6. Assign Mineral to Location")
        println("0. Back to Main Menu")

        /**
         * Handle user input for menu selection to activate repo methods.
         */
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

            5 -> { // Show minerals at a location
                val locations = repo.listAll()
                if (locations.isEmpty()) {
                    println("No locations available.")
                } else {
                    println("Available Locations:")
                    locations.forEach { println("ID=${it.id}, ${it.name}") }

                    println("Enter Location ID:")
                    val locId = readLine()?.toIntOrNull()
                    val loc = locId?.let { repo.getById(it) }
                    if (loc != null) {
                        if (loc.minerals.isEmpty()) {
                            println("No minerals recorded at ${loc.name}")
                        } else {
                            println("Minerals at ${loc.name} has ID: ${loc.minerals}")
                            // If you pass MineralRepo here, you can resolve IDs to names
                        }
                    } else {
                        println("Location not found.")
                    }
                }
            }

            6 -> { // Assign mineral to location
                val locations = repo.listAll()
                if (locations.isEmpty()) {
                    println("No locations available.")
                } else {
                    println("Available Locations:")
                    locations.forEach { println("ID=${it.id}, ${it.name}") }

                    println("Enter Location ID:")
                    val locId = readLine()?.toIntOrNull()
                    val loc = locId?.let { repo.getById(it) }

                    if (loc != null) {
                        // Show minerals to pick from
                        val minerals = minRepo.listAll()
                        if (minerals.isEmpty()) {
                            println("No minerals available. Add some first.")
                        } else {
                            println("Available Minerals:")
                            minerals.forEach { println("ID=${it.id}, ${it.name}") }

                            println("Enter Mineral ID to assign:")
                            val mineralId = readLine()?.toIntOrNull()
                            val mineral = mineralId?.let { id -> minRepo.getById(id) }

                            if (mineral != null) {
                                loc.minerals.add(mineral.id)
                                println("Assigned ${mineral.name} to ${loc.name}")
                            } else {
                                println("Invalid mineral ID.")
                            }
                        }
                    } else {
                        println("Invalid location ID.")
                    }
                }
            }



            0 -> return
            else -> println("Invalid choice")
        }
    }
}