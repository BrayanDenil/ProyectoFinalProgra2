package com.example.sistemagestion.model


data class Factura(
    val id: Int,
    val clienteId: Int,
    val total: Double,
    val fecha: String
)