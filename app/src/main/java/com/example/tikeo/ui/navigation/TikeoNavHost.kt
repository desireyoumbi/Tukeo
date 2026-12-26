package com.example.tikeo.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tikeo.ui.screens.admin.management.NouvelleSessionPage
/*import com.example.tikeo.ui.screens.welcome.WelcomeScreen
import com.example.tikeo.ui.screens.auth.LoginScreen
import com.example.tikeo.ui.screens.auth.RegisterScreen*/


@Composable
fun TikeoNavHost() {

    val navController = rememberNavController()
//declarer les destinations de navigation
    NavHost(
        navController = navController,
        startDestination = "NouvelleSessionPage" //remettre welcome
    ){/*
        composable("welcome") {
            WelcomeScreen(
                onLoginClick = {
                    navController.navigate("login")
                },
                onRegisterClick = {
                    navController.navigate("register")
                }
            )
        }

        composable("login") {
            LoginScreen(
                onRegisterClick = {
                    navController.navigate("register")
                },
                onWelcomeClick = {
                    navController.navigate("welcome")
                }
            )
        }

        composable("register") {
            RegisterScreen(
                onLoginClick = {
                    navController.navigate("login")
                },
                onWelcomeClick = {
                    navController.navigate("welcome")
                }
            )
        }*/
        composable("NouvelleSessionPage") {
            NouvelleSessionPage(navController)
        }
    }

}


