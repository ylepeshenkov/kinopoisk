package com.example.final_android_lvl1.Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.final_android_lvl1.MainViewModel
import com.example.final_android_lvl1.R
import com.example.final_android_lvl1.entity.PopularItem


@Composable
fun SearchScreen(
    viewModel: MainViewModel,
    navController: NavController,
) {
    val searchState by viewModel.searchState.collectAsState()
    val searchText by viewModel.searchText.collectAsState()

    Scaffold(
        bottomBar = { BottomTabBar(navController) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.baseline_arrow_back_ios_24),
                    contentDescription = "назад",
                    modifier = Modifier
                        .clickable { navController.popBackStack() }
                        .size(24.dp)
                )
                Text(
                    text = "Результаты поиска",
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )
            }

            // Search Bar
            SearchBar(
                modifier = Modifier.padding(16.dp),
                searchText = searchText,
                onSearchTextChange = { viewModel.updateSearchText(it) },
                onSearch = { viewModel.performSearch() },
                onSettingsClick = { navController.navigate("searchSettings") }
            )


            when (val state = searchState) {
                is MainViewModel.SearchState.Idle -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Введите текст в строку поиска")
                    }
                }

                is MainViewModel.SearchState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }

                is MainViewModel.SearchState.Error -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(state.message, color = Color.Red)
                            Button(onClick = { viewModel.performSearch() }) {
                                Text("Повторить поиск")
                            }
                        }
                    }
                }

                is MainViewModel.SearchState.Success -> {
                    if (state.data.items.isEmpty()) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Не найдено")
                        }
                    } else {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(1),
                            modifier = Modifier.padding(start = 16.dp, top = 8.dp)
                        ) {
                            items(state.data.items) { film ->
                                FilmItem(film = film, navController = navController)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FilmItem(
    film: PopularItem,
    navController: NavController,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clickable {
                film.kinopoiskId?.let { id ->
                    navController.navigate("detail/$id")
                }
            }
            .padding(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(width = 160.dp, height = 230.dp)
                .background(Color.LightGray)
        ) {
            film.posterUrl?.let { url ->
                AsyncImage(
                    model = url,
                    contentDescription = "фото",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            film.ratingKinopoisk?.let { rating ->
                Text(
                    text = " %.1f ".format(rating),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .background(Color.Blue, CircleShape)
                        .padding(8.dp),
                    color = Color.White
                )
            }
        }

        Text(
            text = film.nameRu ?: film.nameEn ?: "Нет имени",
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 4.dp)
        )

        Text(
            text = film.year?.toString() ?: "Нет года",
            color = Color.Gray,
            fontSize = 12.sp
        )

        Text(
            text = film.genres.joinToString { it.genre ?: "" },
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            fontSize = 12.sp
        )
    }
}

@Composable
fun SearchBar(
    searchText: String,
    onSearchTextChange: (String) -> Unit,
    onSearch: () -> Unit,
    onSettingsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.LightGray, shape = RoundedCornerShape(24.dp))
            .padding(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.baseline_search_24_gray),
                contentDescription = "Поиск",
                modifier = Modifier.size(24.dp)
            )

            BasicTextField(
                value = searchText,
                onValueChange = onSearchTextChange,
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 8.dp),
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(
                    onSearch = { onSearch() }
                ),
                decorationBox = { innerTextField ->
                    Box {
                        if (searchText.isEmpty()) {
                            Text("Фильмы, актеры, режиссеры", color = Color.Gray)
                        }
                        innerTextField()
                    }
                }
            )

            Icon(
                painter = painterResource(R.drawable.outline_discover_tune_24),
                contentDescription = "настройки выбора",
                modifier = Modifier
                    .size(24.dp)
                    .clickable(onClick = onSettingsClick)
            )
        }
    }
}
