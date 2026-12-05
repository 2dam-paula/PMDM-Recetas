package com.example.recetas.ui.recetas.controller

import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.recetas.data.DaoRecetas
import com.example.recetas.domain.models.Receta
import com.example.recetas.ui.recetas.adapter.AdapterReceta
import com.example.recetas.ui.recetas.views.RecetasFragment

class Controller(val fragment: RecetasFragment) {

    lateinit var listRecetas: MutableList<Receta>
    lateinit var adapterReceta: AdapterReceta

    init {
        initData()
    }

    private fun initData() {
        listRecetas = DaoRecetas.myDao.getDataRecetas().toMutableList()
    }

    fun setAdapter() {
        val recyclerView = fragment.binding.myRecyclerView
        recyclerView.layoutManager = LinearLayoutManager(fragment.requireContext())

        adapterReceta = AdapterReceta(
            listRecetas,
            deleteOnClick = { pos -> delReceta(pos) },
            updateOnClick = { pos -> updateReceta(pos) }
        )
        recyclerView.adapter = adapterReceta
    }

    private fun delReceta(pos: Int) {
        val nombre = listRecetas[pos].name
        listRecetas.removeAt(pos)
        adapterReceta.notifyItemRemoved(pos)
        adapterReceta.notifyItemRangeChanged(pos, listRecetas.size)
        Toast.makeText(fragment.requireContext(), "Receta '$nombre' eliminada", Toast.LENGTH_SHORT).show()
    }

    private fun updateReceta(pos: Int) {

    }
}