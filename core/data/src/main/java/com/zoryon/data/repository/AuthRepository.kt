package com.zoryon.data.repository

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

import com.zoryon.data.SecureStorage

class AuthRepository(private val secureStorage: SecureStorage) {

    private val _isLoggedIn = MutableStateFlow(secureStorage.getAccessToken() != null)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn

    suspend fun login(email: String, password: String): Result<Unit> {
        delay(1000) // simulate network
        return if (email.isNotEmpty() && password.isNotEmpty()) {
            secureStorage.saveAccessToken("mock_access_token_${email}")
            secureStorage.saveRefreshToken("mock_refresh_token_${email}")
            _isLoggedIn.value = true
            Result.success(Unit)
        } else {
            Result.failure(Exception("Invalid credentials"))
        }
    }

    suspend fun register(email: String, password: String): Result<Unit> {
        delay(1000)
        return if (email.isNotEmpty() && password.isNotEmpty()) {
            secureStorage.saveAccessToken("mock_access_token_${email}")
            secureStorage.saveRefreshToken("mock_refresh_token_${email}")
            _isLoggedIn.value = true
            Result.success(Unit)
        } else {
            Result.failure(Exception("Invalid registration data"))
        }
    }

    fun logout() {
        secureStorage.clear()
        _isLoggedIn.value = false
    }
}