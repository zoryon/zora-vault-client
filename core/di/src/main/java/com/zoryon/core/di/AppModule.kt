package com.zoryon.core.di

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

import com.zoryon.data.SecureStorage
import com.zoryon.data.repository.AuthRepository

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideSecureStorage(@ApplicationContext context: Context): SecureStorage {
        return SecureStorage(context)
    }
    @Provides
    @Singleton
    fun provideAuthRepository(storage: SecureStorage): AuthRepository {
        return AuthRepository(storage)
    }
}