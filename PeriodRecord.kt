package com.example.pinkc2.data

// REMOVE Room imports - we're using SimpleDataManager instead
data class PeriodRecord(
    val id: Long = 0,
    val userId: Long,
    val startDate: String,
    val endDate: String,
    val symptoms: String = "",
    val mood: String = "",
    val flowIntensity: String = "Medium" // Light, Medium, Heavy
)