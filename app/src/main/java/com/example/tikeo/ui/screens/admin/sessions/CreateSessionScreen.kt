package com.example.tikeo.ui.screens.admin.sessions


import com.example.tikeo.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardDefaults.cardColors
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.tikeo.ui.components.bottomBarNav
import com.example.tikeo.ui.components.bottomTopBarTikeo
import com.example.tikeo.ui.screens.admin.management.NouvelleSessionScreen
import com.example.tikeo.ui.theme.BleuFonce
import com.example.tikeo.ui.theme.Error
import com.example.tikeo.ui.theme.PrimaryDark
import com.example.tikeo.ui.theme.SurfaceWhite
import com.example.tikeo.ui.theme.Warning
import com.example.tikeo.ui.theme.WarningText
import com.example.tikeo.ui.theme.violet
import com.example.tikeo.ui.theme.vertClair


@Composable
fun CreateSession(navController: NavHostController) {
    Scaffold(
        topBar = {
            Surface(
                color = BleuFonce

            ) {
                Box(Modifier.statusBarsPadding()){
                    bottomTopBarTikeo(
                        texte = "Tableau de bord",
                        nom = "S",
                        prenom = "E",
                        onBackClick = { navController.popBackStack() }
                    )
                }

            }

        },
        bottomBar = { bottomBarNav(navController = navController) }
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            suivi(onOuvrir = {})
            sectionAvenir()
        }
    }
}

//bloc pour retrait des releves de notes
@Composable
fun suivi(onOuvrir:() -> Unit){
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = cardColors(containerColor = Color.White )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Retrait des relevés de notes",
                    Modifier.weight(1f),
                    style = MaterialTheme.typography.titleMedium,
                )
                Surface(color = PrimaryDark.copy(alpha = 0.1f), shape = RoundedCornerShape(50)) {
                    Text(
                        "En cours",
                        Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        color = Color(0xFF1E3A8A)
                    )
                }
            }
                Text(
                    "Mardi 24 Novembre 2026 . 3 lots de 20", color = Color.Gray
                )
                //Bloc jaune
                Surface(color = Color(0xFFFFF1D6), shape = RoundedCornerShape(12.dp)) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            "Ticket pointé", Modifier.weight(1f), color = Color(0xFF7A4B12)
                        )
                        Text(
                            "N° 9", color =Color(0xFF7A4B12), style = MaterialTheme.typography.headlineMedium
                        )
                    }
                }
                //Les 3 cases de mm longeur
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CaseStat("7", "Servis", vertClair, Color(0xFFE0F4E8), Modifier.weight(1f))
                    CaseStat("1", "Absent", Color(0xFFB42318), Color(0xFFFDE8E8), Modifier.weight(1f))
                    CaseStat("51", "En attente", Color(0xFF334155), Color(0xFFEEF1F6), Modifier.weight(1f))
                }

                // le bouton suivi
                Button(
                    onClick = onOuvrir,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = buttonColors(containerColor = Color(0xFF14214D))
                ) {
                    Text(
                        "Ouvrir le suivi",
                        color = SurfaceWhite
                    )
                }
            }
    }
}
//la case qui sera utilisées pour toutes les autres cases colorées
@Composable
fun CaseStat(nombre: String, libelle: String, texte: Color, fond: Color, modifier: Modifier){
    Surface(modifier, color = fond, contentColor = texte, shape = RoundedCornerShape(12.dp)) {
        Column(Modifier.padding(12.dp)) {
            Text(nombre, style = MaterialTheme.typography.headlineMedium)
            Text(libelle, style = MaterialTheme.typography.bodySmall)
        }
    }
}
//creer et programmer une session puis à venir
@Composable
fun sectionAvenir(){
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        //creer une session: ici on appele la fonction qui le gère
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Raccourci(
                R.drawable.baseline_add_24,
                "Créer une session",
                PrimaryDark, Modifier.weight(1f))
            Raccourci(
                R.drawable.ic_replay,
                "Programmer le rattrapage",
                violet, Modifier.weight(1f))
        }
        Text("A venir", style = MaterialTheme.typography.titleMedium)
        //appel de la fonction qui affiche les trucs à venir
        CarteSession(
            R.drawable.baseline_calendar_today_24,
            "Ratrait des cartes d'étudiant",
            "Mardi 1er décembre 2026 . 08:00",
            "Programmée",
            PrimaryDark
        )
        CarteSession(
            R.drawable.ic_replay,
            "Rattrapage des relevés",
            "Date à programmer . 1 absent inscrit",
            "Rattrapage",
            violet

        )
    }
}

//les fonctions reutilisables

@Composable
fun BoiteIcone(icone: Int, couleur: Color){
    Surface(color = couleur.copy(alpha = 0.1f),
        shape = RoundedCornerShape(12.dp)) {
        Icon(painterResource(icone), null, Modifier.padding(10.dp).size(24.dp), tint = couleur)
    }
}

@Composable
fun Raccourci(icone: Int, texte: String, couleur: Color, modifier: Modifier){
    Card(modifier, colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            BoiteIcone(icone, couleur)
            Spacer(Modifier.width(8.dp))
            Text(texte, style = MaterialTheme.typography.titleSmall)
        }
    }
}

@Composable
fun CarteSession(icone: Int, titre: String, details: String, badge: String, couleur: Color){
   Card(
       colors = cardColors(containerColor = Color.White)
   ) {
       Row(Modifier.padding(16.dp)) {
           BoiteIcone(icone, couleur)
           Spacer(Modifier.width(12.dp))
           Column(Modifier.weight(1f)) {
               Text(titre, style = MaterialTheme.typography.titleMedium)
               Text(details, style = MaterialTheme.typography.labelMedium)
           }
           Surface(color = couleur.copy(alpha = 0.1f), shape = RoundedCornerShape(50)){
               Text(badge, Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                   color = couleur, style = MaterialTheme.typography.labelMedium)
           }
       }
   }
}


