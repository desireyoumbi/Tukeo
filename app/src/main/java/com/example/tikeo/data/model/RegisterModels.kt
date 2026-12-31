package com.example.tikeo.data.model

// donner a transmettre a la base de donnee
data class RegisterRequest(
    val name : String,
    val prenom : String,
    val email : String,
    val telephone : String,
    val password : String,
    val matricule : String ,

)



// structure de la reponse a recevoir
data class UserData(
    val name: String,
    val prenom: String,
    val email: String,
    val role: String,
    val student_registry_id: Int,
    val telephone: String?
)

// donnee final
data class RegisterResponse(
    val message : String,
    val data : UserData
)