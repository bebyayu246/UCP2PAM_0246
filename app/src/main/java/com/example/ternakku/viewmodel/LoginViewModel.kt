
package com.example.ternakku.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.local.TokenManager
import com.example.ternakku.data.repository.AuthRepository
import kotlinx.coroutines.launch

class LoginViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository = AuthRepository()
    private val tokenManager = TokenManager(application)

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var loginSuccess by mutableStateOf(false)
        private set

    var registerSuccess by mutableStateOf(false)
        private set

    fun login(email: String, password: String) {

        if (email.isBlank() || password.isBlank()) {
            errorMessage = "Email dan password wajib diisi"
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            loginSuccess = false

            try {
                val result = repository.login(
                    email.trim(),
                    password
                )

                tokenManager.saveToken(result.token)
                loginSuccess = true

            } catch (e: Exception) {
                errorMessage = e.message ?: "Login gagal"
            } finally {
                isLoading = false
            }
        }
    }

    fun register(
        username: String,
        email: String,
        password: String,
        confirmPassword: String
    ) {

        when {
            username.isBlank() ->
                errorMessage = "Username wajib diisi"

            username.trim().length < 3 ->
                errorMessage = "Username minimal 3 karakter"

            username.any { it.isWhitespace() } ->
                errorMessage = "Username tidak boleh mengandung spasi"

            email.isBlank() ->
                errorMessage = "Email wajib diisi"

            !android.util.Patterns.EMAIL_ADDRESS
                .matcher(email.trim()).matches() ->
                errorMessage = "Format email tidak valid"

            password.length < 8 ->
                errorMessage = "Password minimal 8 karakter"

            confirmPassword.isBlank() ->
                errorMessage = "Konfirmasi password wajib diisi"

            password != confirmPassword ->
                errorMessage = "Konfirmasi password tidak sama"

            else -> {
                viewModelScope.launch {
                    isLoading = true
                    errorMessage = null
                    registerSuccess = false

                    try {
                        repository.register(
                            username.trim(),
                            email.trim(),
                            password
                        )

                        registerSuccess = true

                    } catch (e: Exception) {
                        errorMessage = e.message
                            ?: "Registrasi gagal"
                    } finally {
                        isLoading = false
                    }
                }
            }
        }
    }

    fun resetState() {
        loginSuccess = false
        errorMessage = null
    }

    fun resetRegisterState() {
        registerSuccess = false
        errorMessage = null
    }
}
