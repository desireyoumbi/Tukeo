package com.example.tikeo.ui.screens.auth

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun LoginScreen(
    onRegisterClick: () -> Unit,
    onWelcomeClick: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Text("Écran de connexion (à compléter)")
        Button(onClick = onRegisterClick) { Text("Aller à l'inscription") }
        Button(onClick = onWelcomeClick) { Text("Retour à l'accueil") }
    }
}