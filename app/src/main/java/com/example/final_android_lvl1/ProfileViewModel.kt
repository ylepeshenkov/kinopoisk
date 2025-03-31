package com.example.final_android_lvl1

import android.app.Application
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.final_android_lvl1.database.AppDatabase
import com.example.final_android_lvl1.database.entity.CollectionFilm
import com.example.final_android_lvl1.database.entity.CustomCollection
import com.example.final_android_lvl1.database.entity.HistoryItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class ProfileViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = RepositoryDb(AppDatabase.getDatabase(application))
    private val historyDao = AppDatabase.getDatabase(application).historyDao()

    private val _currentCollection = MutableStateFlow<CustomCollection?>(null)
    val currentCollection: StateFlow<CustomCollection?> = _currentCollection.asStateFlow()


       fun getFilmsInCollection(collectionId: Long): Flow<List<Int>> {
        return when (collectionId) {
            -1L -> repository.getFavorites() // Любимые
            -2L -> repository.getWatchList() // Хочу посмотреть
            else -> repository.getFilmsInCollection(collectionId)
        }
    }

       fun getFilmCountForCollection(collectionId: Long): Flow<Int> {
        return when (collectionId) {
            -1L -> repository.getFavorites().map { it.size }
            -2L -> repository.getWatchList().map { it.size }
            else -> repository.getFilmsInCollection(collectionId).map { it.size }
        }
    }

    fun fetchFavorites(): Flow<List<Int>> {
        return repository.getFavorites()
    }

    fun getWatchList(): Flow<List<Int>> = repository.getWatchList()


     fun removeFromFavorites(kinopoiskId: Int) {
        viewModelScope.launch {
            repository.deleteFromFavorites(kinopoiskId)
        }
     }


     fun removeFromWatchlist(kinopoiskId: Int) {
        viewModelScope.launch {
            repository.deleteFromWatchlist(kinopoiskId)
        }
    }


    suspend fun loadCollection(collectionId: Long) {
        _currentCollection.value = repository.getCollectionById(collectionId)
    }

    // Для раздела "Просмотрено"
    val watchedFilms = repository.getWatchedFilmsAll()

    fun addToWatched(kinopoiskId: Int) {
        viewModelScope.launch {
            repository.addToWatched(kinopoiskId)
        }
    }

    fun deleteFromWatched(kinopoiskId: Int) {
        viewModelScope.launch {
            repository.deleteFromWatched(kinopoiskId)
        }
    }

    fun getWatchedFilmsAll(kinopoiskId: Int) {
        viewModelScope.launch {
            repository.getWatchedFilmsAll()
        }
    }



    // Для раздела "Коллекции"
    val collections = repository.getAllCollections()
    val favorites = repository.getFavorites()
    val watchlist = repository.getWatchList()

    fun createCollection(name: String) {
        viewModelScope.launch {
            repository.createCollection(name)
        }
    }

    fun deleteCollection(collection: CustomCollection) {
        viewModelScope.launch {
            repository.deleteCollection(collection)
        }
    }

    fun updateCollectionName(collectionId: Long, newName: String) {
        viewModelScope.launch {
            repository.updateCollectionName(collectionId, newName)
        }
    }

    /*fun addFilmToCollection(collectionId: Long, kinopoiskId: Int) {
        viewModelScope.launch {
            repository.addFilmToCollection(collectionId, kinopoiskId)
        }
    }*/

    /*fun getFilmsInCollection(collectionId: Long): Flow<List<Int>> {
        return repository.getFilmsInCollection(collectionId)
    }*/

    // Для раздела "История"
    val history = repository.getHistory()

    fun addToHistory(item: HistoryItem) {
        viewModelScope.launch {
            repository.addToHistory(item)
        }
    }

    fun clearHistory() {
        viewModelScope.launch {
            repository.clearHistory()
        }
    }

    // Для избранного и watchlist
    fun addToFavorites(kinopoiskId: Int) {
        viewModelScope.launch {
            repository.addToFavorites(kinopoiskId)
        }
    }

    fun addToWatchlist(kinopoiskId: Int) {
        viewModelScope.launch {
            repository.addToWatchlist(kinopoiskId)
            Log.d("TTT","add $kinopoiskId")
        }
    }

    // Удаление просмотренного
    fun clearHistoryIWatched() {
        viewModelScope.launch {
            repository.clearHistoryIWatched()
        }
    }

    // Удаление истории просмотра
    fun clearHistoryWatchList() {
        viewModelScope.launch {
            repository.clearHistoryWatchedList()
        }
    }

   fun addFilmToCollection(collectionId: Long, filmId: Int) {
        viewModelScope.launch {
            if (collectionId > 0) { // Only for custom collections
                repository.addFilmToCollection(
                    collectionId = collectionId,
                    kinopoiskId = filmId
                )
            }
        }
    }

    fun deleteFilmFromCollection(collectionId: Long, filmId: Int) {
        viewModelScope.launch {
            if (collectionId > 0) { // Only for custom collections
                repository.deleteFilmFromCollection(
                    collectionId = collectionId,
                    kinopoiskId = filmId
                )
            }
        }
    }


    var showAddToCollectionDialog by mutableStateOf(false)
        private set

    var selectedFilmIdForCollection by mutableStateOf<Int?>(null)
        private set

    fun showAddToCollectionDialog(filmId: Int) {
        selectedFilmIdForCollection = filmId
        showAddToCollectionDialog = true
    }

    fun hideAddToCollectionDialog() {
        showAddToCollectionDialog = false
        selectedFilmIdForCollection = null
    }





}