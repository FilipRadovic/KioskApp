package com.frcoding.kioskapp.domain.model


data class Menu(
    val id: String,
    val name: String,
    val categories: List<MenuCategory>
)
