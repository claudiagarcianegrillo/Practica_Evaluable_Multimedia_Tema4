package com.example.practicaevaluablemultimedia.Principal.Datos

import com.example.practicaevaluablemultimedia.Principal.Modelo.Maquillaje
import com.example.practicaevaluablemultimedia.R

/* Repositorio en memoria implementado como singleton (object) para
* compartir el mismo catálogo de categorias y productos entre los 2 fragmentos
* diferentes */
object RepositorioMaquillaje {

    //Foto que se asigna por defecto al crear nuevos productos
    private val fotoPorDefecto = R.drawable.foto_defecto

    //Categorias disponibles de maquillaje
    private val tipos = listOf("Labios", "Ojos", "Rostro", "Uñas", "Cejas", "Pestañas")

    //Coleccion mutable de productos de maquillaje en memoria
    private val maquillajes = mutableListOf(
        Maquillaje("Labial rojo mate", "Labios", R.drawable.labial_rojo),
        Maquillaje("Gloss brillante", "Labios", R.drawable.gloss),
        Maquillaje("Perfilador de labios", "Labios", R.drawable.perfilador_labios),
        Maquillaje("Paleta de sombras", "Ojos", R.drawable.paleta_sombras),
        Maquillaje("Colorete rosa", "Rostro", R.drawable.colorete),
        Maquillaje("Iluminador", "Rostro", R.drawable.iluminador),
        Maquillaje("Corrector de ojeras", "Rostro", R.drawable.corrector)
    )

    //Devuelve la lista de categorías disponibles
    fun obtenerTipos(): List<String> = tipos

    //Devuelve la lista mutable completa de maquillajes
    fun obtenerTodos(): MutableList<Maquillaje> = maquillajes

    //Devuelve el maquillaje situado en la posición indicada
    fun obtener(posicion: Int): Maquillaje = maquillajes[posicion]

    //Añade un nuevo maquillaje con la imagen por defecto
    fun agregar(nombre: String, tipo: String) {
        maquillajes.add(Maquillaje(nombre, tipo, fotoPorDefecto))
    }

    //Actualiza el nombre y el tipo del maquillaje en la posición indicada
    fun editar(posicion: Int, nombre: String, tipo: String) {
        maquillajes[posicion].nombre = nombre
        maquillajes[posicion].tipo = tipo
    }

    //Elimina el maquillaje situado en la posición indicada
    fun eliminar(posicion: Int) {
        maquillajes.removeAt(posicion)
    }
}