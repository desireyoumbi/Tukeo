package com.example.tikeo.ui.screens.auth

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.tikeo.R
import com.example.tikeo.data.repository.AuthRepository
import com.example.tikeo.ui.theme.BorderColor
import com.example.tikeo.ui.theme.Primary
import com.example.tikeo.ui.theme.TextPrimary
import com.example.tikeo.ui.theme.TextSecondary
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun LoginScreen(
    onRegisterClick: () -> Unit,
    onWelcomeClick: () -> Unit
) {
    var identifiant by remember { mutableStateOf("") }
    var motDePasse by remember { mutableStateOf("") }

    var message by remember { mutableStateOf("") }

    val repository = remember { AuthRepository() }
    val scope = rememberCoroutineScope()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(modifier = Modifier.fillMaxWidth()) {
                IconButton(onClick = onWelcomeClick) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour")
                }
            }

            Image(
                painter = painterResource(R.drawable.logo_tikeo),
                contentDescription = "Logo Tikéo",
                modifier = Modifier.size(72.dp)
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = "Bon retour sur Tikéo",
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary
            )
            Text(
                text = "Connectez-vous pour réserver et suivre votre ticket.",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(20.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, BorderColor)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    // Onglets : Connexion (actif) et Inscription
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(MaterialTheme.shapes.medium)
                            .background(MaterialTheme.colorScheme.background)
                            .padding(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(MaterialTheme.shapes.medium)
                                .background(MaterialTheme.colorScheme.surface)
                                .clickable { }
                                .padding(12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Connexion",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                        }
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(MaterialTheme.shapes.medium)
                                .clickable(onClick = onRegisterClick)
                                .padding(12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Inscription",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextSecondary
                            )
                        }
                    }

                    Spacer(Modifier.height(16.dp))

                    Text(
                        text = "Téléphone ou e-mail",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextPrimary
                    )
                    OutlinedTextField(
                        value = identifiant,
                        onValueChange = { identifiant = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Ex. 21A0000") },
                        singleLine = true,
                        shape = MaterialTheme.shapes.medium
                    )

                    Spacer(Modifier.height(12.dp))

                    Text(
                        text = "Mot de passe",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextPrimary
                    )
                    OutlinedTextField(
                        value = motDePasse,
                        onValueChange = { motDePasse = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Votre mot de passe") },
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        shape = MaterialTheme.shapes.medium
                    )

                    TextButton(onClick = { }) {
                        Text(
                            text = "Mot de passe oublié ?",
                            style = MaterialTheme.typography.labelSmall,
                            color = Primary
                        )
                    }

                    Spacer(Modifier.height(8.dp))

                    Button(
                        onClick = {
                            scope.launch {
                                message = "Connexion en cours..."

                                val result = withContext(Dispatchers.IO) {
                                    repository.login(identifiant, motDePasse)
                                }

                                message = if (result.isSuccess) {
                                    "Bienvenue ${result.getOrNull()?.data?.prenom} !"
                                } else {
                                    result.exceptionOrNull()?.message ?: "Erreur de connexion"
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Text("Se connecter", style = MaterialTheme.typography.titleMedium)
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            OutlinedButton(
                onClick = { /* connexion temporaire : callback à demander à Desire */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = MaterialTheme.shapes.medium
            ) {
                Text(
                    text = "Connexion temporaire (signature seule)",
                    style = MaterialTheme.typography.titleMedium,
                    color = Primary
                )
            }

            Text(
                text = "Pour signer depuis le téléphone d'une autre personne. Aucun mot de passe n'est conservé.",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(Modifier.weight(1f))

            Text(
                text = "Université de Douala · Secrétariat",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )
        }
    }
}