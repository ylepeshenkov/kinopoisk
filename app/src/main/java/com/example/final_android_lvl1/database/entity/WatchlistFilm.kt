package com.example.final_android_lvl1.database.entity

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "watchlist_films")
data class WatchlistFilm(
    @PrimaryKey val kinopoiskId: Int,
    val addedAt: Long = System.currentTimeMillis()
)

@Dao
interface WatchlistFilmDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(watchlistFilm: WatchlistFilm)

    @Query("DELETE FROM watchlist_films WHERE kinopoiskId = :filmId")
    suspend fun deleteByFilmId(filmId: Int)

    @Query("SELECT kinopoiskId FROM watchlist_films")
    fun getAllWatchList(): Flow<List<Int>>

    @Query("DELETE FROM watchlist_films")
    suspend fun clearHistory()
}
