package com.example.sistemagestion.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.sistemagestion.databinding.ItemServicioBinding
import com.example.sistemagestion.model.Servicio

class ServicioAdapter(private val servicios: List<Servicio>) :
    RecyclerView.Adapter<ServicioAdapter.ServicioViewHolder>() {

    inner class ServicioViewHolder(val binding: ItemServicioBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ServicioViewHolder {
        val binding = ItemServicioBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ServicioViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ServicioViewHolder, position: Int) {
        val servicio = servicios[position]
        holder.binding.tvNombre.text = servicio.nombre
        holder.binding.tvPrecio.text = "$${servicio.precio}"
    }

    override fun getItemCount(): Int = servicios.size
}