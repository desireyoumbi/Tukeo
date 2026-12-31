package com.example.tikeo.data.repository

import com.example.tikeo.data.model.LoginRequest
import com.example.tikeo.data.model.LoginResponse
import com.example.tikeo.data.model.RegisterRequest
import com.example.tikeo.data.model.RegisterResponse
import com.example.tikeo.data.remote.RetrofitClient
import kotlin.String

class RegisterRepository {

    suspend fun register(
         name : String,
         prenom : String,
         email : String,
         telephone : String,
         password : String,
         matricule : String ,
    ): Result<RegisterResponse> {

        return try {
            val response = RetrofitClient.apiService.register(
                RegisterRequest(  name ,prenom , email , telephone , password , matricule)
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