package com.example.recetas.domain.interfaces

import com.example.recetas.domain.models.Receta

interface InterfaceDao {
    fun getDataRecetas(): List<Receta>
}