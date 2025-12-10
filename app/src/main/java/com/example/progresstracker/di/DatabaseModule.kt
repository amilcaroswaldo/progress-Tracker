package com.example.progresstracker.di

import android.content.Context
import androidx.room.Room
import com.example.progresstracker.data.dao.UserProfileDao
import com.example.progresstracker.data.db.AppDatabase
import com.example.progresstracker.data.repository.impl.UserRepositoryImpl
import com.example.progresstracker.domain.repository.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext appContext: Context): AppDatabase {
        // Se asegura que la DB se crea con contexto de aplicación
        return Room.databaseBuilder(
            appContext,
            AppDatabase::class.java,
            "progress_tracker_db" // Nombre del archivo DB en la carpeta de datos de la app
        ).build()
    }

    @Provides
    fun provideUserProfileDao(db: AppDatabase): UserProfileDao = db.userProfileDao()
}

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideUserRepository(dao: UserProfileDao): UserRepository {
        // Hilt proveerá la implementación a las capas superiores (Domain/UI)
        return UserRepositoryImpl(dao)
    }
}
