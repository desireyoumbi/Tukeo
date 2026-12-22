package com.example.tikeo.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.DocumentScanner
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SettingsAccessibility
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.runtime.getValue

@Composable
fun bottomBarNav(navController: NavHostController){
//    aviser au avigateur que est la page actuellement ouverte
    val navBackStackEntry by navController.currentBackStackEntryAsState()

    val currentRoute = navBackStackEntry?.destination?.route

//    navigation
    NavigationBar {

        NavigationBarItem(
            selected = currentRoute == "accueil",
            onClick = {
                navController.navigate("accueil")
            },
            icon = {
                Icon(Icons.Default.Home, contentDescription = "Accueil")
            },
            label = {
                Text("Accueil")
            }
        )

        NavigationBarItem(
            selected = currentRoute == "evenements",
            onClick = {
                navController.navigate("evenements")
            },
            icon = {
                Icon(Icons.Default.Event, contentDescription = "Événements")
            },
            label = {
                Text("Événements")
            }
        )

        NavigationBarItem(
            selected = currentRoute == "historique",
            onClick = {
                navController.navigate("historique")
            },
            icon = {
                Icon(Icons.Default.History, contentDescription = "Historique")
            },
            label = {
                Text("Historique")
            }
        )

        NavigationBarItem(
            selected = currentRoute == "profil",
            onClick = {
                navController.navigate("profil")
            },
            icon = {
                Icon(Icons.Default.Person, contentDescription = "Profil")
            },
            label = {
                Text("Profil")
            }
        )

        NavigationBarItem(
            selected = currentRoute == "document",
            onClick = {
                navController.navigate("document")
            },
            icon = {
                Icon(Icons.Default.Description, contentDescription = "Document")
            },
            label = {
                Text("Document")
            }
        )
    }
}




