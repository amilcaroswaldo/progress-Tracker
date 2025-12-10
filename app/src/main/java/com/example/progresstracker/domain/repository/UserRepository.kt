package com.example.progresstracker.domain.repository

import com.example.progresstracker.data.entity.UserProfileEntity
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun upsertProfile(profile: UserProfileEntity) // Upsert significa Insertar/Actualizar
    fun getProfile(): Flow<UserProfileEntity?>
}
