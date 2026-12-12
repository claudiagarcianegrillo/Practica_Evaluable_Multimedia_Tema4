package com.example.practicaevaluablemultimedia.Principal.Adaptadores

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.practicaevaluablemultimedia.Principal.Modelo.Maquillaje
import com.example.practicaevaluablemultimedia.databinding.ItemMaquillajeBinding
class AdaptadorMaquillaje(
    private val lista: MutableList<Maquillaje>,
    private val alEditar: (Int) -> Unit,
    private val alEliminar: (Int) -> Unit
) : RecyclerView.Adapter<AdaptadorMaquillaje.MaquillajeViewHolder>() {

    class MaquillajeViewHolder(val binding: ItemMaquillajeBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MaquillajeViewHolder {
        val binding = ItemMaquillajeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MaquillajeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MaquillajeViewHolder, position: Int) {
        val maquillaje = lista[position]

        holder.binding.imgMaquillaje.setImageResource(maquillaje.foto)
        holder.binding.textoNombre.text = maquillaje.nombre
        holder.binding.textoTipoMaquillaje.text = maquillaje.tipo

        holder.binding.btnEditar.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) alEditar(pos)
        }

        holder.binding.btnEliminar.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) alEliminar(pos)
        }
    }

    override fun getItemCount(): Int = lista.size
}