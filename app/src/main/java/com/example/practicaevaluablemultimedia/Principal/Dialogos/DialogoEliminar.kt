package com.example.practicaevaluablemultimedia.Principal.Dialogos

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment
import com.example.practicaevaluablemultimedia.R

//Dialogo de confirmación para eliminar un elemento, en este caso, un producto de maquillaje
class DialogoEliminar : DialogFragment() {

    //Listener que se ejecuta cuando el usuario confirma la
    //opción de borrado para saber que hacer si se confirma este
    var alConfirmar: (() -> Unit)? = null

    companion object {
        //Crea una nueva instancia del diálogo recibiendo el nombre del elemento a eliminar
        fun nuevo(nombre: String): DialogoEliminar {
            return DialogoEliminar().apply {
                arguments = Bundle().apply {
                    putString("nombre", nombre)
                }
            }
        }
    }

    //Construye el AlertDialog de confirmación con los datos recibidos en arguments
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val nombre = arguments?.getString("nombre").orEmpty()

        return AlertDialog.Builder(requireContext())
            .setTitle(R.string.titulo_dialogo_eliminar)
            .setMessage(getString(R.string.mensaje_eliminar, nombre))
            .setPositiveButton(R.string.eliminar) { _, _ -> alConfirmar?.invoke() }
            .setNegativeButton(R.string.cancelar, null)
            .create()
    }
}