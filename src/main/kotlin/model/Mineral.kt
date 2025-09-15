package org.example.model

data class Mineral(
    val id: Int,
    var name: String?,
    var luster: String?,
    var color: String?,
    var hardness: Double?,  // nullable because geologists may not know
    var fracture: String?
)
