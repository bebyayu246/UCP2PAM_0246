
package com.example.ternakku.data.repository

import com.example.ternakku.data.model.Hewan
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.data.remote.RetrofitClient

class HewanRepository {

    private val api = RetrofitClient.apiService

    private fun authorization(token: String) =
        "Bearer $token"

    suspend fun getAll(token: String): List<Hewan> {

        val response = api.getHewan(
            authorization(token)
        )

        if (!response.isSuccessful) {
            throw Exception("Gagal mengambil data hewan")
        }

        return response.body()?.data
            ?: emptyList()
    }

    suspend fun getDetail(
        token: String,
        id: Int
    ): Hewan {

        val response = api.getDetailHewan(
            authorization(token), id
        )

        if (!response.isSuccessful) {
            throw Exception("Gagal mengambil detail hewan")
        }

        return response.body()?.data
            ?: throw Exception("Data hewan tidak ditemukan")
    }

    suspend fun tambah(
        token: String,
        data: HewanRequest
    ): Hewan {

        val response = api.tambahHewan(
            authorization(token), data
        )

        if (!response.isSuccessful) {
            throw Exception("Gagal menambahkan hewan")
        }

        return response.body()?.data
            ?: throw Exception("Data hasil penambahan kosong")
    }

    suspend fun update(
        token: String,
        id: Int,
        data: HewanRequest
    ): Hewan {

        val response = api.updateHewan(
            authorization(token), id, data
        )

        if (!response.isSuccessful) {
            throw Exception("Gagal mengubah data hewan")
        }

        return response.body()?.data
            ?: throw Exception("Data hasil perubahan kosong")
    }

    suspend fun hapus(
        token: String,
        id: Int
    ) {

        val response = api.hapusHewan(
            authorization(token), id
        )

        if (!response.isSuccessful) {
            throw Exception("Gagal menghapus data hewan")
        }
    }
}
