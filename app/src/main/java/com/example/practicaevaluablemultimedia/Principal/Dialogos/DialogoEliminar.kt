package com.example.practicaevaluablemultimedia.Principal.Dialogos

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment
import com.example.practicaevaluablemultimedia.R

class DialogoEliminar : DialogFragment() {

    var alConfirmar: (() -> Unit)? = null

    companion object {
        fun nuevo(nombre: String): DialogoEliminar {
            return DialogoEliminar().apply {
                arguments = Bundle().apply {
                    putString("nombre", nombre)
                }
            }
        }
    }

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