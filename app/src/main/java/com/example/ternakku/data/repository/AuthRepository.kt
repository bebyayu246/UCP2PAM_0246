
package com.example.ternakku.data.repository

import com.example.ternakku.data.model.LoginRequest
import com.example.ternakku.data.model.LoginResponse
import com.example.ternakku.data.model.RegisterRequest
import com.example.ternakku.data.model.RegisterResponse
import com.example.ternakku.data.remote.RetrofitClient

class AuthRepository {

    private val api = RetrofitClient.apiService

    suspend fun register(
        username: String,
        email: String,
        password: String
    ): RegisterResponse {

        val response = api.register(
            RegisterRequest(
                username = username,
                email = email,
                password = password
            )
        )

        if (!response.isSuccessful) {
            throw Exception(
                "Registrasi gagal: ${response.code()}"
            )
        }

        return response.body()
            ?: throw Exception("Respons registrasi kosong")
    }

    suspend fun login(
        email: String,
        password: String
    ): LoginResponse {

        val response = api.login(
            LoginRequest(email, password)
        )

        if (!response.isSuccessful) {
            throw Exception(
                "Login gagal: ${response.code()}"
            )
        }

        return response.body()
            ?: throw Exception("Respons login kosong")
    }
}
