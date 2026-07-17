package com.example.smarthouseapp.data.model

data class PageResponse<T>(
    val content: List<T>,
    val pageNo: Int,
    val pageSize: Int,
    val totalElements: Long,
    val totalPages: Int,
    val last: Boolean
)

data class DeviceUsageLogResponse(
    val id: String,
    val userId: String,
    val username: String,
    val fullName: String?,
    val deviceId: String,
    val deviceCode: String,
    val deviceName: String,
    val action: String,
    val source: String,
    val result: String,
    val description: String?,
    val createdAt: String
)
