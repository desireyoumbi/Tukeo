package com.example.tikeo.data.repository


import com.example.tikeo.data.model.LoginRequest
import com.example.tikeo.data.model.LoginResponse
import com.example.tikeo.data.remote.RetrofitClient

class AuthRepository {

    suspend fun login(
        email: String,
        password: String
    ): Result<LoginResponse> {

        return try {
            val response = RetrofitClient.apiService.login(
                LoginRequest(email, password)
            )

            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(
                    Exception("Erreur : ${response.code()}")
                )
            }

        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}