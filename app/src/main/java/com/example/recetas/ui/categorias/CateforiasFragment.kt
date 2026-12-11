package com.example.recetas.ui.categorias

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.recetas.R
import com.example.recetas.databinding.FragmentCategoriasBinding

/**
 * Fragmento encargado de inicializar y mostrar el [RecyclerView] horizontal de categorías
 * vinculando cada nombre con su recurso gráfico correspondiente.
 */
class CategoriasFragment : Fragment() {

    private var _binding: FragmentCategoriasBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCategoriasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val categorias = listOf(
            Pair("Tartas", R.drawable.tarta),
            Pair("Chocolate", R.drawable.chocolate),
            Pair("Postres fríos", R.drawable.postres_frios),
            Pair("Tradicional", R.drawable.postres_tradicionales),
            Pair("Frutas", R.drawable.frutas),
            Pair("Horno", R.drawable.horno),
            Pair("Rápidos", R.drawable.rapidos)
        )

        // LinearLayoutManager en HORIZONTAL
        binding.rvCategorias.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.rvCategorias.adapter = AdapterCategoria(categorias)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}