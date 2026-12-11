package com.example.recetas.ui.recetas.views

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.recetas.databinding.FragmentRecetasBinding
import com.example.recetas.ui.recetas.controller.Controller

/**
 * Fragmento que gestiona el listado principal de recetas y las acciones CRUD
 * (creación, edición y eliminación) mediante diálogos interactivos.
 */
class RecetasFragment : Fragment() {

    lateinit var binding: FragmentRecetasBinding
    private lateinit var controller: Controller

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentRecetasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        controller = Controller(this)
        controller.setAdapter()
    }
}