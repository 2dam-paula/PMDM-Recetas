package com.example.recetas.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.recetas.R

/**
 * Fragmento principal que divide la interfaz en dos secciones proporcionales (20% / 80%):
 * un carrusel horizontal de categorías en la parte superior y el listado vertical de recetas debajo.
 */
class HomeFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }
}