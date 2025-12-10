package com.example.progresstracker.domain.usecases

import com.example.progresstracker.data.entity.UserProfileEntity
import com.example.progresstracker.domain.repository.UserRepository
import com.example.progresstracker.utils.MacroCalculator
import javax.inject.Inject

class CalculateAndSaveProfileUseCase @Inject constructor(
    private val userRepository: UserRepository // Interfaz inyectada por Hilt
) {
    /**
     * Ejecuta el cálculo de TMB/TDEE/Macros y guarda el perfil en la BD local.
     */
    suspend fun execute(
        nombre: String,
        pesoKg: Double, // Siempre se maneja en KG en la capa de dominio para cálculos
        alturaCm: Double,
        edad: Int,
        genero: Boolean, // true = Hombre, false = Mujer
        activityFactor: Double,
        unidadPeso: String,
        unidadDistancia: String
    ) {
        // 1. Ejecutar Lógica de Cálculo (desde utils)
        val tmb = MacroCalculator.calculateTMB(pesoKg, alturaCm, edad, genero)
        val tdee = MacroCalculator.calculateTDEE(tmb, activityFactor)
        val calorias = MacroCalculator.calculateTargetCalories(tdee)
        val proteina = MacroCalculator.calculateTargetProtein(pesoKg)

        // 2. Crear la Entidad de Persistencia (para la capa de Datos)
        // Se asume que estos datos se guardarán junto con los resultados
        val profileEntity = UserProfileEntity(
            userId = 1, // Único perfil
            nombre = nombre,
            age = edad,
            weightKg = pesoKg,
            heightCm = alturaCm,
            isMale = genero,
            activityFactor = activityFactor,
            unidadPeso = unidadPeso,
            unidadDistancia = unidadDistancia,
            tmb = tmb,
            tdee = tdee,
            caloriasRecomendadas = calorias,
            proteinaRecomendada = proteina
        )

        // 3. Persistir en la Base de Datos Local
        userRepository.upsertProfile(profileEntity)
    }
}
