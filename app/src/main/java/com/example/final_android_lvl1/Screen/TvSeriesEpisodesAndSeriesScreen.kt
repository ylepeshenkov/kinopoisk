package com.example.final_android_lvl1.Screen

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.final_android_lvl1.entity.SearchByKinopoiskId
import com.example.final_android_lvl1.entity.SearchTvSeriesSeasons

@Composable
fun TvSeriesEpisodesAndSeriesScreen(
    kinopoiskId: Int?,
    viewModel: MainViewModel,
    onClick: () -> Unit,
    navController: NavController
) {

    var seasonsAndSeries by remember { mutableStateOf<SearchTvSeriesSeasons?>(null) }
    var selectedTab by remember { mutableStateOf(0) }
    var searchByKinopoiskId by remember { mutableStateOf<SearchByKinopoiskId?>(null) }


    LaunchedEffect(Unit) {
        if (kinopoiskId != null) {
            seasonsAndSeries = viewModel.getSearchTvSeriesAmdSeasons(kinopoiskId)
            searchByKinopoiskId = viewModel.getByKinopoiskId(kinopoiskId)
        }
    }
    val seasons = seasonsAndSeries?.items?.distinctBy { it.number } ?: emptyList()
    Log.d("TTTSeasons", "$seasons")

    val nameSerial = searchByKinopoiskId?.nameRu


    Scaffold(
        bottomBar = {
            BottomTabBar(navController)
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 15.dp)
                .padding(paddingValues)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                AsyncImage(
                    modifier = Modifier
                        .clickable { navController.popBackStack() }
                        .size(height = 20.dp, width = 30.dp)
                        .padding(start = 10.dp),
                    model = R.drawable.baseline_arrow_back_ios_24,
                    contentScale = ContentScale.Crop,
                    contentDescription = "back"
                )

                Text(
                    text = "$nameSerial",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    modifier = Modifier
                        .weight(1f)
                        .wrapContentWidth(Alignment.CenterHorizontally)
                )
            }

            Row {
                Text(
                    text = "Сезон",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {

                    items(seasons.size) { index ->
                        val season = seasons[index]

                        Text(
                            text = "${season.number}",
                            modifier = Modifier
                                .clickable { selectedTab = index }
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
            }

            val selectedSeason = seasons.getOrNull(selectedTab)
            val episodes = selectedSeason?.episodes ?: emptyList()

            LazyColumn(
                modifier = Modifier
                    .padding(top = 15.dp)
            ) {
                items(episodes) { episode ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onClick()
                            }
                            .padding(vertical = 8.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(start = 10.dp)
                        ) {
                            Text(
                                text = "${episode.episodeNumber} сезон : ${episode.nameRu ?: "Нет информации"}",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = "Дата выхода: ${episode.releaseDate ?: "Нет даты"}",
                                fontSize = 14.sp,
                                color = Color.Gray
                            )

                            Text(
                                text = episode.synopsis ?: "Нет информации",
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
}