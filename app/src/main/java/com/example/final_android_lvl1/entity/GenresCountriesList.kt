package com.example.final_android_lvl1.entity


import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class GenresCountriesList(
    @Json(name = "countries")
    val countries: List<Countrys>?,
    @Json(name = "genres")
    val genres: List<Genres>?
)

@JsonClass(generateAdapter = true)
data class Countrys(
    @Json(name = "country")
    val country: String?,
    @Json(name = "id")
    val id: Int?
)

@JsonClass(generateAdapter = true)
data class Genres(
    @Json(name = "genre")
    val genre: String?,
    @Json(name = "id")
    val id: Int?
)