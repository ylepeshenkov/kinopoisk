package com.example.final_android_lvl1.Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedButton
import androidx.compose.material.Surface
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton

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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.final_android_lvl1.R

@Composable
fun YearRangeDialog(
    onDismiss: () -> Unit,
    onYearsSelected: (Pair<Int, Int>) -> Unit,
    navController: NavController
) {
    // State for the decade ranges (12-year spans)
    var leftDecade by remember { mutableStateOf(2000..2011) }
    var rightDecade by remember { mutableStateOf(2012..2023) }

    // Selected years
    var selectedStartYear by remember { mutableStateOf(2005) }
    var selectedEndYear by remember { mutableStateOf(2015) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false
        )
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            shape = RoundedCornerShape(8.dp),

        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .systemBarsPadding(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Row(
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
                        contentDescription = "back")

                    Text(
                        text = "Период",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        modifier = Modifier
                            .weight(1f)
                            .wrapContentWidth(Alignment.CenterHorizontally)
                    )
                }

                Column(
                    modifier = Modifier,

                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    Text(
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.Start)
                            .padding(start = 16.dp, top = 16.dp),
                        text = "Искать в период с",
                        color = Color.Gray,
                        fontSize = 16.sp
                    )


                    Box(
                        modifier = Modifier
                            .border(
                                width = 1.dp,
                                color = Color.Black.copy(alpha = 0.5f),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(8.dp)
                            .align(Alignment.CenterHorizontally)
                    ) {
                        DecadeSelector(
                            title = "",
                            decadeRange = leftDecade,
                            selectedYear = selectedStartYear,
                            onYearSelected = { selectedStartYear = it },
                            onDecadeChanged = { leftDecade = it }
                        )
                    }

                    Text(
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.Start)
                            .padding(start = 16.dp, top = 16.dp),
                        text = "Искать в период до",
                        color = Color.Gray,
                        fontSize = 16.sp
                    )


                    Box(
                        modifier = Modifier
                            .border(
                                width = 1.dp,
                                color = Color.Black.copy(alpha = 0.5f),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(8.dp)
                            .align(Alignment.CenterHorizontally)
                    ) {
                        DecadeSelector(
                            title = "",
                            decadeRange = rightDecade,
                            selectedYear = selectedEndYear,
                            onYearSelected = { selectedEndYear = it },
                            onDecadeChanged = { rightDecade = it }
                        )
                    }


                    Button(
                        onClick = {
                            val (start, end) = if (selectedStartYear > selectedEndYear) {
                                selectedEndYear to selectedStartYear
                            } else {
                                selectedStartYear to selectedEndYear
                            }
                            onYearsSelected(start to end)
                            onDismiss()
                        },
                        modifier = Modifier
                            .padding(top = 16.dp),
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        val (start, end) = if (selectedStartYear > selectedEndYear) {
                            selectedEndYear to selectedStartYear
                        } else {
                            selectedStartYear to selectedEndYear
                        }
                        Text("Выбрать ${start}-${end}")
                    }
                    }
                }
            }
        }
    }


@Composable
fun DecadeSelector(
    title: String,
    decadeRange: IntRange,
    selectedYear: Int,
    onYearSelected: (Int) -> Unit,
    onDecadeChanged: (IntRange) -> Unit
) {
    val years = remember(decadeRange) {
        decadeRange.toList().chunked(3) // Split into rows of 3 years
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.Start // Align content to start
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(bottom = 8.dp)
        ) {

            Text(
                text = "${decadeRange.first}-${decadeRange.last}",
                modifier = Modifier.weight(1f)
                    .padding(start = 32.dp)
            )

            IconButton(
                onClick = {
                    val newStart = decadeRange.first - 12
                    onDecadeChanged(newStart..(newStart + 11))
                },
                enabled = decadeRange.first > 1970
            ) {
                Icon(Icons.Default.ArrowBack, "Предыдущие 12 лет")
            }

            IconButton(
                onClick = {
                    val newStart = decadeRange.first + 12
                    onDecadeChanged(newStart..(newStart + 11))
                },
                enabled = decadeRange.last < 2023
            ) {
                Icon(Icons.Default.ArrowForward, "Следующие 12 лет")
            }
        }


        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colors.background.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(8.dp))
                .padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
        ) {
            years.forEach { rowYears ->
                Row(
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    rowYears.forEach { year ->
                        YearButton(
                            year = year,
                            isSelected = year == selectedYear,
                            onClick = { onYearSelected(year) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun YearButton(
    year: Int,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .padding(4.dp)
            .width(70.dp)
            .height(40.dp)
            .clickable { onClick() }
            .background(
                color = if (isSelected)
                    MaterialTheme.colors.primary.copy(alpha = 0.2f)
                else
                    Color.Transparent,
                shape = RoundedCornerShape(4.dp)
            )
            .border(
                width = if (isSelected) 1.dp else 0.dp,
                color = if (isSelected)
                    MaterialTheme.colors.primary
                else
                    Color.Transparent,
                shape = RoundedCornerShape(4.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = year.toString(),
            color = if (isSelected)
                MaterialTheme.colors.primary
            else
                MaterialTheme.colors.onSurface
        )
    }
}