
package com.example.tikeo.ui.screens.student.account

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.tooling.preview.Preview
import com.example.tikeo.ui.components.bottomBarNav
import com.example.tikeo.ui.components.bottomTopBarTikeo
import com.example.tikeo.ui.theme.TikeoTheme


// 1. model des informations du profil etudiant


data class StudentProfile(
    val nom: String,
    val prenom: String,
    val matricule: String,
    val email: String,
    val telephone: String,
    val role: String = "Compte étudiant"
)


// 2. Ecran principal du profil


@Composable
fun ProfileScreen(
    navController: NavHostController,
    profile: StudentProfile? = null,
    onEditProfile: () -> Unit = {},
    onLogout: () -> Unit = {}
) {

    var selectedLanguage by remember {
        mutableStateOf("Français")
    }

    var notificationsEnabled by remember {
        mutableStateOf(true)
    }

    Scaffold(
        topBar = {
            bottomTopBarTikeo(
                texte = "Profil et préférences",
                nom = profile?.nom.orEmpty(),
                prenom = profile?.prenom.orEmpty(),
                afficherRetour = true
            )
        },

        bottomBar = {
            bottomBarNav(navController)
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),

            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Affiche les informations uniquement si un profil existe.
            if (profile != null) {

                ProfileInformationCard(
                    profile = profile,
                    onEditProfile = onEditProfile
                )

            } else {

                EmptyProfile()
            }

            // Preferenrences de langue et de notification.
            PreferencesCard(
                selectedLanguage = selectedLanguage,
                onLanguageChange = {
                    selectedLanguage = it
                },
                notificationsEnabled = notificationsEnabled,
                onNotificationsChange = {
                    notificationsEnabled = it
                }
            )

            // La deconnexion n'est proposée que pour un compte existant.
            if (profile != null) {

                OutlinedButton(
                    onClick = onLogout,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Logout,
                        contentDescription = "Déconnexion",
                        tint = MaterialTheme.colorScheme.error
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "Se déconnecter",
                        color = MaterialTheme.colorScheme.error,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}


// 3. Etat du profil etudiant


@Composable
fun EmptyProfile() {

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = MaterialTheme.shapes.large
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(28.dp),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Aucune information de profil disponible",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Les informations de votre compte apparaîtront ici après votre inscription.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}


// 4. Carte des informations personnelless


@Composable
fun ProfileInformationCard(
    profile: StudentProfile,
    onEditProfile: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {

        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            // Avatar et identite.
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Surface(
                    modifier = Modifier.size(64.dp),
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primary
                ) {

                    Box(contentAlignment = Alignment.Center) {

                        Text(
                            text = "${profile.prenom.firstOrNull() ?: ""}${profile.nom.firstOrNull() ?: ""}".uppercase(),
                            color = MaterialTheme.colorScheme.onPrimary,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {

                    Text(
                        text = "${profile.prenom} ${profile.nom}",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Matricule ${profile.matricule}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            text = profile.role,
                            modifier = Modifier.padding(
                                horizontal = 12.dp,
                                vertical = 5.dp
                            ),
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            }

            HorizontalDivider()

            // Coordonnees du compte.
            ProfileDetailRow("E-mail", profile.email)
            ProfileDetailRow("Téléphone", profile.telephone)

            // Modification du profil.
            OutlinedButton(
                onClick = onEditProfile,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text("Modifier le profil")
            }
        }
    }
}


// 5. Affichage d'une information d'un profil


@Composable
fun ProfileDetailRow(
    label: String,
    value: String
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = label,
            modifier = Modifier.weight(0.35f),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Text(
            text = value,
            modifier = Modifier.weight(0.65f),
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.End
        )
    }
}


// 6. Carte des preferences


@Composable
fun PreferencesCard(
    selectedLanguage: String,
    onLanguageChange: (String) -> Unit,
    notificationsEnabled: Boolean,
    onNotificationsChange: (Boolean) -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {

        Column(modifier = Modifier.padding(18.dp)) {

            Text(
                text = "Langue",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            // Selection du français.
            Row(verticalAlignment = Alignment.CenterVertically) {

                RadioButton(
                    selected = selectedLanguage == "Français",
                    onClick = {
                        onLanguageChange("Français")
                    }
                )

                Text("Français")
            }

            // Selection de l'anglais.
            Row(verticalAlignment = Alignment.CenterVertically) {

                RadioButton(
                    selected = selectedLanguage == "English",
                    onClick = {
                        onLanguageChange("English")
                    }
                )

                Text("English")
            }

            HorizontalDivider()

            Spacer(modifier = Modifier.height(12.dp))

            // Activation ou desactivation des notifications.
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column(modifier = Modifier.weight(1f)) {

                    Text(
                        text = "Notifications de passage",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Tour arrivé, personnes restantes",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Checkbox(
                    checked = notificationsEnabled,
                    onCheckedChange = onNotificationsChange
                )
            }
        }
    }
}


// 7. Preview du  profil sans donnees

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProfileScreenPreview() {

    TikeoTheme {

        ProfileScreen(
            navController = rememberNavController(),
            profile = null
        )
    }
}
