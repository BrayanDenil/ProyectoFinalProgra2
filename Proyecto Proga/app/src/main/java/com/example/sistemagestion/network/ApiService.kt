package com.example.sistemagestion.network

import com.example.sistemagestion.model.LoginRequest
import com.example.sistemagestion.model.LoginResponse
import com.example.sistemagestion.model.Servicio
import com.example.sistemagestion.model.Cita
import com.example.sistemagestion.model.Factura
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @POST("login")
    fun login(@Body request: LoginRequest): Call<LoginResponse>

    @GET("servicios")
    fun getServicios(): Call<List<Servicio>>

    @GET("citas")
    fun getCitas(): Call<List<Cita>>

    @POST("citas")
    fun crearCita(@Body cita: Cita): Call<Cita>

    @GET("facturas")
    fun getFacturas(): Call<List<Factura>>

    @POST("facturas")
    fun crearFactura(@Body factura: Factura): Call<Factura>
}