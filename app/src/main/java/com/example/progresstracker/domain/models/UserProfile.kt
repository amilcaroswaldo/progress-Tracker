package com.example.progresstracker.domain.models

data class UserProfile(
    val nombre: String,
    val unidadPeso: String, 
    val unidadDistancia: String, 
    val tmb: Double,
    val tdee: Double,
    val caloriasRecomendadas: Double,
    val proteinaRecomendada: Double
    // Nota: El Domain Model puede incluir funciones de negocio futuras si es necesario
)
