package com.example.tikeo.ui.screens.student.account

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.tikeo.R
import com.example.tikeo.ui.components.bottomBarNav
import com.example.tikeo.ui.components.bottomTopBarTikeo
import com.example.tikeo.ui.screens.admin.sessions.BoiteIcone
import com.example.tikeo.ui.theme.BleuFonce

// Les types d'alertes, chacun avec son icône et sa couleur
enum class TypeAlerte(val icone: Int, val couleur: Color) {
    VOTRE_TOUR(R.drawable.baseline_check_circle_24, Color.White),
    TOUR_PROCHE(R.drawable.baseline_schedule_24, Color(0xFFB45309)),
    SUSPENDUE(R.drawable.baseline_pause_24, Color(0xFFB42318)),
    RAPPEL(R.drawable.baseline_notifications_24, Color(0xFF4F46A5)),
    OUVERTE(R.drawable.baseline_calendar_today_24, Color(0xFF1D4ED8))
}

// Une alerte : ce que le backend devra fournir
data class Alerte(val type: TypeAlerte, val titre: String, val message: String, val heure: String)

// Données d'exemple
val alertesExemple = listOf(
    Alerte(TypeAlerte.VOTRE_TOUR, "C'est votre tour !", "Présentez-vous au guichet avec le ticket N° 24.", "Maintenant"),
    Alerte(TypeAlerte.TOUR_PROCHE, "Votre tour approche", "Il reste 3 personnes avant vous.", "Il y a 6 min"),
    Alerte(TypeAlerte.SUSPENDUE, "Session suspendue", "Reprise prévue à 10:15, votre place est gardée.", "09:50"),
    Alerte(TypeAlerte.RAPPEL, "Rappel", "Retrait des relevés aujourd'hui à 08:00.", "07:00"),
    Alerte(TypeAlerte.OUVERTE, "Session ouverte", "Les réservations pour les relevés sont ouvertes.", "Hier")
)

// La page complète : barres communes + contenu
@Composable
fun NotificationsPage(navController: NavHostController) {
    Scaffold(
        topBar = {
            Surface(color = BleuFonce, contentColor = Color.White) {
                Box(Modifier.statusBarsPadding()) {
                    bottomTopBarTikeo(
                        texte = "Notifications",
                        nom = "S",
                        prenom = "E",
                        onBackClick = { navController.popBackStack() }
                    )
                }
            }
        },
        bottomBar = { bottomBarNav(navController = navController) }
    ) { innerPadding ->
        ContenuNotifications(
            alertes = alertesExemple,
            suspendue = false,
            modifier = Modifier.padding(innerPadding)
        )
    }
}

// Le contenu reçoit les données : il ne les cherche pas lui-même
@Composable
fun ContenuNotifications(alertes: List<Alerte>, suspendue: Boolean, modifier: Modifier = Modifier) {
    // LazyColumn défile déjà : ne pas ajouter verticalScroll
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item { EtatSession(suspendue) }                  // bandeau du haut
        items(alertes) { alerte -> CarteAlerte(alerte) } // une carte par alerte
    }
}

// Bandeau vert (en cours) ou rouge (suspendue)
@Composable
fun EtatSession(suspendue: Boolean) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = if (suspendue) Color(0xFFFDE8E8) else Color(0xFFE0F4E8),
        contentColor = if (suspendue) Color(0xFFB42318) else Color(0xFF14532D),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            if (suspendue) "Session suspendue" else "Session en cours",
            modifier = Modifier.padding(14.dp),
            style = MaterialTheme.typography.titleSmall
        )
    }
}

// Carte d'une alerte
@Composable
fun CarteAlerte(alerte: Alerte) {
    val urgent = alerte.type == TypeAlerte.VOTRE_TOUR

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (urgent) BleuFonce else Color.White,
            contentColor = if (urgent) Color.White else Color(0xFF1F2937)
        )
    ) {
        Row(Modifier.padding(14.dp)) {
            BoiteIcone(alerte.type.icone, alerte.type.couleur)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(alerte.titre, style = MaterialTheme.typography.titleMedium)
                Text(alerte.message, style = MaterialTheme.typography.bodyMedium)
                Text(alerte.heure, style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}