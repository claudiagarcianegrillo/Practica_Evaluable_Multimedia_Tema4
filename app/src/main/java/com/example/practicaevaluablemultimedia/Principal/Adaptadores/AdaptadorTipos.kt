package com.example.practicaevaluablemultimedia.Principal.Adaptadores

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.practicaevaluablemultimedia.databinding.ItemTipoBinding

class AdaptadorTipos(
    private val lista: List<String>
) : RecyclerView.Adapter<AdaptadorTipos.TipoViewHolder>() {

    class TipoViewHolder(val binding: ItemTipoBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipoViewHolder {
        val binding = ItemTipoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TipoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TipoViewHolder, position: Int) {
        holder.binding.textoTipo.text = lista[position]
    }

    override fun getItemCount(): Int = lista.size
}