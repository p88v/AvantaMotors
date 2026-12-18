package com.example.avantamotors.domain.repository

import com.example.avantamotors.domain.model.Car
import kotlinx.coroutines.flow.Flow

interface QueueRepository {

    fun getAllCarsInQueue(): Flow<List<Car>>
    fun getMyCarsInQueue(): Flow<List<Car>>
    fun refreshQueue(): Flow<List<Car>>
}