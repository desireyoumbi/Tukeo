package com.example.tikeo.data.remote


import com.example.tikeo.data.model.LoginRequest
import com.example.tikeo.data.model.LoginResponse
import com.example.tikeo.data.model.RegisterRequest
import com.example.tikeo.data.model.RegisterResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("api/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>

//    register
@POST("api/registerStudent")
suspend fun register(
    @Body request: RegisterRequest
): Response<RegisterResponse>
}