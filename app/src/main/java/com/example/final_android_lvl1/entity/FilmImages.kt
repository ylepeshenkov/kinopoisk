package com.example.final_android_lvl1.entity


import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class FilmImages(
    @Json(name = "items")
    val items: List<FilmImagesForGallery>?,
    @Json(name = "total")
    val total: Int?,
    @Json(name = "totalPages")
    val totalPages: Int?
)

@JsonClass(generateAdapter = true)
data class FilmImagesForGallery(
    @Json(name = "imageUrl")
    val imageUrl: String?,
    @Json(name = "previewUrl")
    val previewUrl: String?
)