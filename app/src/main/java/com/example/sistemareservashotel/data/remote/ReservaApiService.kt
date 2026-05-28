package com.example.sistemareservashotel.data.remote

import com.example.sistemareservashotel.data.model.Reserva
import retrofit2.http.*

interface ReservaApiService {

    @GET("api/reservas")
    suspend fun obtenerReservas(): List<Reserva>

    @GET("api/reservas/usuario")
    suspend fun obtenerReservasUsuario(
        @Query("email") email: String
    ): List<Reserva>

    @POST("api/reservas")
    suspend fun crearReserva(
        @Body reserva: Reserva
    ): Reserva

    @PUT("api/reservas/{id}")
    suspend fun actualizarReserva(
        @Path("id") id: Long,
        @Body reserva: Reserva
    ): Reserva

    @DELETE("api/reservas/{id}")
    suspend fun eliminarReserva(
        @Path("id") id: Long
    )
}