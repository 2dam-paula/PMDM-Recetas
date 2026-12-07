package com.example.recetas.domain.models

object Repository {
    val listRecetas: MutableList<Receta> = mutableListOf(
        Receta("Tarta de queso al horno", "Postres", "50 min", "Fácil", "https://images.unsplash.com/photo-1533134242443-d4fd215305ad?w=600"),
        Receta("Brownie de chocolate", "Postres", "35 min", "Fácil", "https://images.unsplash.com/photo-1606313564200-e75d5e30476c?w=600"),
        Receta("Tiramisú clásico", "Postres", "30 min", "Media", "https://images.unsplash.com/photo-1571877227200-a0d98ea607e9?w=600"),
        Receta("Tortitas con sirope", "Postres", "20 min", "Fácil", "https://images.unsplash.com/photo-1567620905732-2d1ec7ab7445?w=600"),
        Receta("Mousse de chocolate", "Postres", "25 min", "Fácil", "https://images.unsplash.com/photo-1541783245831-57d6fb0926d3?w=600"),
        Receta("Churros con chocolate", "Postres", "30 min", "Media", "https://images.unsplash.com/photo-1624371414361-e670edf4898d?w=600"),
        Receta("Crepes de fresa y nata", "Postres", "25 min", "Fácil", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSTqI77qLMktNrUpjmJ4gZCHEa7D4OIAekgp4Jq4Ov50w&s=10"),
        Receta("Tarta de zanahoria", "Postres", "60 min", "Media", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQApp5SbPSA__KpbdZfggHOAswLbWoOIFwbElkaotVsXg&s=10"),
        Receta("Panna cotta de frutos rojos", "Postres", "20 min", "Fácil", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSrXcoauDu_gHpeg2mEL2lMVncDqL3H7kuZV6fcm71peg&s=10"),
        Receta("Arroz con leche", "Postres", "35 min", "Fácil", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTlOBYuNsHOwDccERIsF7oed7JSXxOa70xgXk96_4SAnA&s=10"),
        Receta("Flan de huevo casero", "Postres", "45 min", "Fácil", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQG59x-4Q4eBSU5CdFJdlxFj3T1rxzTmyJnX01mZu2-qg&s=10")
    )
}