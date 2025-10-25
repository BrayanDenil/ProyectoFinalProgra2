package com.example.sistemagestion.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.sistemagestion.databinding.ItemCitaBinding
import com.example.sistemagestion.model.Cita

class CitaAdapter(private val citas: List<Cita>) :
    RecyclerView.Adapter<CitaAdapter.CitaViewHolder>() {

    inner class CitaViewHolder(val binding: ItemCitaBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CitaViewHolder {
        val binding = ItemCitaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CitaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CitaViewHolder, position: Int) {
        val cita = citas[position]
        holder.binding.tvServicio.text = "Servicio ID: ${cita.servicioId}"
        holder.binding.tvFecha.text = "Fecha: ${cita.fecha}"
    }

    override fun getItemCount(): Int = citas.size
}