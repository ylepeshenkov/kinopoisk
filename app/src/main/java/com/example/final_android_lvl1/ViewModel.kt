package com.example.final_android_lvl1

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.final_android_lvl1.NetworkApi.RetrofitInstance.BASE_URL
import com.example.final_android_lvl1.entity.Acter
import com.example.final_android_lvl1.entity.Acters
import com.example.final_android_lvl1.entity.ActersItem
import com.example.final_android_lvl1.entity.ApiStatus
import com.example.final_android_lvl1.entity.Countrys
import com.example.final_android_lvl1.entity.FilmImages
import com.example.final_android_lvl1.entity.FilmItem
import com.example.final_android_lvl1.entity.Genres
import com.example.final_android_lvl1.entity.GenresCountriesList
import com.example.final_android_lvl1.entity.Popular
import com.example.final_android_lvl1.entity.PopularItem
import com.example.final_android_lvl1.entity.Premiers
import com.example.final_android_lvl1.entity.PremiersItem
import com.example.final_android_lvl1.entity.SearchByKinopoiskId
import com.example.final_android_lvl1.entity.SearchTvSeriesSeasons
import com.example.final_android_lvl1.entity.Series
import com.example.final_android_lvl1.entity.SimilarsFilms
import com.example.final_android_lvl1.entity.Top250
import com.example.final_android_lvl1.entity.Top250Item
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.URL
import java.net.UnknownHostException
import javax.net.ssl.HttpsURLConnection
import kotlin.math.roundToInt

class MainViewModel() : ViewModel() {

    private val repository = Repository()

    private val _searchText = MutableStateFlow("")
    val searchText: StateFlow<String> = _searchText.asStateFlow()

    fun updateSearchText(text: String) {
        _searchText.value = text
    }

    private val _searchState = MutableStateFlow<SearchState>(SearchState.Idle)
    val searchState: StateFlow<SearchState> = _searchState.asStateFlow()

    private val _searchResults = MutableStateFlow<Popular?>(null)
    val searchResults: StateFlow<Popular?> = _searchResults.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()


    sealed class SearchState {
        object Idle : SearchState()
        object Loading : SearchState()
        data class Success(val data: Popular) : SearchState()
        data class Error(val message: String) : SearchState()
    }


    var selectedContentType = mutableStateOf(0) // 0=ALL, 1=FILM, 2=TV_SERIES
    var selectedCountry = mutableStateOf<Countrys?>(
        Countrys(id = 34, country = "Россия")
    )
    var selectedGenre = mutableStateOf<Genres?>(Genres(genre="комедия", id=13))
    var yearRange = mutableStateOf(2000 to 2025)
    var ratingRange = mutableStateOf(0f..10f)
    var sortOption = mutableStateOf(0) // 0=YEAR, 1=NUM_VOTE, 2=RATING
    var watchedStatus = mutableStateOf(false)
    var genresCountriesList = mutableStateOf<GenresCountriesList?>(null)



    val selectedContentTypeForApiValue: String
        get() = when (selectedContentType.value) {
            0 -> "ALL"
            1 -> "FILM"
            2 -> "TV_SERIES"
            else -> "ALL" // default
        }

    val selectedSortOptionForApiValue: String
        get() = when (sortOption.value) {
            0 -> "YEAR"
            1 -> "NUM_VOTE"
            2 -> "RATING"
            else -> "RATING" // default
        }


    init {
        loadGenresAndCountries()
    }

    private fun loadGenresAndCountries() {
        viewModelScope.launch {
            genresCountriesList.value = getGenresAndCountries()
        }
    }

    fun performSearch() {
        _searchState.value = SearchState.Loading
        viewModelScope.launch {
            try {
                val response = Repository().getSearch(
                    countries = selectedCountry.value?.id ?: 0,
                    genres = selectedGenre.value?.id ?: 0,
                    order = selectedSortOptionForApiValue,
                    type = selectedContentTypeForApiValue,
                    ratingFrom = ratingRange.value.start.roundToInt(),
                    ratingTo = ratingRange.value.endInclusive.roundToInt(),
                    yearFrom = yearRange.value.first,
                    yearTo = yearRange.value.second,
                    keyword = searchText.value
                )
                Log.d("TTTSearch","$selectedCountry")
                Log.d("TTTSearch_genre","$selectedGenre")
                Log.d("TTTSearch_selectedcontent","$selectedContentType")
                Log.d("TTTSearch_yearrange","$yearRange")
                Log.d("TTTSearch","$ratingRange")
                Log.d("TTTSearch","$ratingRange")
                Log.d("TTTSearchsortoption","$sortOption")
                Log.d("TTTSearch","$watchedStatus")
                Log.d("TTTSearch_yearrange","$yearRange")
                Log.d("TTTSearch", searchText.value)

                if (response.items.isEmpty()) {
                    _searchState.value = SearchState.Error("No results found")
                } else {
                    _searchState.value = SearchState.Success(response)
                }
            } catch (e: Exception) {
                _searchState.value = SearchState.Error(e.message ?: "Search failed")
            }
        }
    }


    private val _getDataState = MutableStateFlow<List<Premiers>>(emptyList())
    val getDataState: StateFlow<List<Premiers>> = _getDataState

    private var _apiState = MutableStateFlow<ApiStatus>(ApiStatus.IDLE)
    var apiState: StateFlow<ApiStatus> = _apiState


    suspend fun getSearch(
        countries: Int,
        genres: Int,
        order: String,
        type: String,
        ratingFrom: Int,
        ratingTo: Int,
        yearFrom: Int,
        yearTo: Int,
        imdbId: String,
        keyword: String
    ): Popular {
        return Repository().getSearch(
            countries,
            genres,
            order,
            type,
            ratingFrom,
            ratingTo,
            yearFrom,
            yearTo,
            keyword
        )
    }

    suspend fun getSimilarsFilms(id: Int): SimilarsFilms {
        return Repository().getSimilarsFilms(id)
    }

    suspend fun getFilmImages(filmId: Int, type: String, page: Int): FilmImages {
        return Repository().getFilmImages(filmId, type, page)
    }

    suspend fun getActer(id: Int): Acter {
        return Repository().getActer(id)
    }

    suspend fun getActers(filmId: Int): List<ActersItem> {
        return Repository().getActers(filmId)
    }

    suspend fun getPremiers(year: Int, month: String, page: Int): Premiers {
        return Repository().getPremiers(year, month, page)
    }

    suspend fun getPopularTop(): Top250 {
        return Repository().getPopularTop()
    }

    suspend fun getPopular(countries: Int, genres: Int, page: Int): Popular {
        return Repository().getPopular(countries, genres, page)
    }

    suspend fun getTop250(page: Int): Top250 {
        return Repository().getTop250(page)
    }

    suspend fun getTvSeries(page: Int): Popular {
        return Repository().getTvSeries(page)
    }

    suspend fun getSearchTvSeriesAmdSeasons(id: Int): SearchTvSeriesSeasons {
        return Repository().getTvSeriesSeasons(id)
    }

    suspend fun getByKinopoiskId(id: Int): SearchByKinopoiskId {
        return Repository().getByKinopoiskId(id)
    }

    suspend fun getGenresAndCountries(): GenresCountriesList {
        return Repository().getGenresAndCountries()
    }

    //��������� ��� premiers
    fun getPremiersPager(year: Int, month: String): Flow<PagingData<PremiersItem>> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = {
                PremiersPagingSource(year, month, repository)
            }
        ).flow
    }

    //��������� ��� popularTop
    fun getPopularTopPager(): Flow<PagingData<Top250Item>> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = {
                PopularTopPagingSource(repository)
            }
        ).flow
    }

    //��������� ��� popular
    fun getPopularPager(country: Int, genre: Int): Flow<PagingData<PopularItem>> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = {
                PopularPagingSource(country, genre, repository)
            }
        ).flow
    }

    //��������� ��� popularrandom1
    fun getPopularRandom1Pager(country: Int, genre: Int): Flow<PagingData<PopularItem>> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = {
                PopularPagingSource(country, genre, repository)
            }
        ).flow
    }

    //��������� ��� top250
    fun getTop250Pager(): Flow<PagingData<Top250Item>> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = {
                Top250PagingSource(repository)
            }
        ).flow
    }

    //��������� ��� popularrandom2
    fun getPopularRandom2Pager(country: Int, genre: Int): Flow<PagingData<PopularItem>> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = {
                PopularPagingSource(country, genre, repository)
            }
        ).flow
    }

    //��������� ��� ��������
    fun getTVSeriesPager(): Flow<PagingData<PopularItem>> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = {
                TvSeriesPagingSource(repository)
            }
        ).flow
    }


    suspend fun checkApiConnection(): ApiStatus {
        return withContext(Dispatchers.IO) {
            var connection: HttpsURLConnection? = null
            try {
                val url = URL(BASE_URL)
                connection = url.openConnection() as HttpsURLConnection
                connection.requestMethod = "GET"
                connection.connectTimeout = 500
                connection.readTimeout = 500


                connection.connect()

                Log.e("TTTAPI1", "${apiState.value} ${connection.responseCode}")

                if (connection.responseCode == HttpsURLConnection.HTTP_OK) {
                    Log.e("TTTAPI11", "${apiState.value} ${connection.responseCode}")
                    ApiStatus.SUCCESS
                } else {
                    Log.e("TTTAPI2", "Error: ${apiState.value}${connection.responseCode}")
                    ApiStatus.ERROR
                }
            } catch (e: SocketTimeoutException) {
                Log.e("TTTAPI4", "Connection timed out${apiState.value}", e)
                ApiStatus.ERROR
            } catch (e: UnknownHostException) {
                Log.e("TTTAPI5", "Unknown host${apiState.value}", e)
                ApiStatus.ERROR
            } catch (e: IOException) {
                Log.e("TTTAPI6", "IO Exception${apiState.value}", e)
                ApiStatus.ERROR
            } catch (e: Exception) {
                Log.e("TTTAPI3", "Exception occurred${apiState.value}", e)
                ApiStatus.ERROR
            } finally {
                Log.e("TTTAPIfinal", "Code ${apiState.value}")
                connection?.disconnect()
            }
        }
    }

    fun checkApiStatus(): ApiStatus {
        viewModelScope.launch {
            val status = checkApiConnection()
            _apiState.value = status
            apiState.collect {
                Log.d("TTTApiStateCheck", "Updated state: $it")
            }
        }
        return _apiState.value
    }

    fun updateApiStatus(status: ApiStatus) {
        _apiState.value = status
    }
}


