package com.example.sistemareservashotel.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.sistemareservashotel.ui.screens.CreateReservationScreen
import com.example.sistemareservashotel.ui.screens.DetailScreen
import com.example.sistemareservashotel.ui.screens.EditReservationScreen
import com.example.sistemareservashotel.ui.screens.HomeScreen
import com.example.sistemareservashotel.ui.screens.LoginScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(navController)
        }

        composable("home") {
            HomeScreen(navController)
        }

        composable("create") {
            CreateReservationScreen(navController)
        }


        composable(
            "detail/{id}/{habitacion}/{entrada}/{salida}/{huespedes}"
        ) { backStackEntry ->

            val id = backStackEntry.arguments?.getString("id") ?: ""
            val habitacion = backStackEntry.arguments?.getString("habitacion") ?: ""
            val entrada = backStackEntry.arguments?.getString("entrada") ?: ""
            val salida = backStackEntry.arguments?.getString("salida") ?: ""
            val huespedes = backStackEntry.arguments?.getString("huespedes") ?: ""

            DetailScreen(
                navController = navController,
                id = id,
                habitacion = habitacion,
                entrada = entrada,
                salida = salida,
                huespedes = huespedes
            )
        }

        composable(
            "edit/{id}/{habitacion}/{entrada}/{salida}/{huespedes}"
        ) { backStackEntry ->

            val id = backStackEntry.arguments?.getString("id") ?: ""
            val habitacion = backStackEntry.arguments?.getString("habitacion") ?: ""
            val entrada = backStackEntry.arguments?.getString("entrada") ?: ""
            val salida = backStackEntry.arguments?.getString("salida") ?: ""
            val huespedes = backStackEntry.arguments?.getString("huespedes") ?: ""

            EditReservationScreen(
                navController = navController,
                id = id,
                habitacion = habitacion,
                entrada = entrada,
                salida = salida,
                huespedes = huespedes
            )
        }
    }
}