
package com.example.ternakku.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.*
import com.example.ternakku.data.local.TokenManager
import com.example.ternakku.data.model.Hewan
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.data.repository.HewanRepository
import kotlinx.coroutines.launch

class HewanViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository = HewanRepository()
    private val tokenManager = TokenManager(application)

    var daftarHewan by mutableStateOf<List<Hewan>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    private fun getToken(): String {
        return tokenManager.getToken()
            ?: throw Exception("Silakan login terlebih dahulu")
    }

    fun loadHewan() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try {
                daftarHewan = repository.getAll(getToken())
            } catch (e: Exception) {
                errorMessage = e.message
            } finally {
                isLoading = false
            }
        }
    }

    fun tambahHewan(data: HewanRequest) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try {
                repository.tambah(getToken(), data)
                loadHewan()
            } catch (e: Exception) {
                errorMessage = e.message
                isLoading = false
            }
        }
    }

    fun updateHewan(id: Int, data: HewanRequest) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try {
                repository.update(getToken(), id, data)
                loadHewan()
            } catch (e: Exception) {
                errorMessage = e.message
                isLoading = false
            }
        }
    }

    fun hapusHewan(id: Int) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try {
                repository.hapus(getToken(), id)
                loadHewan()
            } catch (e: Exception) {
                errorMessage = e.message
                isLoading = false
            }
        }
    }
}
