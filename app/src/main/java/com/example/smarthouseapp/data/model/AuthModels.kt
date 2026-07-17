package com.example.smarthouseapp.data.model

data class LoginRequest(
    val username: String,
    val password: String
)

data class LoginResponse(
    val token: String,
    val authenticated: Boolean
)

data class RegisterRequest(
    val fullName: String,
    val username: String,
    val password: String
)

data class UserResponse(
    val id: String,
    val fullName: String,
    val username: String,
    val roles: List<RoleResponse>?,
    val permissions: List<PermissionResponse>?
)

data class RoleResponse(
    val name: String,
    val description: String,
    val permissions: List<PermissionResponse>?
)

data class PermissionResponse(
    val name: String,
    val description: String
)
