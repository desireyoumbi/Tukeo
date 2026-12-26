
package com.example.tikeo.ui.screens.admin.documents


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn


import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items


import androidx.compose.foundation.shape.CircleShape



import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SettingsAccessibility


import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text


import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

// Alignement, texte et autres propriétés.
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


import com.example.tikeo.ui.theme.BorderColor
import com.example.tikeo.ui.theme.Success
import com.example.tikeo.ui.theme.TextPrimary
import com.example.tikeo.ui.theme.TextSecondary
import com.example.tikeo.ui.theme.TikeoTheme
import com.example.tikeo.ui.theme.Warning
import com.example.tikeo.ui.theme.WarningText

//1. Model de donnee

// Definit les deux categories de documents disponibles.
enum class DocumentCategory(val label: String) {
    RELEVES("Relevés de notes"),
    CARTES("Cartes d'étudiant")
}

// Definit les deux états possibles d'un document.
enum class DocumentStatus(val label: String) {
    A_RETIRER("À retirer"),
    RETIRE("Retiré")
}

// Représente un document associe a un etudiant.
// Ces donnees seront alimentées ulteerieurement par la source de donnees.
data class DocumentRecord(
    val id: String,
    val studentName: String,
    val matricule: String,
    val information: String,
    val category: DocumentCategory,
    val status: DocumentStatus
)

// Definit les trois filtres disponibles sur la page.
private enum class DocumentFilter(val label: String) {
    TOUS("Tous"),
    A_RETIRER("À retirer"),
    RETIRES("Retirés")
}


//2 Ecran  principal de documents

@Composable
fun DocumentScreen(
    // Liste vide par defaut : aucun etudiant fictif n'est affiche.
    documents: List<DocumentRecord> = emptyList(),

    // Actions de navigation qui seront reliees au NavHost.
    onSwitchToStudent: () -> Unit = {},
    onAccueilClick: () -> Unit = {},
    onSessionsClick: () -> Unit = {},
    onSuiviClick: () -> Unit = {},
    onHistoriqueClick: () -> Unit = {}
) {

    // Categorie selectionnee au demarrage.
    var selectedCategory by rememberSaveable {
        mutableStateOf(DocumentCategory.RELEVES)
    }

    // Filtre selectionne au demarrage.
    var selectedFilter by rememberSaveable {
        mutableStateOf(DocumentFilter.TOUS)
    }

    // Texte saisi dans la barre de recherche.
    var searchText by rememberSaveable {
        mutableStateOf("")
    }


   // Calcul des statistiques

    // On recupere uniquement les documents de la categorie choisie.
    val documentsOfCategory = documents.filter {
        it.category == selectedCategory
    }

    // Nombre total de documents.
    val total = documentsOfCategory.size

    // Nombre de documents deja retires.
    val removed = documentsOfCategory.count {
        it.status == DocumentStatus.RETIRE
    }

    // Nombre de documents qui restent a retirer.
    val toRemove = documentsOfCategory.count {
        it.status == DocumentStatus.A_RETIRER
    }


    // Recherche et filtrage

    // Cette liste contient uniquement les documents correspondant
    // e la recherche et au filtre selectionné.
    val visibleDocuments = documentsOfCategory.filter { document ->

        // Recherche par nom ou par matricule.
        val matchesSearch =
            document.studentName.contains(searchText, ignoreCase = true) ||
                    document.matricule.contains(searchText, ignoreCase = true)

        // Verification du statut selon le filtre choisi.
        val matchesFilter = when (selectedFilter) {

            DocumentFilter.TOUS -> true

            DocumentFilter.A_RETIRER ->
                document.status == DocumentStatus.A_RETIRER

            DocumentFilter.RETIRES ->
                document.status == DocumentStatus.RETIRE
        }

        matchesSearch && matchesFilter
    }


    // Structure generale de la page

    // Scaffold organise l'ecran avec :
    // - un en-tête fixe ;
    // - un contenu central ;
    // - une barre de navigation fixe en bas.
    Scaffold(
        modifier = Modifier.fillMaxSize(),

        // Utilise la couleur de fond déjà définie dans le thème.
        containerColor = MaterialTheme.colorScheme.background,

        // Les zones système sont gérées directement par les composants
        // concernés afin d'éviter les doubles espacements.
        contentWindowInsets = WindowInsets(0, 0, 0, 0),

        // En-tête toujours visible.
        topBar = {
            DocumentsHeader(
                onSwitchToStudent = onSwitchToStudent
            )
        },

        // Barre inférieure toujours visible.
        bottomBar = {
            DocumentsBottomBar(
                onAccueilClick = onAccueilClick,
                onSessionsClick = onSessionsClick,
                onSuiviClick = onSuiviClick,
                onHistoriqueClick = onHistoriqueClick
            )
        }

    ) { scaffoldPadding ->

        // Cette colonne ne possède aucun mécanisme de défilement.
        // Les catégories, statistiques, recherche et filtres restent fixes.
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(scaffoldPadding)
                .padding(horizontal = 18.dp)
        ) {

            Spacer(modifier = Modifier.height(18.dp))


            // ------------------------------------------------
            // CATÉGORIES DE DOCUMENTS
            // ------------------------------------------------

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                // Onglet des relevés de notes.
                DocumentCategoryTab(
                    text = DocumentCategory.RELEVES.label,
                    selected = selectedCategory == DocumentCategory.RELEVES,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        selectedCategory = DocumentCategory.RELEVES
                        selectedFilter = DocumentFilter.TOUS
                        searchText = ""
                    }
                )

                // Onglet des cartes d'étudiant.
                DocumentCategoryTab(
                    text = DocumentCategory.CARTES.label,
                    selected = selectedCategory == DocumentCategory.CARTES,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        selectedCategory = DocumentCategory.CARTES
                        selectedFilter = DocumentFilter.TOUS
                        searchText = ""
                    }
                )
            }


            Spacer(modifier = Modifier.height(16.dp))


            // ------------------------------------------------
            // STATISTIQUES
            // ------------------------------------------------

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                // Nombre total de documents.
                DocumentStatistic(
                    value = total,
                    label = "Total",
                    modifier = Modifier.weight(1f)
                )

                // Nombre de documents retirés.
                DocumentStatistic(
                    value = removed,
                    label = "Retirés",
                    modifier = Modifier.weight(1f),
                    status = DocumentStatus.RETIRE
                )

                // Nombre de documents à retirer.
                DocumentStatistic(
                    value = toRemove,
                    label = "À retirer",
                    modifier = Modifier.weight(1f),
                    status = DocumentStatus.A_RETIRER
                )
            }


            Spacer(modifier = Modifier.height(16.dp))


            // ------------------------------------------------
            // BARRE DE RECHERCHE
            // ------------------------------------------------

            OutlinedTextField(
                value = searchText,

                // Actualise le texte pendant la saisie.
                onValueChange = {
                    searchText = it
                },

                modifier = Modifier.fillMaxWidth(),

                // Empêche le texte de passer sur plusieurs lignes.
                singleLine = true,

                shape = MaterialTheme.shapes.medium,

                placeholder = {
                    Text("Rechercher un nom ou un matricule")
                },

                // Icône de recherche.
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Rechercher"
                    )
                },

                // Les couleurs des bordures proviennent du thème existant.
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = BorderColor
                )
            )


            Spacer(modifier = Modifier.height(12.dp))


            // ------------------------------------------------
            // FILTRES
            // ------------------------------------------------

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                // Création des trois filtres à partir de l'énumération.
                DocumentFilter.entries.forEach { filter ->

                    DocumentFilterTab(
                        text = filter.label,
                        selected = selectedFilter == filter,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            selectedFilter = filter
                        }
                    )
                }
            }


            Spacer(modifier = Modifier.height(14.dp))


            // ------------------------------------------------
            // ZONE D'AFFICHAGE DES DOCUMENTS
            // ------------------------------------------------

            // IMPORTANT :
            // LazyColumn est le seul composant défilant de cette page.
            //
            // Son poids lui permet d'occuper l'espace restant entre
            // les filtres et la barre de navigation inférieure.
            //
            // L'en-tête, les statistiques, la recherche, les filtres
            // et la navigation ne bougent donc pas pendant le défilement.
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),

                // Ajoute un espace après le dernier élément.
                contentPadding = PaddingValues(bottom = 12.dp),

                // Espacement entre deux cartes d'étudiants.
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                // Chaque document devient une ligne dans la liste.
                items(
                    items = visibleDocuments,
                    key = { document -> document.id }
                ) { document ->

                    DocumentRow(document = document)
                }
            }
        }
    }
}


// ============================================================
// 3. EN-TÊTE ADMINISTRATEUR
// ============================================================

@Composable
private fun DocumentsHeader(
    onSwitchToStudent: () -> Unit
) {

    // Surface utilise les couleurs du thème de l'application.
    Surface(
        color = MaterialTheme.colorScheme.secondary
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()

                // Évite que le contenu passe sous la barre d'état Android.
                .statusBarsPadding()

                .padding(horizontal = 20.dp, vertical = 12.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            // Partie gauche : titre de l'espace administrateur.
            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = "ESPACE ADMINISTRATEUR",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimary
                )

                Text(
                    text = "Documents",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }


            // Bouton de basculement vers l'espace étudiant.
            Surface(
                onClick = onSwitchToStudent,
                shape = CircleShape,
                color = MaterialTheme.colorScheme.secondary,
                border = BorderStroke(
                    1.dp,
                    MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.45f)
                )
            ) {

                Text(
                    text = "⇄ Vue\nétudiant",
                    modifier = Modifier.padding(
                        horizontal = 16.dp,
                        vertical = 6.dp
                    ),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onPrimary,
                    textAlign = TextAlign.Center
                )
            }


            Spacer(modifier = Modifier.width(10.dp))


            // Avatar de l'administrateur.
            Surface(
                modifier = Modifier.size(40.dp),
                shape = CircleShape,
                color = MaterialTheme.colorScheme.surface
            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Spacer(modifier = Modifier.weight(1f))

                    Text(
                        text = "SE",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}


// ============================================================
// 4. ONGLET DES CATÉGORIES
// ============================================================

@Composable
private fun DocumentCategoryTab(
    text: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    // Surface représente un onglet cliquable.
    Surface(
        onClick = onClick,
        modifier = modifier.height(52.dp),
        shape = MaterialTheme.shapes.medium,

        // La catégorie sélectionnée possede un fond différent.
        color = if (selected) {
            MaterialTheme.colorScheme.surface
        } else {
            MaterialTheme.colorScheme.surfaceVariant
        },

        border = if (selected) {
            BorderStroke(1.dp, BorderColor)
        } else {
            null
        },

        shadowElevation = if (selected) 2.dp else 0.dp
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = text,
                style = MaterialTheme.typography.titleSmall,
                color = TextPrimary,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}


//Carte des statistiques

@Composable
private fun DocumentStatistic(
    value: Int,
    label: String,
    modifier: Modifier = Modifier,
    status: DocumentStatus? = null
) {

    // Determine la couleur de fond selon le type de statistique.
    val backgroundColor = when (status) {

        DocumentStatus.RETIRE ->
            Success.copy(alpha = 0.14f)

        DocumentStatus.A_RETIRER ->
            Warning.copy(alpha = 0.20f)

        null ->
            MaterialTheme.colorScheme.surfaceVariant
    }

    // Détermine la couleur du texte.
    val valueColor = when (status) {

        DocumentStatus.RETIRE -> Success

        DocumentStatus.A_RETIRER -> WarningText

        null -> TextPrimary
    }


    Surface(
        modifier = modifier.height(82.dp),
        color = backgroundColor,
        shape = MaterialTheme.shapes.medium
    ) {

        Column(
            modifier = Modifier.padding(
                horizontal = 12.dp,
                vertical = 8.dp
            ),

            verticalArrangement = Arrangement.Center
        ) {

            // Affiche la valeur calculée.
            Text(
                text = value.toString(),
                style = MaterialTheme.typography.headlineMedium,
                color = valueColor,
                fontWeight = FontWeight.Bold
            )

            // Affiche le nom de la statistique.
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = valueColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}


// ============================================================
// 6. BOUTONS DES FILTRES
// ============================================================

@Composable
private fun DocumentFilterTab(
    text: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    Surface(
        onClick = onClick,
        modifier = modifier.height(42.dp),
        shape = CircleShape,

        // Le filtre actif utilise la couleur principale du thème.
        color = if (selected) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.surface
        },

        border = if (selected) {
            null
        } else {
            BorderStroke(1.dp, BorderColor)
        }
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 4.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,

                color = if (selected) {
                    MaterialTheme.colorScheme.onPrimary
                } else {
                    TextPrimary
                },

                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}


// 7. Ligne d'un etudiant


@Composable
private fun DocumentRow(
    document: DocumentRecord
) {

    // Surface represente la carte contenant les informations.
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shape = MaterialTheme.shapes.medium,
        border = BorderStroke(1.dp, BorderColor)
    ) {

        Row(
            modifier = Modifier.padding(
                horizontal = 16.dp,
                vertical = 14.dp
            ),

            verticalAlignment = Alignment.CenterVertically
        ) {

            // Informations de l'etudiant.
            Column(
                modifier = Modifier.weight(1f)
            ) {

                // Nom de l'etudiant.
                Text(
                    text = document.studentName,
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                // Matricule et informations complementaires.
                Text(
                    text = "${document.matricule} · ${document.information}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }


            Spacer(modifier = Modifier.width(10.dp))


            // Badge indiquant si le document a ete retiré ou non.
            DocumentStatusLabel(
                status = document.status
            )
        }
    }
}



// 8. Barre de statut


@Composable
private fun DocumentStatusLabel(
    status: DocumentStatus
) {

    // Couleur de fond du badge.
    val backgroundColor = if (
        status == DocumentStatus.A_RETIRER
    ) {
        Warning.copy(alpha = 0.20f)
    } else {
        Success.copy(alpha = 0.14f)
    }

    // Couleur du texte du badge.
    val contentColor = if (
        status == DocumentStatus.A_RETIRER
    ) {
        WarningText
    } else {
        Success
    }


    Surface(
        modifier = Modifier.widthIn(
            min = 78.dp,
            max = 96.dp
        ),

        color = backgroundColor,
        shape = CircleShape
    ) {

        Text(
            text = status.label,

            modifier = Modifier.padding(
                horizontal = 8.dp,
                vertical = 6.dp
            ),

            style = MaterialTheme.typography.labelMedium,
            color = contentColor,
            textAlign = TextAlign.Center,

            // Autorise deux lignes pour eviter le debordement.
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}



// 9. Barre de navigation interrieur


@Composable
private fun DocumentsBottomBar(
    onAccueilClick: () -> Unit,
    onSessionsClick: () -> Unit,
    onSuiviClick: () -> Unit,
    onHistoriqueClick: () -> Unit
) {

    Surface(
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 4.dp
    ) {

        // NavigationBar reste fixe au bas de l'ecran.
        // Elle gère elle-même les espaces système inférieurs.
        NavigationBar(
            containerColor = MaterialTheme.colorScheme.surface
        ) {

            // Onglet Accueil.
            NavigationBarItem(
                selected = false,
                onClick = onAccueilClick,
                icon = {
                    Icon(
                        Icons.Default.Home,
                        contentDescription = "Accueil"
                    )
                },
                label = {
                    Text("Accueil")
                }
            )


            // Onglet Sessions.
            NavigationBarItem(
                selected = false,
                onClick = onSessionsClick,
                icon = {
                    Icon(
                        Icons.Default.Event,
                        contentDescription = "Sessions"
                    )
                },
                label = {
                    Text("Sessions")
                }
            )


            // Onglet Suivi.
            NavigationBarItem(
                selected = false,
                onClick = onSuiviClick,
                icon = {
                    Icon(
                        Icons.Default.SettingsAccessibility,
                        contentDescription = "Suivi"
                    )
                },
                label = {
                    Text("Suivi")
                }
            )


            // Onglet Documents : page actuellement sélectionnée.
            NavigationBarItem(
                selected = true,
                onClick = {},
                icon = {
                    Icon(
                        Icons.Default.Description,
                        contentDescription = "Documents"
                    )
                },
                label = {
                    Text("Documents")
                }
            )


            // Onglet Historique.
            NavigationBarItem(
                selected = false,
                onClick = onHistoriqueClick,
                icon = {
                    Icon(
                        Icons.Default.History,
                        contentDescription = "Historique"
                    )
                },
                label = {
                    Text("Historique")
                }
            )
        }
    }
}



// Previsualisation isolée de l'écran Documents dans Android Studio.
@Preview(
    name = "Documents - Aperçu",
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=393dp,height=873dp"
)
@Composable
private fun DocumentScreenPreview() {
    TikeoTheme {
        DocumentScreen()
    }
}