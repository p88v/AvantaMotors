package com.example.avantamotors.domain.model

data class Car(
    val id: Long,
    val brand: String,
    val model: String,
    val vin: String,
    val isFavorite: Boolean = false,
)