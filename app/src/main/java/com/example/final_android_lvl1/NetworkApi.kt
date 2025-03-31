package com.example.final_android_lvl1

import com.example.final_android_lvl1.entity.Acter
import com.example.final_android_lvl1.entity.Acters
import com.example.final_android_lvl1.entity.ActersItem
import com.example.final_android_lvl1.entity.FilmImages
import com.example.final_android_lvl1.entity.FilmItem
import com.example.final_android_lvl1.entity.GenresCountriesList
import com.example.final_android_lvl1.entity.Popular
import com.example.final_android_lvl1.entity.Premiers
import com.example.final_android_lvl1.entity.SearchByKinopoiskId
import com.example.final_android_lvl1.entity.SearchTvSeriesSeasons
import com.example.final_android_lvl1.entity.Series
import com.example.final_android_lvl1.entity.SimilarsFilms
import com.example.final_android_lvl1.entity.Top250
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.PATCH
import retrofit2.http.Path
import retrofit2.http.Query

class NetworkApi {

    private companion object {

       // private const val api_key = "b5f0a16d-f3b2-4102-8538-c22faf96f36a"
       private const val api_key = "2f6af3a0-8ea9-4226-811b-a470231a69e4"
     //private const val api_key = "62b0198c-d44e-448e-9277-4de50f1d15fd"

    }

    object RetrofitInstance {
        const val BASE_URL = "https://kinopoiskapiunofficial.tech"

        val moshi = Moshi.Builder()
            .addLast(KotlinJsonAdapterFactory())
            .build()

        private val retrofit =
            Retrofit.Builder()
                .addConverterFactory(MoshiConverterFactory.create(moshi))
                .baseUrl(BASE_URL)
                .build()

        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        val client = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()

        val searchApi: SearchApi = retrofit.create(SearchApi::class.java)
        val premiersApi: PremiersApi = retrofit.create(PremiersApi::class.java)
        val top250Api: Top250Api = retrofit.create(Top250Api::class.java)
        val popularTop: PopularTopApi = retrofit.create(PopularTopApi::class.java)
        val popularApi: PopularApi = retrofit.create(PopularApi::class.java)
        val tvSeriesApi: TvSeriesApi = retrofit.create(TvSeriesApi::class.java)
        val searchTvSeriesSeasonsApi: SearchTvSeriesSeasonsApi = retrofit.create(SearchTvSeriesSeasonsApi::class.java)
        val searchByKinopoiskIdApi: SearchByKinopoiskIdApi = retrofit.create(SearchByKinopoiskIdApi::class.java)
        val actersApi: ActersApi = retrofit.create(ActersApi::class.java)
        val acterApi: ActerApi = retrofit.create(ActerApi::class.java)
        val filmImagesApi: FilmImagesApi = retrofit.create(FilmImagesApi::class.java)
        val similarsFilmsApi: SimilarsFilmApi = retrofit.create(SimilarsFilmApi::class.java)
        val genresAndCountriesApi: GenresAndCountriesApi= retrofit.create(GenresAndCountriesApi::class.java)
    }


    //similar films
    interface SimilarsFilmApi {
        @Headers("X-API-KEY: $api_key")
        @GET("/api/v2.2/films/{id}/similars")
        suspend fun getSimilarsFilm(@Path("id") id: Int): SimilarsFilms
    }

    //images from film
    interface FilmImagesApi {
        @Headers("X-API-KEY: $api_key")
        @GET("/api/v2.2/films/{id}/images")
        suspend fun getFilmImages(@Path("id") id: Int, @Query("type") type: String, @Query("page") page: Int): FilmImages
    }

    //only one acter
    interface ActerApi {
        @Headers("X-API-KEY: $api_key")
        @GET("/api/v1/staff/{id}")
        suspend fun getActer(@Path("id") id: Int): Acter
    }

    //acters in film
    interface ActersApi {
        @Headers("X-API-KEY: $api_key")
        @GET("api/v1/staff")
        suspend fun getActers(@Query("filmId") filmId: Int): List<ActersItem>
    }

    interface PremiersApi {
        @Headers("X-API-KEY: $api_key")
        @GET("/api/v2.2/films/premieres")
        suspend fun getPremiers(@Query("year") year: Int, @Query("month") month: String, @Query("page")page: Int): Premiers
    }

    interface PopularTopApi {
        @Headers("X-API-KEY: $api_key")
        @GET("/api/v2.2/films/collections?type=TOP_POPULAR_ALL")
        suspend fun getPopularTop(): Top250
    }

    interface PopularApi {
        @Headers("X-API-KEY: $api_key")
        @GET("/api/v2.2/films?order=RATING")
        suspend fun getPopular(@Query("countries") countries: Int, @Query("genres") genres: Int, @Query("page")page: Int): Popular
    }

    interface Top250Api {
        @Headers("X-API-KEY: $api_key")
        @GET("/api/v2.2/films/collections?type=TOP_250_MOVIES")
        suspend fun getTop250(@Query("page")page: Int): Top250
    }

    interface TvSeriesApi {
        @Headers("X-API-KEY: $api_key")
        @GET("/api/v2.2/films?order=RATING&type=TV_SERIES")
        suspend fun getTvSeries(@Query("page")page: Int): Popular
    }

    interface SearchTvSeriesSeasonsApi {
        @Headers("X-API-KEY: $api_key")
        @GET("/api/v2.2/films/{id}/seasons")
        suspend fun getSearchTvSeriesSeasons(@Path("id") id: Int): SearchTvSeriesSeasons
    }

    interface SearchByKinopoiskIdApi {
        @Headers("X-API-KEY: $api_key")
        @GET("/api/v2.2/films/{id}")
        suspend fun getByKinopoiskId(@Path("id") id: Int): SearchByKinopoiskId
    }

    interface GenresAndCountriesApi {
        @Headers("X-API-KEY: $api_key")
        @GET("/api/v2.2/films/filters")
        suspend fun getGenresAndCountries(): GenresCountriesList
    }

    interface SearchApi {
        @Headers("X-API-KEY: $api_key")
        @GET("/api/v2.2/films")
        suspend fun getSearch(@Query("countries") countries: Int, @Query("genres") genres: Int, @Query("order") order: String, @Query("type") type: String, @Query("ratingFrom") ratingFrom: Int, @Query("ratingTo") ratingTo: Int, @Query("yearFrom") yearFrom: Int, @Query("yearTo") yearTo: Int, @Query("keyword") keyword: String): Popular
    }


}