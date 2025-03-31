package com.example.final_android_lvl1.Screen

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Divider
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.final_android_lvl1.R
import com.example.final_android_lvl1.entity.Countrys
import com.example.final_android_lvl1.entity.Genres

@Composable
fun GenreDialog(
    genres: List<Genres>?,
    onDismiss: () -> Unit,
    onGenreSelected: (Genres) -> Unit,
    navController: NavController
) {

    var searchQuery by remember { mutableStateOf("") }

    val filteredGenres = remember(searchQuery, genres) {
        genres?.filter { genre ->
            searchQuery.isEmpty() ||
                    genre.genre?.contains(searchQuery, ignoreCase = true) == true
            }
            ?.sortedBy { it.genre ?: "" }
            ?: emptyList()
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colors.background
        ) {
            Column(
                modifier = Modifier
                    .padding( start = 20.dp, end = 20.dp)
                    .fillMaxSize(),

                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    AsyncImage(
                        modifier = Modifier
                            .clickable {
                                navController.navigate("searchSettings")
                            }
                            .size(height = 20.dp, width = 30.dp)
                            .padding(start = 10.dp),
                        model = R.drawable.baseline_arrow_back_ios_24,
                        contentScale = ContentScale.Crop,
                        contentDescription = "poster"
                    )

                    Text(
                        text = "Жанр",
                        modifier = Modifier
                            .align(Alignment.Center)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.LightGray, shape = RoundedCornerShape(24.dp))
                        .padding(top = 8.dp, bottom = 8.dp, start = 16.dp, end = 16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp)
                    ) {

                        AsyncImage(
                            modifier = Modifier
                                .padding(end = 10.dp)
                                .size(24.dp),

                            model = R.drawable.baseline_search_24_gray,
                            contentScale = ContentScale.Fit,
                            contentDescription = "search"
                        )

                        BasicTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            modifier = Modifier
                                .weight(1f)
                                .background(Color.Transparent),
                            singleLine = true,
                            decorationBox = { innerTextField ->
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp)
                                ) {
                                    if (searchQuery.isEmpty()) {
                                        Text(
                                            text = "Введите жанр",
                                            color = Color.Gray,
                                            fontSize = 18.sp
                                        )
                                    }
                                    innerTextField()
                                }
                            }
                        )

                        Log.d("TTTSelectedCountry", "$filteredGenres")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Divider()
                Spacer(modifier = Modifier.height(8.dp))

                LazyColumn(
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    items(filteredGenres.size) { index ->
                        val genre = filteredGenres[index]
                        Text(
                            text = genre.genre ?: "",
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onGenreSelected(genre) }
                                .padding(vertical = 12.dp, horizontal = 8.dp)
                        )
                        Divider()
                    }
                }
            }
        }
    }
}
