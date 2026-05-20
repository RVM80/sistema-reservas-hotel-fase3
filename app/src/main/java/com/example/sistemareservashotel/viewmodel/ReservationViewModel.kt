package com.example.sistemareservashotel.viewmodel

import androidx.lifecycle.ViewModel
import com.example.sistemareservashotel.data.model.Reserva
import com.google.firebase.firestore.FirebaseFirestore

class ReservationViewModel : ViewModel() {

    private val db = FirebaseFirestore.getInstance()

    fun guardarReserva(
        reserva: Reserva,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        db.collection("reservas")
            .add(reserva)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onError(it.message ?: "Error al guardar") }
    }

    fun obtenerReservas(
        usuario: String,
        onSuccess: (List<Reserva>) -> Unit,
        onError: (String) -> Unit
    ) {
        db.collection("reservas")
            .whereEqualTo("usuario", usuario)
            .get()
            .addOnSuccessListener { resultado ->

                val reservas = resultado.documents.mapNotNull { documento ->
                    documento.toObject(Reserva::class.java)?.copy(
                        id = documento.id
                    )
                }

                onSuccess(reservas)
            }
            .addOnFailureListener {
                onError(it.message ?: "Error al cargar reservas")
            }
    }

    fun actualizarReserva(
        reserva: Reserva,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        db.collection("reservas")
            .document(reserva.id)
            .set(reserva)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onError(it.message ?: "Error al actualizar") }
    }

    fun eliminarReserva(
        id: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        db.collection("reservas")
            .document(id)
            .delete()
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onError(it.message ?: "Error al eliminar") }
    }
}