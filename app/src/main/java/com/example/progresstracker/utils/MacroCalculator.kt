package com.example.progresstracker.utils

object MacroCalculator {

    /**
     * Calcula la Tasa Metabólica Basal (TMB) usando la fórmula de Mifflin-St Jeor.
     * Peso en KG, Altura en CM.
     */
    fun calculateTMB(pesoKg: Double, alturaCm: Double, edad: Int, isMale: Boolean): Double {
        val base = (10 * pesoKg) + (6.25 * alturaCm) - (5 * edad)
        return if (isMale) {
            base + 5 // Hombres: +5
        } else {
            base - 161 // Mujeres: -161
        }
    }

    /**
     * Calcula el Gasto Energético Total Diario (TDEE).
     */
    fun calculateTDEE(tmb: Double, activityFactor: Double): Double {
        return tmb * activityFactor
    }

    /**
     * Define las calorías objetivo para Recomposición Corporal (déficit ligero).
     * Nota: Los factores deben ser constantes o configurables.
     */
    fun calculateTargetCalories(tdee: Double): Double {
        // Para Recomposición Corporal (déficit ligero, ~10%)
        val targetFactor = 0.90 
        return tdee * targetFactor
    }

    /**
     * Define las proteínas objetivo para Recomposición Corporal.
     * Objetivo: 2.0 - 2.2g de proteína por KG de peso corporal.
     */
    fun calculateTargetProtein(pesoKg: Double): Double {
        val proteinMultiplier = 2.0 // Gramos de proteína por kg de peso
        return pesoKg * proteinMultiplier
    }
}
