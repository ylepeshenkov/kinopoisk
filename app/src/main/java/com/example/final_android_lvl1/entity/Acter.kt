package com.example.final_android_lvl1.entity


import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class Acter(
    @Json(name = "age")
    val age: Int?,
    @Json(name = "birthday")
    val birthday: String?,
    @Json(name = "birthplace")
    val birthplace: String?,
    @Json(name = "death")
    val death: Any?,
    @Json(name = "deathplace")
    val deathplace: Any?,
    @Json(name = "facts")
    val facts: List<String>?,
    @Json(name = "films")
    val films: List<Film>?,
    @Json(name = "growth")
    val growth: Int?,
    @Json(name = "hasAwards")
    val hasAwards: Int?,
    @Json(name = "nameEn")
    val nameEn: String?,
    @Json(name = "nameRu")
    val nameRu: String?,
    @Json(name = "personId")
    val personId: Int?,
    @Json(name = "posterUrl")
    val posterUrl: String?,
    @Json(name = "profession")
    val profession: String?,
    @Json(name = "sex")
    val sex: String?,
    @Json(name = "spouses")
    val spouses: List<Any>?,
    @Json(name = "webUrl")
    val webUrl: String?
)