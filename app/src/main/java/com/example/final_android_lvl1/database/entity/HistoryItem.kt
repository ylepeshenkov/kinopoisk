package com.example.final_android_lvl1.database.entity

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Index
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Entity(
    tableName = "history_items",
    indices = [Index(value = ["itemId", "type"], unique = true)]
)
data class HistoryItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val itemId: Int,
    val type: String,
    val name: String,
    val posterUrl: String?,
    val accessedAt: Long = System.currentTimeMillis()
)

@Dao
interface HistoryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: HistoryItem)

    @Query("SELECT * FROM history_items ORDER BY accessedAt DESC LIMIT 50")
    fun getHistory(): Flow<List<HistoryItem>>

    @Query("DELETE FROM history_items")
    suspend fun clearHistory()

    @Query("SELECT * FROM history_items WHERE type = :type ORDER BY accessedAt DESC")
    fun getHistoryByType(type: String): Flow<List<HistoryItem>>

    @Query("DELETE FROM history_items WHERE itemId = :itemId AND type = :type")
    suspend fun removeFromHistory(itemId: Int, type: String)

    @Query("SELECT COUNT(*) FROM history_items WHERE itemId = :itemId AND type = :type")
    suspend fun countByItemIdAndType(itemId: Int, type: String): Int


}