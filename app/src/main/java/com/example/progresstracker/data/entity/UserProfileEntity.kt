package com.example.progresstracker.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey(autoGenerate = false) val userId: Int = 1, // Único perfil, default 1
    val nombre: String,
    val age: Int,
    val weightKg: Double,
    val heightCm: Double,
    val isMale: Boolean, // true for Male, false for Female
    val activityFactor: Double,
    val goal: String = "Recomposition",
    
    // Configuración y Resultados
    val unidadPeso: String,
    val unidadDistancia: String,
    val tmb: Double,
    val tdee: Double,
    val caloriasRecomendadas: Double,
    val proteinaRecomendada: Double
)
