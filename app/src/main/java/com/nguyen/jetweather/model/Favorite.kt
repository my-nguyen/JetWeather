package com.nguyen.jetweather.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import javax.annotation.Nonnull

@Entity(tableName = "favorite_tbl")
data class Favorite(
    @Nonnull
    @PrimaryKey
    val city: String,
    val country: String,
)
