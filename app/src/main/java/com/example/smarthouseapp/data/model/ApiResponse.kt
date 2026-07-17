package com.example.smarthouseapp.data.model

data class ApiResponse<T>(
    val code: Int,
    val message: String?,
    val result: T?
)
