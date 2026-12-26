package com.example.tikeo.data.model


data class LoginRequest(
    val email: String,
    val password: String
)

data class User(
    val id: Int,
    val name: String,
    val prenom: String,
    val email: String,
    val role: String,
    val matricule: String?,
    val telephone: String?
)

data class LoginResponse(
    val message: String,
    val token: String,
    val data: User
)