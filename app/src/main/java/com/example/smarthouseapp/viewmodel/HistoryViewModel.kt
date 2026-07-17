package com.example.smarthouseapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smarthouseapp.data.api.ApiClient
import com.example.smarthouseapp.data.model.DeviceUsageLogResponse
import kotlinx.coroutines.launch
import java.io.IOException

class HistoryViewModel : ViewModel() {
    var logs = mutableStateListOf<DeviceUsageLogResponse>()
    var isLoading by mutableStateOf(false)
    var errorMessage by mutableStateOf<String?>(null)

    fun fetchLogs() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                // Lấy page 1, size 20 cho demo
                val response = ApiClient.historyApi.getMyLogs(1, 20)
                if (response.code == 1000) {
                    logs.clear()
                    response.result?.content?.let { logs.addAll(it) }
                } else {
                    errorMessage = response.message
                }
            } catch (e: IOException) {
                errorMessage = "Không thể kết nối server"
            } catch (e: Exception) {
                errorMessage = "Lỗi tải lịch sử"
            } finally {
                isLoading = false
            }
        }
    }
}
