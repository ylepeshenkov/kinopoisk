package com.example.final_android_lvl1.Screen

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineBreak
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
fun ActorPage(
    acterId: Int?,
    viewModel: MainViewModel,
    onClick: () -> Unit,
    navController: NavController,
) {
    val scrollState = rememberScrollState()
    val customTitleLineBreak = LineBreak(
        strategy = LineBreak.Strategy.HighQuality,
        strictness = LineBreak.Strictness.Strict,
        wordBreak = LineBreak.WordBreak.Phrase
    )

    var acter by remember { mutableStateOf<Acter?>(null) }
    var filmsWithPosters by remember { mutableStateOf<List<Pair<Film, SearchByKinopoiskId?>>?>(null) }


    LaunchedEffect(acterId) {
        if (acterId != null) {
            acter = viewModel.getActer(acterId)
        }
    }

    LaunchedEffect(acter) {
        acter?.films?.let { films ->
            val filmsWithPostersList = mutableListOf<Pair<Film, SearchByKinopoiskId?>>()
            films.forEach { film ->
                val filmDetails = film.filmId?.let { viewModel.getByKinopoiskId(it) }
                filmsWithPostersList.add(Pair(film, filmDetails))
            }
            // сортировка по imdb
            filmsWithPosters = filmsWithPostersList.sortedByDescending { it.second?.ratingImdb }
        }
    }
    Scaffold(
        bottomBar = {
            BottomTabBar(navController)
        }
    ) { paddingValues ->
        Card(
            modifier = Modifier
                .padding(top = 50.dp, start = 10.dp)
              //  .padding(paddingValues)
              //  .background(Color.White)
                .fillMaxSize()
                .verticalScroll(scrollState)

        ) {
            Row(
                modifier = Modifier
                    .padding(start = 10.dp, top = 8.dp, bottom = 8.dp)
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
                    contentDescription = "back")
            }

            Row(
                modifier = Modifier
            ) {
                acter?.let { data ->
                    AsyncImage(
                        modifier = Modifier
                            .size(200.dp, 300.dp)
                            .padding(4.dp),
                        model = data.posterUrl ?: "Нет постера",
                        contentScale = ContentScale.Crop,
                        contentDescription = "фотоактера"
                    )
                    Column(
                        modifier = Modifier
                            .padding(start = 4.dp)
                    ) {
                        Text(
                            text = data.nameRu ?: "Нет имени",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        Text(
                            text = data.profession ?: "Нет информации",
                            fontSize = 16.sp,
                            color = Color.Black
                        )
                    }
                }
            }

            Text(
                modifier = Modifier.padding(top = 8.dp),
                text = "Лучшее",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            LazyRow(
                modifier = Modifier
                    .padding(top = 8.dp)
                    .fillMaxWidth()
                    .size(270.dp)
            ) {
                filmsWithPosters?.let { films ->
                    val top10Films = films.take(10)
                    items(top10Films) { (film, filmDetails) ->
                        filmDetails?.let { details ->
                            Column(
                                modifier = Modifier
                                    .width(140.dp)
                                    .clickable {
                                        navController.navigate("detail/${details.kinopoiskId}")
                                        Log.d("TTTactorpagefromcolumn", "$details.kinopoiskId")
                                    }
                            ) {
                                Box() {
                                    AsyncImage(
                                        modifier = Modifier
                                            .size(200.dp)
                                            .padding(4.dp),
                                        model = details.posterUrlPreview ?: "Нет постера",
                                        contentScale = ContentScale.Crop,
                                        contentDescription = "poster"
                                    )
                                    if (details.ratingImdb != null) {
                                        Text(
                                            modifier = Modifier
                                                .padding(top = 10.dp, end = 10.dp)
                                                .background(Color.Blue, CircleShape)
                                                .align(Alignment.TopEnd),
                                            text = "  ${details.ratingImdb.toString() ?: ""}  ",
                                            maxLines = 1,
                                            color = Color.White,
                                            overflow = TextOverflow.Ellipsis,
                                            style = TextStyle.Default.copy(
                                                lineBreak = customTitleLineBreak
                                            )
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = details.nameRu ?: "Нет имени",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                details.genres?.let { genres ->
                                    Text(
                                        text = genres.joinToString { it.genre ?: "Нет жанра" },
                                        fontSize = 14.sp,
                                        color = Color.Gray,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }


            Column(
                modifier = Modifier.padding(10.dp)
            ) {
                filmsWithPosters?.let { films ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    )
                    {
                        Text(
                            modifier = Modifier.weight(1f),
                            text = "Фильмография",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            modifier = Modifier.clickable {
                                navController.navigate("actorFilmography/$acterId")
                                Log.d("TTTfucking", "$acterId")
                            },
                            text = "К списку >",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Text(
                        text = "${films.size} фильма",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
