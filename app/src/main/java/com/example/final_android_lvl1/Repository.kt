package com.example.final_android_lvl1

import com.example.final_android_lvl1.database.AppDatabase
import com.example.final_android_lvl1.database.entity.FavoriteFilm
import com.example.final_android_lvl1.entity.Acter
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
import kotlinx.coroutines.delay
import retrofit2.http.Query

class Repository {

    suspend fun getSearch (countries: Int, genres: Int, order: String, type: String, ratingFrom: Int, ratingTo: Int, yearFrom: Int, yearTo: Int, keyword: String): Popular {
        return NetworkApi.RetrofitInstance.searchApi.getSearch(countries, genres, order, type,ratingFrom, ratingTo, yearFrom, yearTo, keyword)
    }

    //похожие фильмы
    suspend fun getSimilarsFilms (id: Int): SimilarsFilms {
        return NetworkApi.RetrofitInstance.similarsFilmsApi.getSimilarsFilm(id)
    }

    //для галереи
    suspend fun getFilmImages (filmId: Int, type: String, page: Int ): FilmImages {
        return NetworkApi.RetrofitInstance.filmImagesApi.getFilmImages(filmId, type, page)
    }

    //информация о актере
    suspend fun getActer (id: Int): Acter {
        return NetworkApi.RetrofitInstance.acterApi.getActer(id)
    }

    //инфо о актерах
    suspend fun getActers (filmId: Int): List<ActersItem> {
        return NetworkApi.RetrofitInstance.actersApi.getActers(filmId)
    }
    // премьеры
    suspend fun getPremiers (year: Int, month: String, page: Int): Premiers {
        return NetworkApi.RetrofitInstance.premiersApi.getPremiers(year, month, page)
    }

    //топ популярные
    suspend fun getPopularTop(): Top250 {
        return NetworkApi.RetrofitInstance.popularTop.getPopularTop()
    }

    //для генерации популярных
    suspend fun getPopular (countries: Int, genres: Int, page: Int): Popular {
        return NetworkApi.RetrofitInstance.popularApi.getPopular(countries,genres,page)
    }

    // топ 250
    suspend fun getTop250(page: Int): Top250 {
        return NetworkApi.RetrofitInstance.top250Api.getTop250(page)
    }

    //сериалы
    suspend fun getTvSeries (page: Int): Popular {
        return NetworkApi.RetrofitInstance.tvSeriesApi.getTvSeries(page)
    }

    suspend fun getTvSeriesSeasons (id: Int): SearchTvSeriesSeasons {
        return NetworkApi.RetrofitInstance.searchTvSeriesSeasonsApi.getSearchTvSeriesSeasons(id)
    }

    suspend fun getByKinopoiskId (id: Int): SearchByKinopoiskId {
        return NetworkApi.RetrofitInstance.searchByKinopoiskIdApi.getByKinopoiskId(id)
    }

    suspend fun getGenresAndCountries (): GenresCountriesList {
        return NetworkApi.RetrofitInstance.genresAndCountriesApi.getGenresAndCountries()
    }





}