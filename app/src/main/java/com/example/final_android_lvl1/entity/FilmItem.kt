package com.example.final_android_lvl1.entity

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class FilmItem(
    @Json(name = "countries")
    val countries: List<Country>?,
    @Json(name = "duration")
    val duration: Int?,
    @Json(name = "genres")
    val genres: List<Genre>?,
    @Json(name = "kinopoiskId")
    val kinopoiskId: Int?,
    @Json(name = "nameEn")
    val nameEn: String?,
    @Json(name = "nameRu")
    val nameRu: String?,
    @Json(name = "posterUrl")
    val posterUrl: String?,
    @Json(name = "posterUrlPreview")
    val posterUrlPreview: String?,
    @Json(name = "premiereRu")
    val premiereRu: String?,
    @Json(name = "year")
    val year: Int?,
    @Json(name = "ratingImdb")
    val ratingImdb: Double?,
    @Json(name = "ratingKinopoisk")
    val ratingKinopoisk: Double?,

)
