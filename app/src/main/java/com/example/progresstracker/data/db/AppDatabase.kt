package com.example.progresstracker.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.progresstracker.data.dao.UserProfileDao
import com.example.progresstracker.data.entity.UserProfileEntity

@Database(entities = [UserProfileEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userProfileDao(): UserProfileDao
    // Otros DAOs (Ej: ExerciseDao, WorkoutLogDao) se añaden aquí
}
