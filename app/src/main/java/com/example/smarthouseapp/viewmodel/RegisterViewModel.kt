package com.example.smarthouseapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smarthouseapp.data.api.ApiClient
import com.example.smarthouseapp.data.model.RegisterRequest
import kotlinx.coroutines.launch
import java.io.IOException

class RegisterViewModel : ViewModel() {
    var fullName by mutableStateOf("")
    var username by mutableStateOf("")
    var password by mutableStateOf("")
    var confirmPassword by mutableStateOf("")
    var isLoading by mutableStateOf(false)
    var errorMessage by mutableStateOf<String?>(null)
    var registerSuccess by mutableStateOf(false)

    fun register() {
        if (fullName.isBlank() || username.isBlank() || password.isBlank() || confirmPassword.isBlank()) {
            errorMessage = "Vui lòng nhập đầy đủ thông tin"
            return
        }
        if (password != confirmPassword) {
            errorMessage = "Mật khẩu xác nhận không khớp"
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val request = RegisterRequest(fullName, username, password)
                val response = ApiClient.authApi.register(request)
                if (response.code == 1000) {
                    registerSuccess = true
                } else {
                    errorMessage = response.message ?: "Đăng ký thất bại"
                }
            } catch (e: IOException) {
                errorMessage = "Không thể kết nối server"
            } catch (e: Exception) {
                errorMessage = "Lỗi hệ thống: ${e.message}"
            } finally {
                isLoading = false
            }
        }
    }
}
