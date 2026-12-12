package com.example.practicaevaluablemultimedia.Principal.Fragmentos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.practicaevaluablemultimedia.Principal.Adaptadores.AdaptadorTipos
import com.example.practicaevaluablemultimedia.Principal.Datos.RepositorioMaquillaje
import com.example.practicaevaluablemultimedia.databinding.FragmentoHorizontalBinding

class FragmentoHorizontal : Fragment() {

    private var _binding: FragmentoHorizontalBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentoHorizontalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.recyclerHorizontal.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerHorizontal.adapter = AdaptadorTipos(RepositorioMaquillaje.obtenerTipos())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}