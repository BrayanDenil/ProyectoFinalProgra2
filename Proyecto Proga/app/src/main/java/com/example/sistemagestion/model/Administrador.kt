package com.example.sistemagestion.model

class Administrador(
    idUsuario: Long?,
    nombre: String,
    correo: String,
    contraseña: String
) : Usuario(idUsuario, nombre, correo, contraseña)