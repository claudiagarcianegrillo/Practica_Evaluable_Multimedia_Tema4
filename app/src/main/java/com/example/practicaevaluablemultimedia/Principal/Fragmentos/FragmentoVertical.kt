package com.example.practicaevaluablemultimedia.Principal.Fragmentos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.practicaevaluablemultimedia.Principal.Adaptadores.AdaptadorMaquillaje
import com.example.practicaevaluablemultimedia.Principal.Datos.RepositorioMaquillaje
import com.example.practicaevaluablemultimedia.Principal.Dialogos.DialogoEliminar
import com.example.practicaevaluablemultimedia.Principal.Dialogos.DialogoMaquillaje
import com.example.practicaevaluablemultimedia.databinding.FragmentoVerticalBinding

class FragmentoVertical : Fragment() {

    private var _binding: FragmentoVerticalBinding? = null
    private val binding get() = _binding!!

    private lateinit var adaptador: AdaptadorMaquillaje

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentoVerticalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adaptador = AdaptadorMaquillaje(
            RepositorioMaquillaje.obtenerTodos(),
            alEditar = { posicion -> editarMaquillaje(posicion) },
            alEliminar = { posicion -> eliminarMaquillaje(posicion) }
        )

        binding.recyclerVertical.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerVertical.adapter = adaptador

        binding.btnAnadir.setOnClickListener {
            anadirMaquillaje()
        }
    }

    private fun anadirMaquillaje() {
        val dialogo = DialogoMaquillaje.nuevo(null, null)
        dialogo.alGuardar = { nombre, tipo ->
            RepositorioMaquillaje.agregar(nombre, tipo)
            adaptador.notifyItemInserted(RepositorioMaquillaje.obtenerTodos().size - 1)
        }
        dialogo.show(childFragmentManager, "alta")
    }

    private fun editarMaquillaje(posicion: Int) {
        val maquillaje = RepositorioMaquillaje.obtener(posicion)
        val dialogo = DialogoMaquillaje.nuevo(maquillaje.nombre, maquillaje.tipo)
        dialogo.alGuardar = { nombre, tipo ->
            RepositorioMaquillaje.editar(posicion, nombre, tipo)
            adaptador.notifyItemChanged(posicion)
        }
        dialogo.show(childFragmentManager, "edicion")
    }

    private fun eliminarMaquillaje(posicion: Int) {
        val maquillaje = RepositorioMaquillaje.obtener(posicion)
        val dialogo = DialogoEliminar.nuevo(maquillaje.nombre)
        dialogo.alConfirmar = {
            RepositorioMaquillaje.eliminar(posicion)
            adaptador.notifyItemRemoved(posicion)
        }
        dialogo.show(childFragmentManager, "eliminar")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}