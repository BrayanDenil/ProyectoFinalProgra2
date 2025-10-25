package com.example.sistemagestion.ui


import com.example.sistemagestion.adapter.CitaAdapter
import com.example.sistemagestion.adapter.ServicioAdapter
import com.example.sistemagestion.repository.AppRepository
import com.example.sistemagestion.adapter.FacturaAdapter
import com.example.sistemagestion.model.Cita
import com.example.sistemagestion.model.Factura
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.sistemagestion.databinding.ActivityClienteBinding
import com.example.sistemagestion.model.*
import java.text.SimpleDateFormat
import java.util.*

class ClienteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityClienteBinding
    private val viewModel by viewModels<LoginViewModel> { LoginViewModelFactory(AppRepository()) }

    private var serviciosList = listOf<Servicio>()
    private val citasList = mutableListOf<Cita>()
    private val facturasList = mutableListOf<Factura>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityClienteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvServicios.layoutManager = LinearLayoutManager(this)
        binding.rvCitas.layoutManager = LinearLayoutManager(this)
        binding.rvFacturas.layoutManager = LinearLayoutManager(this)

        viewModel.getServicios().observe(this) { servicios ->
            serviciosList = servicios
            binding.rvServicios.adapter = ServicioAdapter(servicios)
        }

        viewModel.getCitas().observe(this) {
            citasList.clear()
            citasList.addAll(it.filter { c -> c.clienteId==1 })
            binding.rvCitas.adapter = CitaAdapter(citasList)
        }

        viewModel.getFacturas().observe(this) {
            facturasList.clear()
            facturasList.addAll(it.filter { f -> f.clienteId==1 })
            binding.rvFacturas.adapter = FacturaAdapter(facturasList)
        }

        binding.btnCrearCita.setOnClickListener { mostrarDialogSeleccionServicio("Cita") }
        binding.btnCrearFactura.setOnClickListener { mostrarDialogSeleccionServicio("Factura") }
    }

    private fun mostrarDialogSeleccionServicio(tipo: String) {
        if(serviciosList.isEmpty()) return
        val nombres = serviciosList.map { it.nombre }.toTypedArray()
        var seleccionado: Servicio? = null

        AlertDialog.Builder(this)
            .setTitle("Seleccione un servicio")
            .setSingleChoiceItems(nombres, -1) { _, which -> seleccionado = serviciosList[which] }
            .setPositiveButton("Aceptar") { dialog,_ ->
                seleccionado?.let { s ->
                    val fecha = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
                    if(tipo=="Cita") {
                        val cita = Cita(0,1,s.id,fecha)
                        viewModel.crearCita(cita).observe(this) {
                            it?.let { c ->
                                citasList.add(c)
                                binding.rvCitas.adapter = CitaAdapter(citasList)
                                Toast.makeText(this,"Cita creada",Toast.LENGTH_SHORT).show()
                            }
                        }
                    } else {
                        val factura = Factura(0,1,s.precio,fecha)
                        viewModel.crearFactura(factura).observe(this) {
                            it?.let { f ->
                                facturasList.add(f)
                                binding.rvFacturas.adapter = FacturaAdapter(facturasList)
                                Toast.makeText(this,"Factura creada",Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }
                dialog.dismiss()
            }
            .setNegativeButton("Cancelar",null)
            .show()
    }
}