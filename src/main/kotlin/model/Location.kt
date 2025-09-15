package org.example.model

data class Location  (
    val id : Int,
    var name : String,
    var description : String,
    val latitude : Double,
    val longitude : Double,
    val minerals: MutableList<Int> = mutableListOf()
) {
    init {
        require(latitude in -90.0..90.0) {"latitude must be between -90 and 90.0..90.0"}
        require(longitude in -180.0..180.0) {"longitude must be between -180 and 90.0..180.0"}
    }
}

