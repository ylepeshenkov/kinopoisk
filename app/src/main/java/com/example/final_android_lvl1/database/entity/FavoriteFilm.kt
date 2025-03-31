package com.example.final_android_lvl1.database.entity

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "favorite_films")
data class FavoriteFilm(
    @PrimaryKey val kinopoiskId: Int,
    val addedAt: Long = System.currentTimeMillis()
)

@Dao
interface FavoriteFilmDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(favoriteFilm: FavoriteFilm)

    @Query("DELETE FROM favorite_films WHERE kinopoiskId = :filmId")
    suspend fun deleteByFilmId(filmId: Int)

    @Query("SELECT kinopoiskId FROM favorite_films")
    fun getAllFavoriteIds(): Flow<List<Int>>
}