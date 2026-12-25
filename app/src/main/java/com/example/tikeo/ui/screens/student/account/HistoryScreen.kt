
package com.example.tikeo.ui.screens.student.account

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.tikeo.ui.components.bottomBarNav
import com.example.tikeo.ui.components.bottomTopBarTikeo
import com.example.tikeo.ui.theme.TikeoTheme

//1 Statut possible d'un ticket
enum class TicketStatus {
    SERVED,
    ABSENT,
    CANCELLED
}

// 2 Structure de donnees d'un ticket

data class TicketHistory(
    val id: String,
    val service: String,
    val date: String,
    val ticketNumber: Int,
    val lotNumber: Int,
    val status: TicketStatus,
    val description: String,
    val isMakeup: Boolean = false
)

// 3. Filtre de l'historique

enum class HistoryFilter(val label: String) {
    ALL("Tous"),
    SERVED("Servis"),
    ABSENT("Absences"),
    CANCELLED("Annulés")
}

// 4. Ecran principale de l'historique

@Composable
fun HistoryScreen(
    navController: NavHostController,
    nom: String = "",
    prenom: String = "",
    tickets: List<TicketHistory> = emptyList()
) {

    // Filtre sélectionne.
    var selectedFilter by remember {
        mutableStateOf(HistoryFilter.ALL)
    }

    // Application du filtre sur les tickets recus.
    val filteredTickets = when (selectedFilter) {

        HistoryFilter.ALL -> tickets

        HistoryFilter.SERVED -> tickets.filter {
            it.status == TicketStatus.SERVED
        }

        HistoryFilter.ABSENT -> tickets.filter {
            it.status == TicketStatus.ABSENT
        }

        HistoryFilter.CANCELLED -> tickets.filter {
            it.status == TicketStatus.CANCELLED
        }
    }

    Scaffold(
        topBar = {
            bottomTopBarTikeo(
                texte = "Historique",
                nom = nom,
                prenom = prenom,
                afficherRetour = false,
                onBackClick = {
                    navController.popBackStack()
                }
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
        ) {

            // Filtres horizontaux.
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 12.dp),

                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                HistoryFilter.values().forEach { filter ->

                    FilterChip(
                        selected = selectedFilter == filter,
                        onClick = {
                            selectedFilter = filter
                        },
                        label = {
                            Text(filter.label)
                        }
                    )
                }
            }

            // Affichage de l'etat vide ou des tickets.
            if (filteredTickets.isEmpty()) {

                EmptyHistory()

            } else {

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),

                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {

                    items(
                        items = filteredTickets,
                        key = { it.id }
                    ) { ticket ->

                        TicketCard(ticket)
                    }
                }
            }
        }
    }
}

// 5. Etat vide de l'historique

@Composable
fun EmptyHistory() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Surface(
                modifier = Modifier.size(88.dp),
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer
            ) {

                Box(contentAlignment = Alignment.Center) {

                    Icon(
                        imageVector = Icons.Default.History,
                        contentDescription = "Historique vide",
                        modifier = Modifier.size(42.dp),
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Aucun ticket pour le moment",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Vos tickets apparaîtront ici après vos réservations et vos passages.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

// 6. Carte d'un ticket

@Composable
fun TicketCard(ticket: TicketHistory) {

    // Libelle, couleurs et icone associes au statut.
    val statusLabel = when (ticket.status) {
        TicketStatus.SERVED -> "Servi"
        TicketStatus.ABSENT -> "Absent"
        TicketStatus.CANCELLED -> "Annulé"
    }

    val statusBackground = when (ticket.status) {
        TicketStatus.SERVED -> MaterialTheme.colorScheme.primaryContainer
        TicketStatus.ABSENT -> MaterialTheme.colorScheme.errorContainer
        TicketStatus.CANCELLED -> MaterialTheme.colorScheme.surfaceVariant
    }

    val statusForeground = when (ticket.status) {
        TicketStatus.SERVED -> MaterialTheme.colorScheme.onPrimaryContainer
        TicketStatus.ABSENT -> MaterialTheme.colorScheme.onErrorContainer
        TicketStatus.CANCELLED -> MaterialTheme.colorScheme.onSurfaceVariant
    }

    val statusIcon = when (ticket.status) {
        TicketStatus.SERVED -> Icons.Default.Check
        TicketStatus.ABSENT -> Icons.Default.Close
        TicketStatus.CANCELLED -> Icons.Default.Block
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            verticalAlignment = Alignment.Top
        ) {

            // Icone du statut.
            Surface(
                modifier = Modifier.size(48.dp),
                shape = MaterialTheme.shapes.medium,
                color = statusBackground
            ) {

                Box(contentAlignment = Alignment.Center) {

                    Icon(
                        imageVector = statusIcon,
                        contentDescription = statusLabel,
                        tint = statusForeground,
                        modifier = Modifier.size(25.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Informations du ticket.
            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = ticket.service,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "${ticket.date} · Ticket n° ${ticket.ticketNumber} · Lot ${ticket.lotNumber}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = ticket.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Badge du statut.
            Surface(
                shape = CircleShape,
                color = statusBackground
            ) {

                Text(
                    text = statusLabel,
                    modifier = Modifier.padding(
                        horizontal = 10.dp,
                        vertical = 5.dp
                    ),
                    color = statusForeground,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        // Mention de rattrapage si necessaire.
        if (ticket.isMakeup) {

            Surface(
                modifier = Modifier.padding(
                    start = 76.dp,
                    bottom = 12.dp
                ),
                shape = CircleShape,
                color = MaterialTheme.colorScheme.secondaryContainer
            ) {

                Text(
                    text = "Rattrapage",
                    modifier = Modifier.padding(
                        horizontal = 12.dp,
                        vertical = 5.dp
                    ),
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    fontSize = 12.sp
                )
            }
        }
    }
}

// 7. Preview : Historique vide
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HistoryScreenPreview() {

    TikeoTheme {

        HistoryScreen(
            navController = rememberNavController(),
            tickets = emptyList()
        )
    }
}
