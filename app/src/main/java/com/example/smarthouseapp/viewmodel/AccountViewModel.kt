package com.example.smarthouseapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smarthouseapp.data.api.ApiClient
import com.example.smarthouseapp.data.local.TokenManager
import com.example.smarthouseapp.data.model.UserResponse
import kotlinx.coroutines.launch
import java.io.IOException

class AccountViewModel(private val tokenManager: TokenManager) : ViewModel() {
    var user by mutableStateOf<UserResponse?>(null)
    var isLoading by mutableStateOf(false)
    var errorMessage by mutableStateOf<String?>(null)

    fun fetchMyInfo() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val response = ApiClient.authApi.getMyInfo()
                if (response.code == 1000) {
                    user = response.result
                } else {
                    errorMessage = response.message
                }
            } catch (e: IOException) {
                errorMessage = "Không thể kết nối server"
            } catch (e: Exception) {
                errorMessage = "Lỗi tải thông tin cá nhân"
            } finally {
                isLoading = false
            }
        }
    }

    fun logout() {
        tokenManager.clearToken()
    }
}
