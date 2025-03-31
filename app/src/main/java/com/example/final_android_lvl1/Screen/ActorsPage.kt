package com.example.final_android_lvl1.Screen

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.final_android_lvl1.MainViewModel
import com.example.final_android_lvl1.R
import com.example.final_android_lvl1.entity.ActersItem
import com.example.final_android_lvl1.entity.SearchByKinopoiskId

@Composable
fun ActorsPage(
    kinopoiskId: Int?,
    viewModel: MainViewModel,
    onClick: () -> Unit,
    navController: NavController,
) {

    var searchByKinopoiskId by remember { mutableStateOf<SearchByKinopoiskId?>(null) }
    var acters by remember { mutableStateOf<List<ActersItem>?>(null) }

    LaunchedEffect(Unit) {
        if (kinopoiskId != null) {
            searchByKinopoiskId = viewModel.getByKinopoiskId(kinopoiskId)
            Log.d("TTTDetailScreenActers111", "$acters")
            acters = viewModel.getActers(kinopoiskId)
            Log.d("TTTDetailScreenActers222", "$acters")
            Log.d("TTTDetailScreen2", "$searchByKinopoiskId")
        }
    }


    Column(
        modifier = Modifier
            .padding(start = 15.dp, top = 50.dp)
    )
    {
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
                contentDescription = "back")

            Text(
                text = "Список актеров",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                modifier = Modifier
                    .weight(1f)
                    .wrapContentWidth(Alignment.CenterHorizontally)
            )
        }

        val rows = 4
        val itemsPerRow = (acters?.size ?: 0) / rows

        Column(
            modifier = Modifier
                .padding(start = 10.dp)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxWidth()
            ) {
                items(itemsPerRow) { itemIndex ->
                    Column(
                        modifier = Modifier
                    ) {

                        repeat(rows) { rowIndex ->
                            val actorIndex = rowIndex * itemsPerRow + itemIndex
                            val actor = acters?.getOrNull(actorIndex)
                            actor?.let {
                                Row(
                                    modifier = Modifier
                                        .size(width = 400.dp, height = 210.dp)
                                        .fillMaxWidth()
                                        .clickable {
                                            actor.staffId?.let { staffId ->
                                                navController.navigate("pageAboutActor/$staffId")
                                                Log.d(
                                                    "TTTMainActers777",
                                                    "${actor.staffId} ${actor.nameEn}"
                                                )
                                            }
                                        }
                                ) {
                                    AsyncImage(
                                        modifier = Modifier
                                            .size(width = 200.dp, height = 180.dp)
                                            .padding(4.dp),
                                        model = actor.posterUrl,
                                        contentScale = ContentScale.Fit,
                                        contentDescription = "Acter photo"
                                    )
                                    Column(
                                        modifier = Modifier
                                            .align(Alignment.CenterVertically)
                                        // .background(Color.White)
                                    ) {
                                        Text(
                                            text = "${actor.nameRu}",
                                            fontSize = 16.sp,
                                            color = Color.Black,

                                            )
                                        Text(
                                            text = actor.professionText ?: "Нет информации о роли",
                                            maxLines = 3,
                                            fontSize = 14.sp,
                                            color = Color.Black,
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
}
