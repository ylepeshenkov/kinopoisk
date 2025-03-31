package com.example.final_android_lvl1.entity


import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Premiers(
    @Json(name = "items")
    val items: List<PremiersItem>?,
    @Json(name = "total")
    val total: Int?
)

@JsonClass(generateAdapter = true)
data class Country(
    @Json(name = "country")
    val country: String?
)

@JsonClass(generateAdapter = true)
data class Genre(
    @Json(name = "genre")
    val genre: String?
)

@JsonClass(generateAdapter = true)
data class PremiersItem(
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
    @Json(name = "ratingKinopoisk")
    val ratingKinopoisk: Double?,
    @Json(name = "ratingImdb")
    val ratingImdb: Double?,
)

