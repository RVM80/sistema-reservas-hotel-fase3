package com.example.sistemareservashotel.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.sistemareservashotel.viewmodel.AuthViewModel

@Composable
fun LoginScreen(navController: NavController) {

    val authViewModel = remember { AuthViewModel() }

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }
    var cargando by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Sistema Reservas Hotel",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Usuario o email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        if (mensaje.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = mensaje,
                color = if (mensaje.contains("correctamente")) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.error
                }
            )
        }

        if (cargando) {
            Spacer(modifier = Modifier.height(16.dp))
            CircularProgressIndicator()
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {

                if (email.isBlank() || password.isBlank()) {
                    mensaje = "Debes completar email y contraseña"
                    return@Button
                }

                if (password.length < 6) {
                    mensaje = "La contraseña debe tener al menos 6 caracteres"
                    return@Button
                }

                cargando = true

                authViewModel.login(
                    email = email,
                    password = password,
                    onSuccess = {
                        cargando = false
                        navController.navigate("home")
                    },
                    onError = {
                        cargando = false
                        mensaje = it
                    }
                )
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !cargando
        ) {
            Text("Iniciar sesión")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = {

                if (email.isBlank() || password.isBlank()) {
                    mensaje = "Debes completar email y contraseña"
                    return@OutlinedButton
                }

                if (password.length < 6) {
                    mensaje = "La contraseña debe tener al menos 6 caracteres"
                    return@OutlinedButton
                }

                cargando = true

                authViewModel.register(
                    email = email,
                    password = password,
                    onSuccess = {
                        cargando = false
                        mensaje = "Usuario registrado correctamente"
                    },
                    onError = {
                        cargando = false
                        mensaje = it
                    }
                )
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !cargando
        ) {
            Text("Registrarse")
        }
    }
}