package com.example.sistemagestion.repository

import com.example.sistemagestion.model.LoginRequest
import com.example.sistemagestion.model.LoginResponse
import com.example.sistemagestion.model.Servicio
import com.example.sistemagestion.model.Cita
import com.example.sistemagestion.model.Factura
import com.example.sistemagestion.network.RetrofitClient
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import androidx.lifecycle.liveData
import kotlinx.coroutines.Dispatchers

class AppRepository {

    fun login(request: LoginRequest): LiveData<LoginResponse> = liveData(Dispatchers.IO) {
        val response = when {
            request.correo == "Brayanadmin@gmail.com" && request.contraseña == "1234" ->
                LoginResponse(true, "admin", "Login OK")
            request.correo == "Denilsoncliente@gmail.com" && request.contraseña == "1234" ->
                LoginResponse(true, "cliente", "Login OK")
            else ->
                LoginResponse(false, "", "Usuario o contraseña incorrectos")
        }
        emit(response)


    }
    fun getServicios(): LiveData<List<Servicio>> {
        val liveData = MutableLiveData<List<Servicio>>()
        RetrofitClient.apiService.getServicios().enqueue(object: Callback<List<Servicio>> {
            override fun onResponse(call: Call<List<Servicio>>, response: Response<List<Servicio>>) {
                liveData.postValue(response.body() ?: emptyList())
            }
            override fun onFailure(call: Call<List<Servicio>>, t: Throwable) {
                liveData.postValue(emptyList())
            }
        })
        return liveData
    }

    fun getCitas(): LiveData<List<Cita>> {
        val liveData = MutableLiveData<List<Cita>>()
        RetrofitClient.apiService.getCitas().enqueue(object: Callback<List<Cita>> {
            override fun onResponse(call: Call<List<Cita>>, response: Response<List<Cita>>) {
                liveData.postValue(response.body() ?: emptyList())
            }
            override fun onFailure(call: Call<List<Cita>>, t: Throwable) {
                liveData.postValue(emptyList())
            }
        })
        return liveData
    }

    fun getFacturas(): LiveData<List<Factura>> {
        val liveData = MutableLiveData<List<Factura>>()
        RetrofitClient.apiService.getFacturas().enqueue(object: Callback<List<Factura>> {
            override fun onResponse(call: Call<List<Factura>>, response: Response<List<Factura>>) {
                liveData.postValue(response.body() ?: emptyList())
            }
            override fun onFailure(call: Call<List<Factura>>, t: Throwable) {
                liveData.postValue(emptyList())
            }
        })
        return liveData
    }

    fun crearCita(cita: Cita): LiveData<Cita?> {
        val liveData: MutableLiveData<Cita?> = MutableLiveData()
        RetrofitClient.apiService.crearCita(cita).enqueue(object: Callback<Cita> {
            override fun onResponse(call: Call<Cita>, response: Response<Cita>) {
                liveData.postValue(response.body())
            }
            override fun onFailure(call: Call<Cita>, t: Throwable) {
                liveData.postValue(null)
            }
        })
        return liveData
    }

    fun crearFactura(factura: Factura): LiveData<Factura?> {
        val liveData: MutableLiveData<Factura?> = MutableLiveData()
        RetrofitClient.apiService.crearFactura(factura).enqueue(object: Callback<Factura> {
            override fun onResponse(call: Call<Factura>, response: Response<Factura>) {
                liveData.postValue(response.body())
            }
            override fun onFailure(call: Call<Factura>, t: Throwable) {
                liveData.postValue(null)
            }
        })
        return liveData
    }
}