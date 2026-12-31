package com.example.tikeo.ui.screens.auth

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun RegisterScreen(
    onLoginClick: () -> Unit,
    onWelcomeClick: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Text("Écran d'inscription (à compléter)")
        Button(onClick = onLoginClick) { Text("Aller à la connexion") }
        Button(onClick = onWelcomeClick) { Text("Retour à l'accueil") }
    }
}