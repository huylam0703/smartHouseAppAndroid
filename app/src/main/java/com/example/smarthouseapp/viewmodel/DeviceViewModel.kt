package com.example.smarthouseapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smarthouseapp.data.api.ApiClient
import com.example.smarthouseapp.data.model.DeviceControlRequest
import com.example.smarthouseapp.data.model.DeviceResponse
import kotlinx.coroutines.launch
import java.io.IOException

class DeviceViewModel : ViewModel() {
    var devices = mutableStateListOf<DeviceResponse>()
    var isLoading by mutableStateOf(false)
    var errorMessage by mutableStateOf<String?>(null)

    fun fetchDevices() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val response = ApiClient.deviceApi.getDevices()
                if (response.code == 1000) {
                    devices.clear()
                    response.result?.let { devices.addAll(it) }
                } else {
                    errorMessage = response.message
                }
            } catch (e: IOException) {
                errorMessage = "Không thể kết nối server"
            } catch (e: Exception) {
                errorMessage = "Lỗi tải thiết bị"
            } finally {
                isLoading = false
            }
        }
    }

    fun controlDevice(deviceCode: String, targetStatus: String) {
        viewModelScope.launch {
            try {
                val request = DeviceControlRequest(targetStatus = targetStatus, source = "APP")
                val response = ApiClient.deviceApi.controlDevice(deviceCode, request)
                if (response.code == 1000) {
                    fetchDevices() // Cập nhật lại danh sách
                } else if (response.code == 403) {
                    errorMessage = "Bạn không có quyền điều khiển thiết bị này"
                } else {
                    errorMessage = response.message
                }
            } catch (e: IOException) {
                errorMessage = "Không thể kết nối server"
            } catch (e: Exception) {
                errorMessage = "Lỗi điều khiển thiết bị"
            }
        }
    }
}
