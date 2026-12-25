
package com.example.tikeo.ui.screens.admin.management

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.tikeo.ui.theme.TikeoTheme


// 1. Model d'une session terminee


data class AdminSessionHistory(
    val id: String,
    val serviceName: String,
    val date: String,
    val servedCount: Int,
    val absentCount: Int,
    val averageTime: Int,
    val isMakeup: Boolean = false
)
// Ecran principale de l'historique administrateur

@Composable
fun AdminHistoryScreen(
    navController: NavHostController,
    adminInitials: String = "",
    sessions: List<AdminSessionHistory> = emptyList(),
    onViewStudentClick: () -> Unit = {},
    onReportClick: (AdminSessionHistory) -> Unit = {}
) {

    Scaffold(
        // Empeche la barre superieure de passer sous la barre d'etat Android.
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),

        topBar = {
            AdminHistoryTopBar(
                initials = adminInitials,
                onViewStudentClick = onViewStudentClick
            )
        },

        bottomBar = {
            AdminBottomBar(
                navController = navController
            )
        },

        containerColor = Color(0xFFF4F7FF)
    ) { innerPadding ->

        // Affichage des sessions disponibles.
        if (sessions.isEmpty()) {

            AdminEmptyHistory(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )

        } else {

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp),

                contentPadding = PaddingValues(
                    top = 16.dp,
                    bottom = 16.dp
                ),

                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                items(
                    items = sessions,
                    key = { it.id }
                ) { session ->

                    AdminSessionCard(
                        session = session,
                        onReportClick = {
                            onReportClick(session)
                        }
                    )
                }
            }
        }
    }
}


// 3. Barre supperieur administrateur


@Composable
fun AdminHistoryTopBar(
    initials: String,
    onViewStudentClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF172554))
            .padding(horizontal = 16.dp, vertical = 14.dp),

        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        // Titres de l'espace administrateur.
        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = "ESPACE ADMINISTRATEUR",
                color = Color(0xFFCBD5E1),
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )

            Text(
                text = "Historique",
                color = Color.White,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }

        // Bouton pour basculer vers la vue étudiant.
        Surface(
            onClick = onViewStudentClick,
            shape = CircleShape,
            color = Color(0xFF33477D)
        ) {

            Row(
                modifier = Modifier.padding(
                    horizontal = 12.dp,
                    vertical = 9.dp
                ),

                verticalAlignment = Alignment.CenterVertically
            ) {

                // Icône personnalisée  .
                ViewSwitchIcon(
                    modifier = Modifier.size(18.dp),
                    tint = Color.White
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    text = "Vue étudiant",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.sp
                )
            }
        }

        Spacer(modifier = Modifier.width(10.dp))

        // Avatar de l'administrateur.
        Surface(
            modifier = Modifier.size(40.dp),
            shape = CircleShape,
            color = Color.White
        ) {

            Box(contentAlignment = Alignment.Center) {

                Text(
                    text = initials,
                    color = Color(0xFF172554),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}


// 4. Icone deux fleches supperposees


@Composable
fun ViewSwitchIcon(
    modifier: Modifier = Modifier,
    tint: Color = Color.White
) {

    Canvas(modifier = modifier) {

        // Mise à l'echelle du dessin SVG original (24 x 24).
        val scale = size.width / 24f
        val stroke = 2.5f * scale

        // Première flèche : ligne horizontale vers la droite.
        drawLine(
            color = tint,
            start = Offset(3f * scale, 8f * scale),
            end = Offset(20f * scale, 8f * scale),
            strokeWidth = stroke,
            cap = StrokeCap.Round
        )

        // Pointe de la premiere fleche.
        drawLine(
            color = tint,
            start = Offset(16f * scale, 4f * scale),
            end = Offset(20f * scale, 8f * scale),
            strokeWidth = stroke,
            cap = StrokeCap.Round
        )

        drawLine(
            color = tint,
            start = Offset(20f * scale, 8f * scale),
            end = Offset(16f * scale, 12f * scale),
            strokeWidth = stroke,
            cap = StrokeCap.Round
        )

        // Deuxieme flèche : ligne horizontale vers la gauche.
        drawLine(
            color = tint,
            start = Offset(21f * scale, 16f * scale),
            end = Offset(4f * scale, 16f * scale),
            strokeWidth = stroke,
            cap = StrokeCap.Round
        )

        // Pointe de la deuxième fleche.
        drawLine(
            color = tint,
            start = Offset(8f * scale, 12f * scale),
            end = Offset(4f * scale, 16f * scale),
            strokeWidth = stroke,
            cap = StrokeCap.Round
        )

        drawLine(
            color = tint,
            start = Offset(4f * scale, 16f * scale),
            end = Offset(8f * scale, 20f * scale),
            strokeWidth = stroke,
            cap = StrokeCap.Round
        )
    }
}

//5. Etat de l'historique administrateur

@Composable
fun AdminEmptyHistory(
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier.padding(24.dp),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Icon(
                imageVector = Icons.Default.History,
                contentDescription = "Historique vide",
                modifier = Modifier.size(64.dp),
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Aucune session terminée",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Les sessions terminées et leurs statistiques apparaîtront ici.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// Carte d'une session terminee

@Composable
fun AdminSessionCard(
    session: AdminSessionHistory,
    onReportClick: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            // Nom du service et statut de la session.
            Row(
                verticalAlignment = Alignment.Top
            ) {

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = session.serviceName,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = session.date,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Badge de session terminee ou de rattrapage.
                Surface(
                    shape = CircleShape,
                    color = if (session.isMakeup)
                        Color(0xFFEDE9FE)
                    else
                        Color(0xFFDCFCE7)
                ) {

                    Text(
                        text = if (session.isMakeup)
                            "Rattrapage"
                        else
                            "Terminée",

                        modifier = Modifier.padding(
                            horizontal = 10.dp,
                            vertical = 6.dp
                        ),

                        color = if (session.isMakeup)
                            Color(0xFF6D28D9)
                        else
                            Color(0xFF15803D),

                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Trois indicateurs statistiques.
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                StatisticBox(
                    value = session.servedCount.toString(),
                    label = "servis",
                    backgroundColor = Color(0xFFDCFCE7),
                    textColor = Color(0xFF15803D),
                    modifier = Modifier.weight(1f)
                )

                StatisticBox(
                    value = session.absentCount.toString(),
                    label = "absents",
                    backgroundColor = Color(0xFFFEE2E2),
                    textColor = Color(0xFFB91C1C),
                    modifier = Modifier.weight(1f)
                )

                StatisticBox(
                    value = "${session.averageTime} min",
                    label = "par étudiant",
                    backgroundColor = Color(0xFFE8EDF6),
                    textColor = Color(0xFF334155),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Acces au rapport de la session.
            TextButton(
                onClick = onReportClick,
                contentPadding = PaddingValues(0.dp)
            ) {

                Text(
                    text = "Voir le rapport",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

//7. Composants d'une statistique

@Composable
fun StatisticBox(
    value: String,
    label: String,
    backgroundColor: Color,
    textColor: Color,
    modifier: Modifier = Modifier
) {

    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        color = backgroundColor
    ) {

        Column(
            modifier = Modifier.padding(
                horizontal = 8.dp,
                vertical = 12.dp
            ),

            horizontalAlignment = Alignment.Start
        ) {

            Text(
                text = value,
                color = textColor,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = label,
                color = textColor,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

// 8. Bar de navigation administrateur

@Composable
fun AdminBottomBar(
    navController: NavHostController
) {

    // Reccupere la destination actuellement affichee.
    val navBackStackEntry by navController.currentBackStackEntryAsState()

    // Reccupere le nom de la route actuelle.
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar {

        // Accueil administrateur.
        NavigationBarItem(
            selected = currentRoute == "admin_accueil",
            onClick = {
                navController.navigate("admin_accueil")
            },
            icon = {
                Icon(Icons.Default.Home, contentDescription = "Accueil")
            },
            label = {
                Text("Accueil")
            }
        )

        // Gestion des sessions.
        NavigationBarItem(
            selected = currentRoute == "admin_sessions",
            onClick = {
                navController.navigate("admin_sessions")
            },
            icon = {
                Icon(Icons.Default.Timer, contentDescription = "Sessions")
            },
            label = {
                Text("Sessions")
            }
        )

        // Suivi des etudiants.
        NavigationBarItem(
            selected = currentRoute == "admin_suivi",
            onClick = {
                navController.navigate("admin_suivi")
            },
            icon = {
                Icon(Icons.Default.List, contentDescription = "Suivi")
            },
            label = {
                Text("Suivi")
            }
        )

        // Documents administratifs.
        NavigationBarItem(
            selected = currentRoute == "admin_documents",
            onClick = {
                navController.navigate("admin_documents")
            },
            icon = {
                Icon(Icons.Default.Description, contentDescription = "Documents")
            },
            label = {
                Text("Documents")
            }
        )

        // Historique administrateur.
        NavigationBarItem(
            selected = currentRoute == "admin_historique",
            onClick = {
                navController.navigate("admin_historique")
            },
            icon = {
                Icon(Icons.Default.History, contentDescription = "Historique")
            },
            label = {
                Text("Historique")
            }
        )
    }
}

//9. Preview, espace administrateur vide

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AdminHistoryPreview() {

    TikeoTheme {

        AdminHistoryScreen(
            navController = rememberNavController(),
            adminInitials = "",
            sessions = emptyList()
        )
    }
}
