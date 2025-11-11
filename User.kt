package com.example.pinkc2.data

// REMOVE Room imports - we're using SimpleDataManager instead
data class User(
    val id: Long = 0,
    val username: String,
    val email: String,
    val password: String,
    val cycleLength: Int = 28,
    val periodLength: Int = 5,
    val lastPeriodDate: String? = null
)