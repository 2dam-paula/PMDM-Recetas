package com.example.recetas.ui.recetas.adapter

import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.recetas.R
import com.example.recetas.databinding.ItemRecetaBinding
import com.example.recetas.domain.models.Receta

class ViewReceta(
    var binding: ItemRecetaBinding,
    var deleteOnClick: (Int) -> Unit,
    var updateOnClick: (Int) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    fun renderize(receta: Receta, position: Int) {
        binding.txtviewName.text = receta.name
        binding.txtviewCategory.text = receta.category
        binding.txtviewTime.text = receta.time
        binding.txtviewDifficulty.text = receta.difficulty

        Glide.with(itemView.context)
            .load(receta.image)
            .placeholder(R.drawable.cocina)
            .error(R.drawable.cocina)
            .fallback(R.drawable.cocina)
            .centerCrop()
            .into(binding.ivReceta)

        setOnClickListener(position)
    }

    private fun setOnClickListener(position: Int) {
        binding.btnEdit.setOnClickListener {
            updateOnClick(position)
        }
        binding.btnDelete.setOnClickListener {
            deleteOnClick(position)
        }
    }
}