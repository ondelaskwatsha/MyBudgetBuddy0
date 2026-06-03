package com.example.mybudgetbuddy

data class User(
    val uid: String = "",
    val fullName: String = "",
    val email: String = "",
    val budget: Double = 0.0,
    val totalExpenses: Double = 0.0
)