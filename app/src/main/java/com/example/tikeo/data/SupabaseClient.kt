package com.example.tikeo.data


import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.from

object SupabaseManager {

    val client: SupabaseClient = createSupabaseClient(
        supabaseUrl = "https://qynjsbswahwfntmjycji.supabase.co",
        supabaseKey = "sb_publishable_YJjXIvaaD9A3DQ8NkRtS_Q_9D_PGLkU"
    ) {
        install(Auth)
        install(Postgrest)
    }

    suspend fun testerConnexion(): Boolean {
        return try {
            client.from("profiles").select()
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}