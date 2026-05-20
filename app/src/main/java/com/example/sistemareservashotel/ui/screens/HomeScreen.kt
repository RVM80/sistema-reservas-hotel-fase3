package com.example.sistemareservashotel.ui.screens

import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.sistemareservashotel.data.model.Reserva
import com.example.sistemareservashotel.viewmodel.ReservationViewModel
import com.google.firebase.auth.FirebaseAuth

@Composable
fun HomeScreen(navController: NavController) {

    val viewModel = remember { ReservationViewModel() }


    val usuario = FirebaseAuth.getInstance().currentUser?.email ?: ""

    var reservas by remember { mutableStateOf<List<Reserva>>(emptyList()) }
    var mensaje by remember { mutableStateOf("Cargando reservas...") }

    LaunchedEffect(Unit) {



        viewModel.obtenerReservas(
            usuario = usuario,
            onSuccess = {
                reservas = it
                mensaje = if (it.isEmpty()) "No tienes reservas" else ""
            },
            onError = {
                mensaje = it
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        Text(
            text = "Mis reservas",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (mensaje.isNotEmpty()) {
            Text(text = mensaje)
            Spacer(modifier = Modifier.height(8.dp))
        }

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {

            items(reservas) { reserva ->

                Card(
                    onClick = {

                        val id = Uri.encode(reserva.id)
                        val habitacion = Uri.encode(reserva.habitacion)
                        val entrada = Uri.encode(reserva.entrada)
                        val salida = Uri.encode(reserva.salida)
                        val huespedes = Uri.encode(reserva.huespedes.toString())

                        navController.navigate(
                            "detail/$id/$habitacion/$entrada/$salida/$huespedes"
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text("Habitación ${reserva.habitacion}")
                        Text("Entrada: ${reserva.entrada}")
                        Text("Salida: ${reserva.salida}")
                        Text("Huéspedes: ${reserva.huespedes}")
                    }
                }
            }
        }

        Button(
            onClick = {
                navController.navigate("create")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Nueva reserva")
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(
            onClick = {

                FirebaseAuth.getInstance().signOut()

                navController.navigate("login") {
                    popUpTo("home") {
                        inclusive = true
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Cerrar sesión")
        }
    }
}