package com.example.sistemagestion.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.sistemagestion.databinding.ItemFacturaBinding
import com.example.sistemagestion.model.Factura

class FacturaAdapter(private val facturas: List<Factura>) :
    RecyclerView.Adapter<FacturaAdapter.FacturaViewHolder>() {

    inner class FacturaViewHolder(val binding: ItemFacturaBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FacturaViewHolder {
        val binding = ItemFacturaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FacturaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FacturaViewHolder, position: Int) {
        val factura = facturas[position]
        holder.binding.tvTotal.text = "Total: QQ{factura.total}"
        holder.binding.tvFecha.text = "Fecha: Q{factura.fecha}"
    }

    override fun getItemCount(): Int = facturas.size
}