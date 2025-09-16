package org.example.model
/**
 * Data class representing a mineral.
 * - `id`: Unique identifier for the mineral.
 * - `name`: Name of the mineral (nullable).
 * - `luster`: Luster of the mineral (nullable).
 * - `color`: Color of the mineral (nullable).
 * - `hardness`: Hardness on Mohs scale (nullable, as geologists may not know).
 * - `fracture`: Fracture type of the mineral (nullable).
 */

data class Mineral(
    val id: Int,
    var name: String?,
    var luster: String?,
    var color: String?,
    var hardness: Double?,  // nullable because geologists may not know
    var fracture: String?
)
