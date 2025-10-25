package com.example.sistemagestion.ui

import com.example.sistemagestion.adapter.CitaAdapter
import com.example.sistemagestion.repository.AppRepository
import com.example.sistemagestion.adapter.FacturaAdapter
import com.example.sistemagestion.model.Cita
import com.example.sistemagestion.model.Factura
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.sistemagestion.databinding.ActivityAdminBinding

class AdminActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminBinding
    private val viewModel by viewModels<LoginViewModel> { LoginViewModelFactory(AppRepository()) }

    private val citasList = mutableListOf<Cita>()
    private val facturasList = mutableListOf<Factura>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvCitasAdmin.layoutManager = LinearLayoutManager(this)
        binding.rvFacturasAdmin.layoutManager = LinearLayoutManager(this)

        viewModel.getCitas().observe(this) {
            citasList.clear()
            citasList.addAll(it)
            binding.rvCitasAdmin.adapter = CitaAdapter(citasList)
        }

        viewModel.getFacturas().observe(this) {
            facturasList.clear()
            facturasList.addAll(it)
            binding.rvFacturasAdmin.adapter = FacturaAdapter(facturasList)
        }
    }
}