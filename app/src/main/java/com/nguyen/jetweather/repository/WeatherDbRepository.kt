package com.nguyen.jetweather.repository

import com.nguyen.jetweather.data.WeatherDao
import com.nguyen.jetweather.model.Favorite
import com.nguyen.jetweather.model.Unite
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class WeatherDbRepository @Inject constructor(private val weatherDao: WeatherDao) {
    fun getAllFavorites(): Flow<List<Favorite>> = weatherDao.getAllFavorites()

    suspend fun insertFavorite(favorite: Favorite) = weatherDao.insertFavorite(favorite)

    suspend fun updateFavorite(favorite: Favorite) = weatherDao.updateFavorite(favorite)

    suspend fun deleteAllFavorites() = weatherDao.deleteAllFavorites()

    suspend fun deleteFavorite(favorite: Favorite) = weatherDao.deleteFavorite(favorite)

    suspend fun getFavoriteById(city: String): Favorite = weatherDao.getFavoriteById(city)

    fun getAllUnits(): Flow<List<Unite>> = weatherDao.getAllUnits()

    suspend fun insertUnit(unit: Unite) = weatherDao.insertUnit(unit)

    suspend fun updateUnit(unit: Unite) = weatherDao.updateUnit(unit)

    suspend fun deleteAllUnits() = weatherDao.deleteAllUnits()

    suspend fun deleteUnit(unit: Unite) = weatherDao.deleteUnit(unit)
}