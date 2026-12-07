package com.example.recetas.ui.categorias

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.recetas.databinding.ItemCategoriaBinding

class AdapterCategoria(
    private val listaCategorias: List<String>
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
        holder.binding.tvNombreCategoria.text = listaCategorias[position]
    }

    override fun getItemCount(): Int = listaCategorias.size
}