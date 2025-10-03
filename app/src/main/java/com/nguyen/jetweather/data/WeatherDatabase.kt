package com.nguyen.jetweather.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.nguyen.jetweather.model.Favorite
import com.nguyen.jetweather.model.Unite

@Database(entities = [Favorite::class, Unite::class], version = 2, exportSchema = false)
abstract class WeatherDatabase : RoomDatabase() {
    abstract fun weatherDao(): WeatherDao
}