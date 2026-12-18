package com.example.avantamotors.domain.model

data class Order(
    val id: Long,
    val client: Client,
    val car: Car,
    val description: String,
    val price: Long,
    val status: OrderStatus
)
