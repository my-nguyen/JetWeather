package com.nguyen.jetweather.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.nguyen.jetweather.model.Favorite
import kotlinx.coroutines.flow.Flow

@Dao
interface WeatherDao {
    @Query("SELECT * from favorite_tbl")
    fun getAllFavorites(): Flow<List<Favorite>>

    @Query("SELECT * from favorite_tbl where city =:city")
    suspend fun getFavoriteById(city: String): Favorite

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: Favorite)

    @Update(onConflict = OnConflictStrategy.REPLACE)
    suspend fun updateFavorite(favorite: Favorite)

    @Query("DELETE from favorite_tbl")
    suspend fun deleteAllFavorites()

    @Query("DELETE from favorite_tbl WHERE city = :city")
    suspend fun deleteFavorite(city: String)
}