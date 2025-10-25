package com.example.sistemagestion.model

data class Cita(
    val id: Int,
    val clienteId: Int,
    val servicioId: Int,
    val fecha: String
)