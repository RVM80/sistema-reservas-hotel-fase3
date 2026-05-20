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
fun EditReservationScreen(
    navController: NavController,
    id: String,
    habitacion: String,
    entrada: String,
    salida: String,
    huespedes: String
) {

    val viewModel = remember { ReservationViewModel() }

    var nuevaHabitacion by remember { mutableStateOf(habitacion) }
    var nuevaEntrada by remember { mutableStateOf(entrada) }
    var nuevaSalida by remember { mutableStateOf(salida) }
    var nuevosHuespedes by remember { mutableStateOf(huespedes) }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Editar reserva",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = nuevaHabitacion,
            onValueChange = { nuevaHabitacion = it },
            label = { Text("Habitación") },
            supportingText = {
                Text("Solo números")
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = nuevaEntrada,
            onValueChange = { nuevaEntrada = it },
            label = { Text("Fecha entrada") },
            supportingText = {
                Text("Formato: dd/MM/yy")
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = nuevaSalida,
            onValueChange = { nuevaSalida = it },
            label = { Text("Fecha salida") },
            supportingText = {
                Text("Formato: dd/MM/yy")
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = nuevosHuespedes,
            onValueChange = { nuevosHuespedes = it },
            label = { Text("Huéspedes") },
            supportingText = {
                Text("Debe ser mayor que 0")
            },
            modifier = Modifier.fillMaxWidth()
        )

        if (mensaje.isNotEmpty()) {

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                mensaje,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                if (
                    nuevaHabitacion.isBlank() ||
                    nuevaEntrada.isBlank() ||
                    nuevaSalida.isBlank() ||
                    nuevosHuespedes.isBlank()
                ) {
                    mensaje = "Debes completar todos los campos"
                    return@Button
                }

                if ((nuevosHuespedes.toIntOrNull() ?: 0) <= 0) {
                    mensaje = "El número de huéspedes debe ser mayor que 0"
                    return@Button
                }

                val formato =
                    SimpleDateFormat("dd/MM/yy", Locale.getDefault())

                formato.isLenient = false

                val fechaEntrada =
                    formato.parse(nuevaEntrada)

                val fechaSalida =
                    formato.parse(nuevaSalida)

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

                val reservaActualizada = Reserva(
                    id = id,
                    habitacion = nuevaHabitacion,
                    entrada = nuevaEntrada,
                    salida = nuevaSalida,
                    huespedes = nuevosHuespedes.toInt(),
                    usuario = usuario
                )

                viewModel.actualizarReserva(
                    reserva = reservaActualizada,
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
            Text("Guardar cambios")
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(
            onClick = {

                viewModel.eliminarReserva(
                    id = id,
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
            Text("Eliminar reserva")
        }

        Spacer(modifier = Modifier.height(8.dp))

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