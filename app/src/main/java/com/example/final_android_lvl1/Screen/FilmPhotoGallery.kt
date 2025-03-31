package com.example.final_android_lvl1.Screen

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.final_android_lvl1.MainViewModel
import com.example.final_android_lvl1.R
import com.example.final_android_lvl1.entity.FilmImages

@Composable
fun FilmGalleryWithTabs(
    kinopoiskId: Int?,
    viewModel: MainViewModel,
    onClick: () -> Unit,
    navController: NavController
) {
    var selectedTab by remember { mutableStateOf(0) }
    var filmImages by remember { mutableStateOf<FilmImages?>(null) }


    val tabs = listOf(
        "Кадры" to "STILL",
        "Со съемок" to "SHOOTING",
        "Постеры" to "POSTER"
    )

    LaunchedEffect(selectedTab, kinopoiskId) {
        if (kinopoiskId != null) {
            filmImages = viewModel.getFilmImages(kinopoiskId, tabs[selectedTab].second, 1)
            Log.d("TTTFilmGallery", " ${tabs[selectedTab].second}: $filmImages")
        }
    }

    Scaffold(
        bottomBar = {
            BottomTabBar(navController)
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
        ) {
            Box(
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
                    contentDescription = "back"
                )

                Text(
                    text = "Галерея",
                    modifier = Modifier
                        .align(Alignment.Center)
                )
            }

            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
            ) {
                items(tabs.size) { index ->
                    val (title, _) = tabs[index]

                    Text(
                        text = title,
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

            filmImages?.items?.let { items ->
                LazyColumn(
                    modifier = Modifier
                        .padding(top = 10.dp)
                ) {
                    val groupedItems = items.chunked(3) { chunk ->
                        if (chunk.size == 3) {
                            listOf(chunk.take(2), listOf(chunk[2]))
                        } else {
                            listOf(chunk)
                        }
                    }.flatten()

                    items(groupedItems) { rowItems ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 1.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            for (item in rowItems) {
                                Box(
                                    modifier = Modifier
                                        .weight(if (rowItems.size == 2) 1f else 2f)
                                        .padding(4.dp)
                                ) {
                                    AsyncImage(
                                        modifier = Modifier
                                            .fillMaxWidth(),
                                        model = item.imageUrl,
                                        contentScale = ContentScale.Crop,
                                        contentDescription = "image"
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
