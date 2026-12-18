package com.example.avantamotors.domain.repository

import com.example.avantamotors.domain.model.Car
import kotlinx.coroutines.flow.Flow

interface GarageRepository {

    fun getMyCars(): Flow<List<Car>>

    suspend fun getCarById(id: Long): Car
    suspend fun addCar(car: Car)
    suspend fun removeCar(car: Car)
    suspend fun setFavorite(car: Car)
}