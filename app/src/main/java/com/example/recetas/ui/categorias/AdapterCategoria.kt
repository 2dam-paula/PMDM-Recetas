package com.example.recetas.ui.categorias

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.recetas.databinding.ItemCategoriaBinding

/**
 * Adaptador para el listado horizontal de categorías que enlaza cada par (nombre, imagen)
 * con la vista [ItemCategoriaBinding].
 */
class AdapterCategoria(
    private val listaCategorias: List<Pair<String, Int>>
) : RecyclerView.Adapter<AdapterCategoria.CategoriaViewHolder>() {

    class CategoriaViewHolder(val binding: ItemCategoriaBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoriaViewHolder {
        val binding = ItemCategoriaBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CategoriaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoriaViewHolder, position: Int) {
        val categoria = listaCategorias[position]
        holder.binding.tvNombreCategoria.text = categoria.first
        holder.binding.ivCategoria.setImageResource(categoria.second)
    }

    override fun getItemCount(): Int = listaCategorias.size
}