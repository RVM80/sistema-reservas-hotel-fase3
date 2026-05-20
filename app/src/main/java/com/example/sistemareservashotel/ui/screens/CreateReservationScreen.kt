package com.example.sistemareservashotel.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.sistemareservashotel.data.model.Reserva
import com.example.sistemareservashotel.viewmodel.ReservationViewModel
import com.google.firebase.auth.FirebaseAuth
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@Composable
fun CreateReservationScreen(navController: NavController) {

    val viewModel = remember { ReservationViewModel() }

    var habitacion by remember { mutableStateOf("") }
    var entrada by remember { mutableStateOf("") }
    var salida by remember { mutableStateOf("") }
    var huespedes by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            "Nueva reserva",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = habitacion,
            onValueChange = { habitacion = it },
            label = { Text("Número habitación") },
            supportingText = {
                Text("Solo números")
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = entrada,
            onValueChange = { entrada = it },
            label = { Text("Fecha entrada") },
            supportingText = {
                Text("Formato: dd/MM/yy")
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = salida,
            onValueChange = { salida = it },
            label = { Text("Fecha salida") },
            supportingText = {
                Text("Formato: dd/MM/yy")
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = huespedes,
            onValueChange = { huespedes = it },
            label = { Text("Huéspedes") },
            supportingText = {
                Text("Debe ser mayor que 0")
            },
            modifier = Modifier.fillMaxWidth()
        )

        if (mensaje.isNotEmpty()) {

            Spacer(Modifier.height(8.dp))

            Text(
                mensaje,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {

                if (
                    habitacion.isBlank() ||
                    entrada.isBlank() ||
                    salida.isBlank() ||
                    huespedes.isBlank()
                ) {
                    mensaje = "Debes completar todos los campos"
                    return@Button
                }

                if ((huespedes.toIntOrNull() ?: 0) <= 0) {
                    mensaje = "El número de huéspedes debe ser mayor que 0"
                    return@Button
                }

                val formato =
                    SimpleDateFormat("dd/MM/yy", Locale.getDefault())

                formato.isLenient = false

                val fechaEntrada =
                    formato.parse(entrada)

                val fechaSalida =
                    formato.parse(salida)

                if (fechaEntrada == null || fechaSalida == null) {
                    mensaje = "Formato de fecha incorrecto"
                    return@Button
                }

                val hoy = Date()

                if (fechaEntrada.before(hoy)) {
                    mensaje = "La fecha de entrada no puede ser anterior a hoy"
                    return@Button
                }

                if (fechaSalida.before(fechaEntrada)) {
                    mensaje =
                        "La fecha de salida no puede ser anterior a la entrada"
                    return@Button
                }

                val usuario =
                    FirebaseAuth.getInstance().currentUser?.email ?: ""

                val reserva = Reserva(
                    habitacion = habitacion,
                    entrada = entrada,
                    salida = salida,
                    huespedes = huespedes.toInt(),
                    usuario = usuario
                )

                viewModel.guardarReserva(
                    reserva = reserva,
                    onSuccess = {
                        navController.navigate("home")
                    },
                    onError = {
                        mensaje = it
                    }
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar reserva")
        }

        Spacer(Modifier.height(8.dp))

        OutlinedButton(
            onClick = {
                navController.navigate("home")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cancelar")
        }
    }
}