package com.example.sistemagestion.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.sistemagestion.model.Cita
import com.example.sistemagestion.model.Factura
import com.example.sistemagestion.model.LoginRequest
import com.example.sistemagestion.model.LoginResponse
import com.example.sistemagestion.repository.AppRepository

class LoginViewModel(private val repository: AppRepository) : ViewModel() {

    fun login(correo: String, contraseña: String): LiveData<LoginResponse> {
        val request = LoginRequest(correo, contraseña)
        return repository.login(request)  // Ya devuelve LiveData directamente
    }

    fun getServicios() = repository.getServicios()
    fun getCitas() = repository.getCitas()
    fun getFacturas() = repository.getFacturas()
    fun crearCita(cita: Cita) = repository.crearCita(cita)
    fun crearFactura(factura: Factura) = repository.crearFactura(factura)
}
