package com.example.recetas.ui.recetas.controller

import androidx.recyclerview.widget.LinearLayoutManager
import com.example.recetas.data.DaoRecetas
import com.example.recetas.domain.models.Receta
import com.example.recetas.ui.recetas.adapter.AdapterReceta
import com.example.recetas.ui.recetas.views.RecetasFragment
import com.example.recetas.ui.recetas.views.dialog.DialogDeleteReceta
import com.example.recetas.ui.recetas.views.dialog.DialogEditReceta
import com.example.recetas.ui.recetas.views.dialog.DialogNewReceta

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

        fragment.binding.btnAdd.setOnClickListener {
            val dialog = DialogNewReceta { nuevaReceta ->
                DaoRecetas.myDao.addReceta(nuevaReceta)
                listRecetas.add(nuevaReceta)
                adapterReceta.notifyItemInserted(listRecetas.size - 1)
                recyclerView.scrollToPosition(listRecetas.size - 1)
            }
            dialog.show(fragment.parentFragmentManager, "DialogNewReceta")
        }
    }

    private fun delReceta(pos: Int) {
        val dialog = DialogDeleteReceta(
            position = pos,
            name = listRecetas[pos].name
        ) { posConfirmada ->
            DaoRecetas.myDao.deleteReceta(posConfirmada)
            listRecetas.removeAt(posConfirmada)
            adapterReceta.notifyItemRemoved(posConfirmada)
            adapterReceta.notifyItemRangeChanged(posConfirmada, listRecetas.size)
        }
        dialog.show(fragment.parentFragmentManager, "DialogDeleteReceta")
    }

    private fun updateReceta(pos: Int) {
        val dialog = DialogEditReceta(listRecetas[pos]) { recetaActualizada ->
            DaoRecetas.myDao.updateReceta(pos, recetaActualizada)
            listRecetas[pos] = recetaActualizada
            adapterReceta.notifyItemChanged(pos)
        }
        dialog.show(fragment.parentFragmentManager, "DialogEditReceta")
    }
}