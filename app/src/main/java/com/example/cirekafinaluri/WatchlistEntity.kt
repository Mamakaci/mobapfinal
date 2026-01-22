package com.example.cirekafinaluri

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Watchlist")
data class WatchlistEntity(
    @PrimaryKey val name: String,
    val description: String,
    val imageResId: Int
)
