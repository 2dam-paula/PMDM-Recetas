package com.example.recetas.ui.recetas.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.recetas.databinding.ItemRecetaBinding
import com.example.recetas.domain.models.Receta

class AdapterReceta(
    var listReceta: MutableList<Receta>,
    var deleteOnClick: (Int) -> Unit,
    var updateOnClick: (Int) -> Unit
) : RecyclerView.Adapter<ViewReceta>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewReceta {
        val binding = ItemRecetaBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewReceta(binding, deleteOnClick, updateOnClick)
    }

    override fun getItemCount(): Int = listReceta.size

    override fun onBindViewHolder(holder: ViewReceta, position: Int) {
        holder.renderize(listReceta[position], position)
    }
}