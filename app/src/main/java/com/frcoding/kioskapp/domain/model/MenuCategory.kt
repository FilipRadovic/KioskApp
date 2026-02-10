package com.frcoding.kioskapp.domain.model

data class MenuCategory(
    val id: String,
    val name: String,
    val order: Int,
    val menuItems: List<MenuItem>
)
