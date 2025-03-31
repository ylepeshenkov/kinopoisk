package com.example.final_android_lvl1.Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.MaterialTheme
import androidx.compose.material3.Icon
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.SliderColors
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.times
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.final_android_lvl1.MainViewModel
import com.example.final_android_lvl1.R
import com.example.final_android_lvl1.entity.Countrys
import com.example.final_android_lvl1.entity.Genres
import com.example.final_android_lvl1.entity.GenresCountriesList
import kotlin.math.roundToInt


@Composable
fun SearchSettingsScreen(
    viewModel: MainViewModel,
    navController: NavController,
) {

    var gcList by remember { mutableStateOf<GenresCountriesList?>(null) }


    var showCountryDialog by remember { mutableStateOf(false) }
    var showGenreDialog by remember { mutableStateOf(false) }
    var showYearDialog by remember { mutableStateOf(false) }


    LaunchedEffect(Unit) {
        gcList = viewModel.getGenresAndCountries()
    }

    Column(
        modifier = Modifier
            .padding(top = 36.dp, start = 20.dp, end = 20.dp)
            .fillMaxSize(),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            AsyncImage(modifier = Modifier
                .clickable {
                    navController.popBackStack()
                }
                .size(height = 20.dp, width = 30.dp)
                .padding(start = 10.dp),
                model = R.drawable.baseline_arrow_back_ios_24,
                contentScale = ContentScale.Crop,
                contentDescription = "back")

            Text(
                text = "Настройки поиска",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                style = TextStyle(
                    fontFamily = FontFamily.Default,
                    fontWeight = FontWeight.Normal,
                    fontSize = 16.sp
                ),
                modifier = Modifier
                    .weight(1f)
                    .wrapContentWidth(Alignment.CenterHorizontally)
            )
        }

        Text(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Start)
                .padding(start = 16.dp, top = 32.dp, bottom = 8.dp),
            text = "Показывать",
            color = Color.Gray,
            fontSize = 18.sp
        )


        ContentTypeSegmentedButton(selectedIndex = viewModel.selectedContentType.value,
            onSelectionChanged = { viewModel.selectedContentType.value = it })

        FilterRow(label = "Страна",
            value = viewModel.selectedCountry.value?.country ?: gcList?.countries?.get(33)?.country
            ?: "",
            onClick = { showCountryDialog = true })

        Divider()

        FilterRow(label = "Жанр",
            value = viewModel.selectedGenre.value?.genre ?: gcList?.genres?.get(0)?.genre ?: "",
            onClick = { showGenreDialog = true })

        Divider()

        FilterRow(label = "Год",
            value = "C ${viewModel.yearRange.value.first} до ${viewModel.yearRange.value.second}",
            onClick = { showYearDialog = true })

        Divider()

        DualThumbSlider(range = viewModel.ratingRange.value,
            onRangeChange = { viewModel.ratingRange.value = it })

        Divider()

        Text(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Start)
                .padding(start = 16.dp, top = 32.dp, bottom = 8.dp),
            text = "Сортировать",
            color = Color.Gray,
            fontSize = 18.sp
        )

        SortSegmentedButton(selectedIndex = viewModel.sortOption.value,
            onSelectionChanged = { viewModel.sortOption.value = it })

        Divider()

        WatchedToggle(isToggled = viewModel.watchedStatus.value,
            onToggle = { viewModel.watchedStatus.value = it })


        if (showYearDialog) {
            YearRangeDialog(
                onDismiss = { showYearDialog = false },
                onYearsSelected = { range -> viewModel.yearRange.value = range },
                navController = navController
            )
        }

        if (showCountryDialog) {
            CountryDialog(
                countries = gcList?.countries ?: emptyList(),
                onDismiss = { showCountryDialog = false },
                onCountrySelected = { country ->
                    viewModel.selectedCountry.value = country
                    showCountryDialog = false
                },
                navController = navController
            )
        }

        if (showGenreDialog) {
            GenreDialog(
                genres = gcList?.genres ?: emptyList(),
                onDismiss = { showGenreDialog = false },
                onGenreSelected = { genre ->
                    viewModel.selectedGenre.value = genre
                    showGenreDialog = false
                },
                navController = navController
            )
        }
    }
}


@Composable
fun WatchedToggle(
    isToggled: Boolean,
    onToggle: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(modifier = modifier
        .fillMaxWidth()
        .clickable { onToggle(!isToggled) }
        .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Icon(
            painter = painterResource(
                id = if (isToggled) R.drawable.outline_eye_24
                else R.drawable.outline_eye_with_line_24
            ),
            contentDescription = if (isToggled) "Смотрел" else "Не смотрел",
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            modifier = Modifier.padding(start = 16.dp),
            text = if (isToggled) "Просмотрен" else "Не просмотрен",
            fontSize = 18.sp
        )
    }

    Divider()
}

@Composable
fun SortSegmentedButton(
    selectedIndex: Int,
    onSelectionChanged: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val sortOptions = listOf("Дата", "Популярность", "Рейтинг")

    SingleChoiceSegmentedButtonRow(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp)
    ) {
        sortOptions.forEachIndexed { index, label ->
            SegmentedButton(shape = SegmentedButtonDefaults.itemShape(
                index = index, count = sortOptions.size
            ),
                onClick = { onSelectionChanged(index) },
                selected = index == selectedIndex,
                modifier = Modifier.weight(1f),
                label = { Text(label) })
        }
    }
}

@Composable
fun FilterRow(
    label: String,
    value: String,
    onClick: () -> Unit,
) {
    Box(modifier = Modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(16.dp)
        ) {
            Text(text = label, fontSize = 18.sp)
            Text(text = value, fontSize = 18.sp, color = Color.Gray)
        }
    }
}


@Composable
fun ContentTypeSegmentedButton(
    selectedIndex: Int,
    onSelectionChanged: (Int) -> Unit,
) {
    val options = listOf("Все", "Фильмы", "Сериалы")

    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
        options.forEachIndexed { index, label ->
            SegmentedButton(shape = SegmentedButtonDefaults.itemShape(
                index = index, count = options.size
            ),
                modifier = Modifier.weight(1f),
                onClick = { onSelectionChanged(index) },
                selected = index == selectedIndex,
                label = { Text(label) })
        }
    }
}
