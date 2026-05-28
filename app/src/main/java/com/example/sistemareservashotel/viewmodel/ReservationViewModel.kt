package com.example.sistemareservashotel.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sistemareservashotel.data.model.Reserva
import com.example.sistemareservashotel.data.remote.RetrofitClient
import kotlinx.coroutines.launch

class ReservationViewModel : ViewModel() {

    // Conexión con la API REST creada en Spring Boot.
    // RetrofitClient apunta al backend local: http://10.0.2.2:8080/
    private val api = RetrofitClient.api

    // CREATE - Crear una nueva reserva en MariaDB mediante Spring Boot
    fun guardarReserva(
        reserva: Reserva,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                api.crearReserva(reserva)
                onSuccess()
            } catch (e: Exception) {
                onError(e.message ?: "Error al guardar la reserva en la API")
            }
        }
    }

    // READ - Obtener las reservas del usuario autenticado
    fun obtenerReservas(
        usuario: String,
        onSuccess: (List<Reserva>) -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                val reservas = api.obtenerReservasUsuario(usuario)
                onSuccess(reservas)
            } catch (e: Exception) {
                onError(e.message ?: "Error al cargar reservas desde la API")
            }
        }
    }

    // UPDATE - Actualizar una reserva existente usando su id
    fun actualizarReserva(
        reserva: Reserva,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                val id = reserva.id.toLongOrNull()

                if (id == null) {
                    onError("ID de reserva no válido")
                    return@launch
                }

                api.actualizarReserva(id, reserva)
                onSuccess()
            } catch (e: Exception) {
                onError(e.message ?: "Error al actualizar la reserva en la API")
            }
        }
    }

    // DELETE - Eliminar una reserva por su id
    fun eliminarReserva(
        id: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                val idLong = id.toLongOrNull()

                if (idLong == null) {
                    onError("ID de reserva no válido")
                    return@launch
                }

                api.eliminarReserva(idLong)
                onSuccess()
            } catch (e: Exception) {
                onError(e.message ?: "Error al eliminar la reserva en la API")
            }
        }
    }
}