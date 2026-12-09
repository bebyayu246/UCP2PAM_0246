package com.example.ternakku.data.model

data class LoginResponse(
    val message: String,
    val token: String,
    val user: UserData
)

data class UserData(
    val id: String,
    val username: String
)
