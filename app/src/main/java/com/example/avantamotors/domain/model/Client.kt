package com.example.avantamotors.domain.model

data class Client(
    val id: Long,
    val fullName: String,
    val phone: String,
    val cars: List<Car>
)
