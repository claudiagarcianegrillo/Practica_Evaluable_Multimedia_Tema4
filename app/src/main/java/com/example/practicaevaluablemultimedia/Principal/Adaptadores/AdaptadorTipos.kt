package com.example.practicaevaluablemultimedia.Principal.Adaptadores

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.practicaevaluablemultimedia.databinding.ItemTipoBinding

/*Adaptador de RecyclerView encargado de mostrar la lista de categorías
o tipos de maquillaje*/
class AdaptadorTipos(
    private val lista: List<String>
) : RecyclerView.Adapter<AdaptadorTipos.TipoViewHolder>() {

    //Almacenamos las vistas de cada elemento mediante ViewBinding
    class TipoViewHolder(val binding: ItemTipoBinding) : RecyclerView.ViewHolder(binding.root)

    //Inflamos el diseño de cada fila de tipo y crea su ViewHolder
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipoViewHolder {
        val binding = ItemTipoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TipoViewHolder(binding)
    }

    //Asignamos el nombre de la categoría correspondiente a la posición indicada
    override fun onBindViewHolder(holder: TipoViewHolder, position: Int) {
        holder.binding.textoTipo.text = lista[position]
    }

    //Devolvemos el número total de categorías en la lista
    override fun getItemCount(): Int = lista.size
}