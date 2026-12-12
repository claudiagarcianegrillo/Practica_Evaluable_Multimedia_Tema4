package com.example.practicaevaluablemultimedia.Principal.Datos

import com.example.practicaevaluablemultimedia.Principal.Modelo.Maquillaje
import com.example.practicaevaluablemultimedia.R

/* Repositorio en memoria: al ser un object solo existe una instancia
   y los fragmentos trabajan con los mismos datos */
object RepositorioMaquillaje {

    private val fotoPorDefecto = R.drawable.foto_defecto

    private val tipos = listOf("Labios", "Ojos", "Rostro", "Uñas", "Cejas", "Pestañas")

    private val maquillajes = mutableListOf(
        Maquillaje("Labial rojo mate", "Labios", R.drawable.labial_rojo),
        Maquillaje("Gloss brillante", "Labios", R.drawable.gloss),
        Maquillaje("Perfilador de labios", "Labios", R.drawable.perfilador_labios),
        Maquillaje("Paleta de sombras", "Ojos", R.drawable.paleta_sombras),
        Maquillaje("Colorete rosa", "Rostro", R.drawable.colorete),
        Maquillaje("Iluminador", "Rostro", R.drawable.iluminador),
        Maquillaje("Corrector de ojeras", "Rostro", R.drawable.corrector)
    )

    fun obtenerTipos(): List<String> = tipos

    fun obtenerTodos(): MutableList<Maquillaje> = maquillajes

    fun obtener(posicion: Int): Maquillaje = maquillajes[posicion]

    fun agregar(nombre: String, tipo: String) {
        maquillajes.add(Maquillaje(nombre, tipo, fotoPorDefecto))
    }

    fun editar(posicion: Int, nombre: String, tipo: String) {
        maquillajes[posicion].nombre = nombre
        maquillajes[posicion].tipo = tipo
    }

    fun eliminar(posicion: Int) {
        maquillajes.removeAt(posicion)
    }
}