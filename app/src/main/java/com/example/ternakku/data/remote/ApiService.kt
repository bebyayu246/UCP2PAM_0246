
package com.example.ternakku.data.remote

import com.example.ternakku.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @POST("api/v1/auth/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): Response<RegisterResponse>

    @POST("api/v1/auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    @GET("api/v1/hewan")
    suspend fun getHewan(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<Hewan>>>

    @GET("api/v1/hewan/{id}")
    suspend fun getDetailHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<ApiResponse<Hewan>>

    @POST("api/v1/hewan")
    suspend fun tambahHewan(
        @Header("Authorization") token: String,
        @Body data: HewanRequest
    ): Response<ApiResponse<Hewan>>

    @PUT("api/v1/hewan/{id}")
    suspend fun updateHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body data: HewanRequest
    ): Response<ApiResponse<Hewan>>

    @DELETE("api/v1/hewan/{id}")
    suspend fun hapusHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<ApiResponse<Unit>>
}
