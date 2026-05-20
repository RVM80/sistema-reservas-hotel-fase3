package com.example.sistemareservashotel.ui.screens

import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun DetailScreen(
    navController: NavController,
    id: String,
    habitacion: String,
    entrada: String,
    salida: String,
    huespedes: String
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Detalle de reserva",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text("Habitación: $habitacion")
                Text("Entrada: $entrada")
                Text("Salida: $salida")
                Text("Huéspedes: $huespedes")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {

                val idEncode = Uri.encode(id)
                val habitacionEncode = Uri.encode(habitacion)
                val entradaEncode = Uri.encode(entrada)
                val salidaEncode = Uri.encode(salida)
                val huespedesEncode = Uri.encode(huespedes)

                navController.navigate(
                    "edit/$idEncode/$habitacionEncode/$entradaEncode/$salidaEncode/$huespedesEncode"
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Editar reserva")
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(
            onClick = {
                navController.navigate("home")
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Volver")
        }
    }
}