package com.example.recetas.data

import com.example.recetas.domain.interfaces.InterfaceDao
import com.example.recetas.domain.models.Receta
import com.example.recetas.domain.models.Repository
import com.example.recetas.domain.models.Repository.listRecetas

class DaoRecetas private constructor() : InterfaceDao{
    companion object {
        val myDao: DaoRecetas by lazy {
            DaoRecetas()
        }
    }

    override fun getDataRecetas(): List<Receta> = Repository.listRecetas

    override fun addReceta(receta: Receta) {
        Repository.listRecetas.add(receta)
    }

    override fun updateReceta(pos: Int, receta: Receta) {
        if (pos in Repository.listRecetas.indices) {
            Repository.listRecetas[pos] = receta
        }
    }

    override fun deleteReceta(pos: Int) {
        if (pos in Repository.listRecetas.indices) {
            Repository.listRecetas.removeAt(pos)
        }
    }

}