package com.example.tikeo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.tikeo.ui.theme.TikeoTheme

//test
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import android.util.Log
import androidx.navigation.compose.rememberNavController
import com.example.tikeo.data.SupabaseManager
import com.example.tikeo.ui.components.bottomBarNav
import com.example.tikeo.ui.components.bottomTopBarTikeo
import io.github.jan.supabase.auth.auth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        lifecycleScope.launch {
            try {
                SupabaseManager.client.auth.retrieveUserForCurrentSession()
                Log.d("TIKEO", "Connexion Supabase réussie")
            } catch (e: Exception) {
                Log.e("TIKEO", "Erreur Supabase : ${e.message}")
            }
        }
        setContent {
            TikeoTheme {
                TikeoApp()
                }
            }
        }
    }


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true,backgroundColor = 0xFFFFFFFF)
@Composable
fun bottomTopBarTikeoPreview() {
    TikeoTheme {
        bottomTopBarTikeo(
            texte = "Evenement",
            nom = "youmbi",
            prenom = "desire",
            afficherRetour = true,
            onBackClick = {}
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
fun bottomBarNavTikeoPreview() {
    TikeoTheme {
        val navController = rememberNavController()

        bottomBarNav(
            navController = navController
        )
    }
}