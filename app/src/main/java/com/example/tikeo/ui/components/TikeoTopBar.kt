package com.example.tikeo.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.IconButton
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp

//menu du haut

@Composable
fun bottomTopBarTikeo(
    texte: String,
    nom: String,
    prenom: String,
    afficherRetour: Boolean = true,
    onBackClick: (() -> Unit)? = null,
    afficherNotification: Boolean = true,
    afficherProfil: Boolean = true
){
    val initiales = "${nom.firstOrNull() ?: ""}${prenom.firstOrNull() ?: ""}".uppercase()
    Row(
        modifier = Modifier.fillMaxWidth().height(80.dp).padding(10.dp,0.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
        ) {

            Row(horizontalArrangement = Arrangement.SpaceEvenly) {
                if (!afficherRetour)
                {
                   // onBackClik?. verifi si le gar est null  si c'est le cas alors invoke execute celui ci . sachant que invokeest une fonction qui ne fais rien rien ne dois se passe
                    IconButton(onClick = {onBackClick?.invoke()}) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Retour")
                    }
                    Text(
                        texte ,
                        style = MaterialTheme.typography.headlineLarge,
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                    )
                }
                else{
//
                Text(
                    texte ,
                    style = MaterialTheme.typography.headlineLarge,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                )

            }
            }
//        deuxieme row afin d'appliquer un alignement space around

        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
            ) {
            Icon(
                imageVector = Icons.Default.Notifications,
                contentDescription = "Notifications",
                modifier = Modifier.size(40.dp)
            )
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = initiales,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }

        }


    }
}