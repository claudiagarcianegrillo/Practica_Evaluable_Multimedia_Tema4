package com.example.practicaevaluablemultimedia.Principal.Dialogos

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import com.example.practicaevaluablemultimedia.Principal.Datos.RepositorioMaquillaje
import com.example.practicaevaluablemultimedia.R
import com.example.practicaevaluablemultimedia.databinding.DialogMaquillajeBinding

//DialogFragment reutilizado para añadir y editar un producto
//sSi le pasamos nombre y tipo editará, si están vacios añadirá
class DialogoMaquillaje : DialogFragment() {
    private var _binding: DialogMaquillajeBinding? = null
    private val binding get() = _binding!!

    //Callback invocado con (nombre, tipo) al validar y guardar el formulario
    var alGuardar: ((String, String) -> Unit)? = null

    /*Creamos una instancia del diálogo. Si el nombre no es nulo, precarga los datos
    *para editar un producto existente; en caso contrario, actúa como añadir.*/
    companion object {
        fun nuevo(nombre: String?, tipo: String?): DialogoMaquillaje {
            return DialogoMaquillaje().apply {
                arguments = Bundle().apply {
                    putString("nombre", nombre)
                    putString("tipo", tipo)
                }
            }
        }
    }

    //Inflamos el layout del diálogo, configuramos el spinner de tipos y precargamos datos si es edición
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        _binding = DialogMaquillajeBinding.inflate(layoutInflater)

        //Carga las categorías disponibles desde el repositorio y las asigna al Spinner
        val tipos = RepositorioMaquillaje.obtenerTipos()
        val adaptadorTipos = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            tipos
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        binding.spinnerTipo.adapter = adaptadorTipos

        val nombre = arguments?.getString("nombre")
        val tipo = arguments?.getString("tipo")
        val esEdicion = nombre != null

        //Si se está editando, rellena el nombre y selecciona la categoría correspondiente
        if (esEdicion) {
            binding.editNombre.setText(nombre)
            val posicionTipo = tipos.indexOf(tipo)
            if (posicionTipo >= 0) {
                binding.spinnerTipo.setSelection(posicionTipo)
            }
        }

        val titulo = if (esEdicion) R.string.titulo_dialogo_edicion else R.string.titulo_dialogo_alta

        //El listener positivo se asigna en onStart para poder evitar el cierre si hay campos vacíos
        return AlertDialog.Builder(requireContext())
            .setTitle(titulo)
            .setView(binding.root)
            .setPositiveButton(R.string.guardar, null)
            .setNegativeButton(R.string.cancelar, null)
            .create()
    }

    //Configuramos la validación del botón Guardar una vez mostrado el diálogo
    override fun onStart() {
        super.onStart()
        val dialogo = dialog as? AlertDialog ?: return

        dialogo.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
            val nombre = binding.editNombre.text.toString().trim()
            val tipo = binding.spinnerTipo.selectedItem?.toString().orEmpty()

            if (nombre.isEmpty() || tipo.isEmpty()) {
                Toast.makeText(requireContext(), R.string.campos_vacios, Toast.LENGTH_SHORT).show()
            } else {
                alGuardar?.invoke(nombre, tipo)
                dismiss()
            }
        }
    }

    //Liberamos la referencia al binding al destruirse la vista del diálogo
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}