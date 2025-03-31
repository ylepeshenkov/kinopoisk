package com.example.final_android_lvl1.database.entity

import androidx.room.Dao

import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "i_watched_films")
data class IWatchedThisFilm(
    @PrimaryKey val kinopoiskId: Int,
    val watchedAt: Long = System.currentTimeMillis()
)

@Dao
interface IWatchedThisFilmDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(film: IWatchedThisFilm)

    @Query("DELETE FROM i_watched_films WHERE kinopoiskId = :filmId")
    suspend fun deleteByFilmId(filmId: Int): Int

    @Query("SELECT kinopoiskId FROM i_watched_films")
    fun getWatchedFilmAll(): Flow<List<Int>>

    @Query("DELETE FROM i_watched_films")
    suspend fun clearHistoryIWatched()
}

