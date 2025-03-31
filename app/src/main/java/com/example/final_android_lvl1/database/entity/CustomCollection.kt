package com.example.final_android_lvl1.database.entity

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "custom_collections")
data class CustomCollection(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "collection_films",
    primaryKeys = ["collectionId", "kinopoiskId"],
    foreignKeys = [ForeignKey(
        entity = CustomCollection::class,
        parentColumns = ["id"],
        childColumns = ["collectionId"],
        onDelete = ForeignKey.CASCADE
    )]
)
data class CollectionFilm(
    val collectionId: Long,
    val kinopoiskId: Int,
    val addedAt: Long = System.currentTimeMillis()
)

@Dao
interface CustomCollectionDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(collection: CustomCollection): Long

    @Query("SELECT * FROM custom_collections")
    fun getAllCollections(): Flow<List<CustomCollection>>

    @Delete
    suspend fun delete(collection: CustomCollection): Int

    @Query("SELECT * FROM custom_collections WHERE id = :collectionId")
    suspend fun getCollectionById(collectionId: Long): CustomCollection?

    @Query("UPDATE custom_collections SET name = :newName WHERE id = :collectionId")
    suspend fun updateCollectionName(collectionId: Long, newName: String)

}

@Dao
interface CollectionFilmDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(collectionFilm: CollectionFilm)

    @Query("DELETE FROM collection_films WHERE collectionId = :collectionId AND kinopoiskId = :filmId")
    suspend fun delete(collectionId: Long, filmId: Int): Int

    @Query("SELECT kinopoiskId FROM collection_films WHERE collectionId = :collectionId")
    fun getFilmsInCollection(collectionId: Long): Flow<List<Int>>
}