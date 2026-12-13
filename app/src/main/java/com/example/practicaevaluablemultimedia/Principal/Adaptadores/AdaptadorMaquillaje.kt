package com.example.practicaevaluablemultimedia.Principal.Adaptadores

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.practicaevaluablemultimedia.Principal.Modelo.Maquillaje
import com.example.practicaevaluablemultimedia.databinding.ItemMaquillajeBinding

/*Este es el adapter para el fragmento vertical
* Lo que gace es avisar al fragmento mediante los 2 listeners y el fragmento ya decide que hacer
* Se le pasan 3 parametros:
* - la lista con los maquillajes que se van a mostrar
* - alEditar que es la funcion que se ejecuta al pulsar el icono del lapiz
* - alEliminar que es la funcion que se ejecuta al pulsar el icono de la papelera*/
class AdaptadorMaquillaje(
    private val lista: MutableList<Maquillaje>,
    private val alEditar: (Int) -> Unit,
    private val alEliminar: (Int) -> Unit
) : RecyclerView.Adapter<AdaptadorMaquillaje.MaquillajeViewHolder>() {

    /*Almacena las vistas de cada tarjeta o fila de maquillaje mediante ViewBinding*/
    class MaquillajeViewHolder(val binding: ItemMaquillajeBinding) :
        RecyclerView.ViewHolder(binding.root)

    //Infla el diseño de cada elemento de maquillaje y crea su ViewHolder
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MaquillajeViewHolder {
        val binding = ItemMaquillajeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MaquillajeViewHolder(binding)
    }

    /*Vinculamos los datos del maquillaje en position con las vistas y
    listeners de la fila*/
    override fun onBindViewHolder(holder: MaquillajeViewHolder, position: Int) {
        val maquillaje = lista[position]

        //Pintamos la imagen, el nombre y el tipo de producto
        holder.binding.imgMaquillaje.setImageResource(maquillaje.foto)
        holder.binding.textoNombre.text = maquillaje.nombre
        holder.binding.textoTipoMaquillaje.text = maquillaje.tipo

        //Notificamos la posición actual al fragmento/activity para editar el elemento
        holder.binding.btnEditar.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) alEditar(pos)
        }

        //Notificamos la posición actual al fragmento/activity para eliminar el elemento
        holder.binding.btnEliminar.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) alEliminar(pos)
        }
    }

    //Esto es el numero de elementos que tiene que dibujar el RecyclerView
    override fun getItemCount(): Int = lista.size
}