package com.example.sistemagestion.model


class Cliente(
    idUsuario: Long?,
    nombre: String,
    correo: String,
    contraseña: String,
    var dpi: String,
    var telefono: String,
    var direccion: String
)   : Usuario(idUsuario, nombre, correo, contraseña)
