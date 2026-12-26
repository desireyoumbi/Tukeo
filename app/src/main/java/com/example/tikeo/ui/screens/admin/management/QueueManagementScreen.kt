package com.example.tikeo.ui.screens.admin.management

import com.example.tikeo.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.tikeo.ui.components.bottomBarNav
import com.example.tikeo.ui.components.bottomTopBarTikeo
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color

import androidx.compose.material3.*
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.tikeo.ui.screens.admin.sessions.BoiteIcone
import com.example.tikeo.ui.theme.BleuFonce
import com.example.tikeo.ui.theme.PrimaryDark
import com.example.tikeo.ui.theme.vertClair

// La page complète : barres communes + contenu
@Composable
fun NouvelleSessionPage(navController: NavHostController) {
    Scaffold(
        topBar = {
            Surface(
                color = BleuFonce

            ) {
                Box(Modifier.statusBarsPadding()){
                    bottomTopBarTikeo(
                        texte = "Nouvelle session",
                        nom = "S",
                        prenom = "E",
                        onBackClick = { navController.popBackStack() }
                    )
                }

            }

        },
        bottomBar = { bottomBarNav(navController = navController) }
    ) { innerPadding ->
        NouvelleSessionScreen(modifier = Modifier.padding(innerPadding))
    }
}

// Bloc avec les boutons − et +
@Composable
fun TailleDesLots(taille: Int, onMoins: () -> Unit, onPlus: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth(), colors = cardColors(containerColor = Color.White )) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("Taille des lots", Modifier.weight(1f))
            OutlinedButton(
                onClick = onMoins,
                shape = RoundedCornerShape(8.dp),
                ) { Text("−") }
            Text("$taille", Modifier.padding(horizontal = 16.dp))
            OutlinedButton(
                shape = RoundedCornerShape(4.dp),
                onClick = onPlus) { Text("+") }
        }
    }
}

@Composable
fun NouvelleSessionScreen(modifier: Modifier = Modifier) {
    // États : les choix faits par l'utilisateur
    var type by remember { mutableStateOf("Session de retrait") }
    var service by remember { mutableStateOf("Relevés de notes") }
    var date by remember { mutableStateOf("01/12/2026") }
    var heure by remember { mutableStateOf("08:00") }
    var taille by remember { mutableIntStateOf(20) }

    // Données d'exemple, en attendant le vrai fichier
    val etudiants = 60
    val lots = (etudiants + taille - 1) / taille // division arrondie au-dessus

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Type de session
        SelecteurType(choix = type, onChoix = {type = it})

        // 2. Service concerné
        Text("Service concerné", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            for (option in listOf("Relevés de notes", "Cartes d'étudiant")) {
                Choix(option, service == option, Modifier.weight(1f)) { service = option }
            }
        }

        // 3. Date et heure
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Liste("Date", date, listOf("01/12/2026", "02/12/2026"), Modifier.weight(1f)) { date = it }
            Liste("Heure", heure, listOf("08:00", "10:00", "14:00"), Modifier.weight(1f)) { heure = it }
        }

        // 4. Taille des lots
        TailleDesLots(
            taille = taille,
            onMoins = { if (taille > 1) taille-- },
            onPlus = { taille++ }
        )
        Text("Lot 1 : tickets 1 à $taille · Lot 2 : tickets ${taille + 1} à ${taille * 2}")

        // 5. Liste des étudiants
        Card(modifier = Modifier.fillMaxWidth(), colors = cardColors(containerColor = Color.White )) {
            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                BoiteIcone(R.drawable.ic_task, vertClair)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("Liste des étudiants")
                    Text("etudiants_releves.csv · $etudiants étudiants")
                }
                OutlinedButton(
                    shape = RoundedCornerShape(8.dp),
                    onClick = { /* plus tard : choisir un fichier */ }) {
                    Text("Changer")
                }
            }
        }

        // 6. Résumé
        Surface(color = MaterialTheme.colorScheme.primaryContainer) {
            Text(
                "$etudiants étudiants répartis en $lots lot(s) de $taille maximum. Ils seront notifiés dès que ça sera programmé.",
                modifier = Modifier.padding(16.dp)
            )
        }

        // 7. Bouton principal
        Button(
            onClick = { /* plus tard : enregistrer la session */ },
            modifier = Modifier.fillMaxWidth(),
            colors = buttonColors(containerColor = Color(0xFF14214D)),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("Programmer la session", fontSize = 20.sp)
        }
    }
}

// Carte sélectionnable, réutilisée pour le type et le service
@Composable
fun Choix(texte: String, choisi: Boolean, modifier: Modifier, onClick: () -> Unit) {
    OutlinedCard(
        onClick = onClick,
        modifier = modifier,
       shape = RoundedCornerShape(8.dp),
        // bordure colorée
        border = BorderStroke(
            if (choisi) 2.dp else 1.dp,
            if (choisi) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
        )
    ) {
        Row(Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = choisi, onClick = null) // la carte gère le clic
            Text(texte, Modifier.padding(start = 8.dp))
        }
    }
}

// Liste déroulante
@Composable
fun Liste(
    titre: String,
    valeur: String,
    options: List<String>,
    modifier: Modifier,
    onChoix: (String) -> Unit
) {
    var ouverte by remember { mutableStateOf(false) } // menu visible ou non

    Column(modifier) {
        Text(titre)
        Box {
            Button(onClick = { ouverte = true },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color.DarkGray),
                shape = RoundedCornerShape(8.dp)){
                Text("$valeur  ▾")
            }
            DropdownMenu(expanded = ouverte, onDismissRequest = { ouverte = false }) {
                for (option in options) {
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            onChoix(option) // transmet le choix au parent
                            ouverte = false
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun SelecteurType(choix: String, onChoix:(String)->Unit){
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = RoundedCornerShape(12.dp)
    ){
        Row(Modifier.padding(4.dp)) {
            for (option in listOf("Session de retrait", "Rattrapage")) {
                val actif = option == choix
                Surface(
                    onClick = { onChoix(option) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(8.dp),
                    color = if (actif) MaterialTheme.colorScheme.surface
                    else Color.Transparent,
                    shadowElevation = if (actif) 2.dp else 0.dp
                ) {
                    Text(
                        option,
                        modifier = Modifier.padding(vertical = 14.dp),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.titleMedium

                    )
                }
            }
        }
    }
}
