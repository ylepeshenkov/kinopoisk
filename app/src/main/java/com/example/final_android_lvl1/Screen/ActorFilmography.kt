package com.example.final_android_lvl1.Screen


import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.final_android_lvl1.MainViewModel
import com.example.final_android_lvl1.R
import com.example.final_android_lvl1.entity.Acter
import com.example.final_android_lvl1.entity.Film
import com.example.final_android_lvl1.entity.SearchByKinopoiskId


@Composable
fun ActorFilmographyWithTabs(
    acterId: Int?,
    viewModel: MainViewModel,
    onClick: () -> Unit,
    navController: NavController,
) {
    var selectedTab by remember { mutableStateOf(0) }
    var acter by remember { mutableStateOf<Acter?>(null) }
    var filmsWithPosters by remember { mutableStateOf<List<Pair<Film, SearchByKinopoiskId?>>?>(null) }


    fun getDisplayName(professionKey: String): String {
        return when (professionKey) {
            "ACTOR" -> "Актер"
            "DIRECTOR" -> "Режисер"
            "PRODUCER" -> "Продюссер"
            "HIMSELF" -> "Самого себя"
            "HRONO_TITR_FEMALE" -> "Женщина за кадром"
            "DESIGN" -> "Художник"
            "WRITER" -> "Сценарист"
            "HERSELF" -> "Саму себя"
            "HRONO_TITR_MALE" -> "Мужчина за кадром"
            "VOICE_MALE" -> "Мужской голос"
            "EDITOR" -> "Редактор"
            "COMPOSER" -> "Композитор"
            "OPERATOR" -> "Оператор"
            else -> professionKey
        }
    }

    val professionTabs = filmsWithPosters
        ?.mapNotNull { it.first.professionKey }
        ?.distinct()
        ?: emptyList()

    // считаем фильмы для каждой профессии
    val filmCounts = remember { mutableStateMapOf<String, Int>() }
    LaunchedEffect(filmsWithPosters) {
        professionTabs.forEach { professionKey ->
            filmCounts[professionKey] =
                filmsWithPosters?.count { it.first.professionKey == professionKey } ?: 0
        }
    }

    LaunchedEffect(acterId) {
        if (acterId != null) {
            val films = viewModel.getActer(acterId)?.films
            films?.let {
                val filmsWithPostersList = it.map { film ->
                    val filmDetails = film.filmId?.let { id -> viewModel.getByKinopoiskId(id) }
                    Pair(film, filmDetails)
                }
                filmsWithPosters = filmsWithPostersList
            }
        }
    }

    Column(
        modifier = Modifier
            .padding(start = 15.dp, top = 50.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            AsyncImage(
                modifier = Modifier
                    .clickable {
                        navController.popBackStack()
                    }
                    .size(height = 20.dp, width = 30.dp)
                    .padding(start = 10.dp),
                model = R.drawable.baseline_arrow_back_ios_24,
                contentScale = ContentScale.Crop,
                contentDescription = "назад")

            Text(
                text = "Фильмография",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                modifier = Modifier
                    .weight(1f)
                    .wrapContentWidth(Alignment.CenterHorizontally)
            )
        }


        Text(
            text = " ${acter?.nameRu ?: ""} ",
            modifier = Modifier,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )


        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            items(professionTabs.size) { index ->
                val professionKey = professionTabs[index]
                val displayName = getDisplayName(professionKey)
                val filmCount = filmCounts[professionKey] ?: 0

                Text(
                    text = "$displayName ($filmCount)",
                    modifier = Modifier
                        .clickable {
                            selectedTab = index
                        }
                        .padding(8.dp)
                        .clip(RoundedCornerShape(50))
                        .background(
                            if (selectedTab == index) Color.Blue else Color.Transparent,
                        )
                        .border(
                            width = 2.dp,
                            color = Color.DarkGray,
                            shape = RoundedCornerShape(20.dp)
                        )
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    color = if (selectedTab == index) Color.White else Color.Black,
                    fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal
                )
            }
        }

        val filteredFilms = filmsWithPosters?.filter { filmPair ->
            filmPair.first.professionKey == professionTabs.getOrNull(selectedTab)
        }

        LazyColumn(
            modifier = Modifier
                .padding(top = 15.dp)
        ) {
            filteredFilms?.let { films ->
                if (films.isNotEmpty()) {
                    items(films) { filmPair ->
                        Log.d("TTTfilmPair", "$filmPair")
                        val film = filmPair.first
                        val filmDetails = filmPair.second

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    navController.navigate("detail/${film.filmId}")
                                }
                                .padding(vertical = 8.dp)
                        ) {
                            filmDetails?.posterUrl?.let { posterUrl ->
                                Column(
                                    modifier = Modifier
                                        .padding(start = 10.dp)
                                ) {
                                    AsyncImage(
                                        model = posterUrl,
                                        contentDescription = "poster",
                                        modifier = Modifier
                                            .size(180.dp, 250.dp)
                                            .fillMaxWidth()
                                            .padding(4.dp),
                                        contentScale = ContentScale.Crop
                                    )

                                    Text(
                                        modifier = Modifier.padding(2.dp),
                                        text = film.nameRu ?: "Нет названия",
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold
                                    )

                                    val genreText = filmDetails.genres?.let { genres ->
                                        if (genres.isNotEmpty()) genres[0].genre else "Нет жанра"
                                    } ?: "Нет жанра"

                                    Text(
                                        modifier = Modifier.padding(2.dp),
                                        text = "${filmDetails.year ?: "Нет года"} $genreText",
                                        fontSize = 14.sp,
                                        color = Color.Gray,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                if (film.rating != null) {
                                    Text(
                                        modifier = Modifier
                                            .padding(top = 10.dp, start = 20.dp)
                                            .background(Color.White, CircleShape),
                                        text = " ${film.rating ?: "Нет рейтинга"} ",
                                        color = Color.Black,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
