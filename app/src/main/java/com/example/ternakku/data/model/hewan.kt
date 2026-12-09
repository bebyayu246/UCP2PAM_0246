
package com.example.ternakku.data.model

import com.google.gson.annotations.SerializedName

data class Hewan(
    val id: Int,
    val nama: String,
    val jenis: String,

    @SerializedName("tanggal_lahir")
    val tanggalLahir: String,

    val harga: Long,
    val status: String
)
