package com.example.avantamotors.domain.repository

import com.example.avantamotors.domain.model.Order
import kotlinx.coroutines.flow.Flow

interface CarHistoryRepository {
    fun getCarHistoryRepository(carId: Long): Flow<List<Order>>

}