package com.example.final_android_lvl1.entity


import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class SearchTvSeriesSeasons(
    @Json(name = "items")
    val items: List<ItemTvSeriesSeasons>?,
    @Json(name = "total")
    val total: Int?
)

@JsonClass(generateAdapter = true)
data class ItemTvSeriesSeasons(
    @Json(name = "episodes")
    val episodes: List<Episode>?,
    @Json(name = "number")
    val number: Int?
)

@JsonClass(generateAdapter = true)
data class Episode(
    @Json(name = "episodeNumber")
    val episodeNumber: Int?,
    @Json(name = "nameEn")
    val nameEn: Any?,
    @Json(name = "nameRu")
    val nameRu: String?,
    @Json(name = "releaseDate")
    val releaseDate: String?,
    @Json(name = "seasonNumber")
    val seasonNumber: Int?,
    @Json(name = "synopsis")
    val synopsis: String?
)