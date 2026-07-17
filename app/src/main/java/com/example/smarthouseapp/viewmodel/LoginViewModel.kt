package com.example.smarthouseapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smarthouseapp.data.api.ApiClient
import com.example.smarthouseapp.data.local.TokenManager
import com.example.smarthouseapp.data.model.LoginRequest
import kotlinx.coroutines.launch
import java.io.IOException

class LoginViewModel(private val tokenManager: TokenManager) : ViewModel() {

    var username by mutableStateOf("")
    var password by mutableStateOf("")
    var isLoading by mutableStateOf(false)
    var errorMessage by mutableStateOf<String?>(null)
    var loginSuccess by mutableStateOf(false)

    fun login() {
        if (username.isBlank() || password.isBlank()) {
            errorMessage = "Vui lòng nhập đầy đủ thông tin"
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val request = LoginRequest(username, password)
                val response = ApiClient.authApi.login(request)
                
                if (response.code == 1000 && response.result?.authenticated == true) {
                    val token = response.result.token
                    tokenManager.saveToken(token)
                    loginSuccess = true
                } else {
                    errorMessage = response.message ?: "Sai tài khoản hoặc mật khẩu"
                }
            } catch (e: IOException) {
                errorMessage = "Không thể kết nối server"
            } catch (e: Exception) {
                errorMessage = "Lỗi: ${e.message}"
            } finally {
                isLoading = false
            }
        }
    }
}
