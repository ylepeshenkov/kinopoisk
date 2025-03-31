package com.example.final_android_lvl1.entity


import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

class Acters : ArrayList<ActersItem>()

@JsonClass(generateAdapter = true)
data class ActersItem(
    @Json(name = "description")
    val description: String?,
    @Json(name = "nameEn")
    val nameEn: String?,
    @Json(name = "nameRu")
    val nameRu: String?,
    @Json(name = "posterUrl")
    val posterUrl: String?,
    @Json(name = "professionKey")
    val professionKey: String?,
    @Json(name = "professionText")
    val professionText: String?,
    @Json(name = "staffId")
    val staffId: Int?
)