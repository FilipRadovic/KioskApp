package com.frcoding.kioskapp.domain.model

data class MenuItem(
    val id: String,
    val name: String,
    val description: String?,
    val imageUrl: String?,
    val price: Int?,
    val isAvailable: Boolean
)