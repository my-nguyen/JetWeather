package com.nguyen.jetweather.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import javax.annotation.Nonnull

@Entity(tableName = "unit_tbl")
data class Unite(@Nonnull @PrimaryKey val unit: String)
