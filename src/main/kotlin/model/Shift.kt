package org.example.model

data class Shift(
    val dayOfWeek: String,     // could also use DayOfWeek
    val startTime: String,     // simplify as String for now (HH:mm)
    val endTime: String
)
