package com.example.progresstracker.data.repository.impl

import com.example.progresstracker.data.dao.UserProfileDao
import com.example.progresstracker.data.entity.UserProfileEntity
import com.example.progresstracker.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userProfileDao: UserProfileDao // Inyección del DAO de Room
) : UserRepository {

    override suspend fun upsertProfile(profile: UserProfileEntity) {
        // Se asegura de que la operación de DB sea segura (suspending)
        userProfileDao.upsert(profile) 
    }

    override fun getProfile(): Flow<UserProfileEntity?> {
        return userProfileDao.getUserProfile()
    }
}
