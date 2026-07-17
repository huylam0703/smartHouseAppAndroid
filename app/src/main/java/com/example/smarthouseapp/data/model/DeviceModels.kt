package com.example.smarthouseapp.data.model

data class DeviceResponse(
    val id: String,
    val deviceCode: String,
    val deviceName: String,
    val deviceType: String,
    val currentStatus: String,
    val hasPermission: Boolean?
)

data class DeviceControlRequest(
    val targetStatus: String,
    val source: String = "APP" // Đã sửa từ MOBILE_APP thành APP
)

data class DeviceControlResponse(
    val deviceCode: String,
    val deviceName: String,
    val currentStatus: String,
    val command: String,
    val source: String,
    val success: Boolean,
    val message: String?
)
