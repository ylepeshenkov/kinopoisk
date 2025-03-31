package com.example.final_android_lvl1.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "films")
data class Film(
    @PrimaryKey(autoGenerate = false)
    val kinopoiskId: Int,
    val lastUpdated: Long = System.currentTimeMillis(),
    val isWatched: Boolean = false,
    val isFavorite: Boolean = false,
    val inWatchlist: Boolean = false
)