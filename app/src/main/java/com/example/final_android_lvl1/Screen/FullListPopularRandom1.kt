package com.example.final_android_lvl1.Screen

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.paging.compose.collectAsLazyPagingItems
import coil3.compose.AsyncImage
import com.example.final_android_lvl1.MainViewModel
import com.example.final_android_lvl1.R

@Composable
fun FullListPopularRandom1(
    nameGenre: String,
    nameCountry: String,
    country: Int,
    genre: Int,
    viewModel: MainViewModel,
    navController: NavController,
) {

    val customTitleLineBreak = LineBreak(
        strategy = LineBreak.Strategy.HighQuality,
        strictness = LineBreak.Strictness.Strict,
        wordBreak = LineBreak.WordBreak.Phrase
    )

    val pagingItems = viewModel.getPopularPager(country, genre).collectAsLazyPagingItems()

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
                contentDescription = "poster"
            )

            Log.d("TTTtitles", "$nameGenre $nameCountry")

            if (nameCountry != null) {
                Text(
                    text = "${nameGenre?.replaceFirstChar { char -> char.uppercase() }} ${nameCountry.replaceFirstChar { char -> char.uppercase() }}",
                    fontSize = 20.sp,
                    fontWeight = Bold,
                    modifier = Modifier
                        .weight(1f)
                        .weight(1f)
                        .wrapContentWidth(Alignment.CenterHorizontally)
                )
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .padding(horizontal = 8.dp)

            ) {
                items(
                    count = pagingItems.itemCount,
                    key = { index -> "${pagingItems[index]?.kinopoiskId ?: ""}-$index" }
                ) { index ->
                    val item = pagingItems[index]
                    if (item != null) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    navController.navigate("detail/${item.kinopoiskId}")
                                    Log.d("TTTid", "${item.kinopoiskId}")
                                }
                                .padding(vertical = 8.dp)
                        )
                        {
                            Box(
                                modifier = Modifier
                                    .size(width = 160.dp, height = 230.dp)
                            )
                            {
                                AsyncImage(
                                    modifier = Modifier
                                        .size(160.dp, 220.dp)
                                        .padding(start = 10.dp),
                                    model = item.posterUrl,
                                    contentScale = ContentScale.Crop,
                                    contentDescription = "poster"
                                )
                                Text(
                                    modifier = Modifier
                                        .padding(top = 10.dp, end = 10.dp)
                                        .background(Color.Blue, CircleShape)
                                        .align(Alignment.TopEnd),
                                    text = "  ${item.ratingImdb.toString() ?: ""}  ",
                                    maxLines = 1,
                                    color = Color.White,
                                    overflow = TextOverflow.Ellipsis,
                                    style = TextStyle.Default.copy(
                                        lineBreak = customTitleLineBreak
                                    )
                                )
                            }
                            Column {
                                Text(
                                    modifier = Modifier
                                        .padding(4.dp),
                                    text = item.nameRu ?: "Unknown",
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    style = TextStyle.Default.copy(
                                        lineBreak = customTitleLineBreak
                                    )
                                )

                                if (!item.genres.isNullOrEmpty()) {
                                    item.genres[0].genre?.let { genre ->
                                        Text(
                                            modifier = Modifier
                                                .padding(4.dp),
                                            text = genre,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            style = TextStyle.Default.copy(
                                                lineBreak = customTitleLineBreak
                                            )
                                        )
                                    }
                                } else {
                                    Text(
                                        modifier = Modifier
                                            .padding(4.dp),
                                        text = "Нет жанра",
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        style = TextStyle.Default.copy(
                                            lineBreak = customTitleLineBreak
                                        )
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