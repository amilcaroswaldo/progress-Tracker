package com.example.progresstracker.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val age: Int,
    val weightKg: Double,
    val heightCm: Double,
    val isMale: Boolean, // true for Male, false for Female
    val activityFactor: Double,
    val goal: String = "Recomposition" // Default goal
)
