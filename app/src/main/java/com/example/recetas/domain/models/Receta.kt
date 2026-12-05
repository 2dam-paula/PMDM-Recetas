package com.example.recetas.domain.models

class Receta(
    var name: String,
    var category: String,
    var time: String,
    var difficulty: String,
    var image: String
) {
    override fun toString(): String {
        return "Receta(name='$name', category='$category', time='$time', difficulty='$difficulty', image='$image')"
    }
}