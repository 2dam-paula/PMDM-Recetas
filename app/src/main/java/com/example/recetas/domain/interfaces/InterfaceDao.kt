// En InterfaceDao.kt
package com.example.recetas.domain.interfaces

import com.example.recetas.domain.models.Receta

interface InterfaceDao {
    fun getDataRecetas(): List<Receta>
    fun addReceta(receta: Receta)
    fun updateReceta(pos: Int, receta: Receta)
    fun deleteReceta(pos: Int)
}