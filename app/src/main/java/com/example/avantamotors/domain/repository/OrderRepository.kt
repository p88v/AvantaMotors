package com.example.avantamotors.domain.repository

import com.example.avantamotors.domain.model.Order
import kotlinx.coroutines.flow.Flow

interface OrderRepository {
    fun getActiveOrder(clientId: Long): Flow<List<Order?>>
    fun getActiveOrderByCarId(carId: Long): Flow<List<Order?>>
    suspend fun getOrderById(orderId: Long): Order
}