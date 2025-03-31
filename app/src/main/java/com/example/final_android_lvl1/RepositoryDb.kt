package com.example.final_android_lvl1

import com.example.final_android_lvl1.database.AppDatabase
import com.example.final_android_lvl1.database.entity.CollectionFilm
import com.example.final_android_lvl1.database.entity.CustomCollection
import com.example.final_android_lvl1.database.entity.FavoriteFilm
import com.example.final_android_lvl1.database.entity.HistoryItem
import com.example.final_android_lvl1.database.entity.IWatchedThisFilm
import com.example.final_android_lvl1.database.entity.IWatchedThisFilmDao
import com.example.final_android_lvl1.database.entity.WatchlistFilm
import kotlinx.coroutines.flow.Flow

class RepositoryDb(private val database: AppDatabase) {


    suspend fun getCollectionById(collectionId: Long): CustomCollection? {
        return database.customCollectionDao().getCollectionById(collectionId)
    }

    suspend fun removeFilmFromCollection(collectionId: Long, filmId: Int) {
        database.collectionFilmDao().delete(collectionId, filmId)
    }

    suspend fun updateCollectionName(collectionId: Long, newName: String) {
        database.customCollectionDao().updateCollectionName(collectionId, newName)
    }
    // Для раздела "Просмотрено"
    suspend fun addToWatched(kinopoiskId: Int) {
        database.watchedFilmDao().insert(IWatchedThisFilm(kinopoiskId))
    }

    suspend fun deleteFromWatched(kinopoiskId: Int) {
        database.watchedFilmDao().deleteByFilmId(kinopoiskId)
    }

    fun getWatchedFilmsAll(): Flow<List<Int>> {
        return database.watchedFilmDao().getWatchedFilmAll()
    }

    // Для раздела "Коллекции"
    suspend fun createCollection(name: String): Long {
        val collection = CustomCollection(name = name)
        return database.customCollectionDao().insert(collection)
    }

    fun getAllCollections(): Flow<List<CustomCollection>> {
        return database.customCollectionDao().getAllCollections()
    }

    suspend fun deleteCollection(collection: CustomCollection) {
        database.customCollectionDao().delete(collection)
    }

    suspend fun addFilmToCollection(collectionId: Long, kinopoiskId: Int) {
        database.collectionFilmDao().insert(CollectionFilm(collectionId, kinopoiskId))
    }

    suspend fun deleteFilmFromCollection(collectionId: Long, kinopoiskId: Int) {
        database.collectionFilmDao().delete(collectionId, kinopoiskId)
    }


    fun getFilmsInCollection(collectionId: Long): Flow<List<Int>> {
        return database.collectionFilmDao().getFilmsInCollection(collectionId)
    }

    /*// Для раздела "История"
    suspend fun addToHistory(item: HistoryItem) {
        database.historyDao().insert(item)
    }*/

    fun getHistory(): Flow<List<HistoryItem>> {
        return database.historyDao().getHistory()
    }

    suspend fun clearHistory() {
        database.historyDao().clearHistory()
    }

    suspend fun clearHistoryIWatched() {
        database.watchedFilmDao().clearHistoryIWatched()
    }

    suspend fun clearHistoryWatchedList() {
        database.watchlistFilmDao().clearHistory()
    }

    // Для избранного и watchlist
    suspend fun addToFavorites(kinopoiskId: Int) {
        database.favoriteFilmDao().insert(FavoriteFilm(kinopoiskId))
    }

  fun getFavorites(): Flow<List<Int>> {
        return database.favoriteFilmDao().getAllFavoriteIds()
    }

    suspend fun addToWatchlist(kinopoiskId: Int) {
        database.watchlistFilmDao().insert(WatchlistFilm(kinopoiskId))
    }

    fun getWatchList(): Flow<List<Int>> {
        return database.watchlistFilmDao().getAllWatchList()
    }


    suspend fun deleteFromFavorites(kinopoiskId: Int) {
        database.favoriteFilmDao().deleteByFilmId(kinopoiskId)
    }

    suspend fun deleteFromWatchlist(kinopoiskId: Int) {
        database.watchlistFilmDao().deleteByFilmId(kinopoiskId)
    }

    suspend fun addToHistory(item: HistoryItem) {
        val count = database.historyDao().countByItemIdAndType(item.itemId, item.type)
        if (count == 0) {
            database.historyDao().insert(item)
        } else {
            database.historyDao().insert(item.copy(accessedAt = System.currentTimeMillis()))
        }
    }


}