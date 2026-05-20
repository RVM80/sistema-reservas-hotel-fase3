package com.example.sistemareservashotel.data.model

data class Reserva(
    val id: String = "",
    val habitacion: String = "",
    val entrada: String = "",
    val salida: String = "",
    val huespedes: Int = 0,
    val usuario: String = ""
)