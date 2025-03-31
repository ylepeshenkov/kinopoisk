package com.example.final_android_lvl1.Screen


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Slider
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material.SliderDefaults
import androidx.compose.material.RangeSlider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp


//держится на material, на material3 поменялся дизайн слайдера
@OptIn(ExperimentalMaterialApi::class)
@Composable
fun DualThumbSlider(
    range: ClosedFloatingPointRange<Float>,
    onRangeChange: (ClosedFloatingPointRange<Float>) -> Unit,
    modifier: Modifier = Modifier,
) {
    var sliderPositions by remember { mutableStateOf(range) }
    val valueRange = 0f..10f

    Column(modifier = modifier) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Рейтинг",
                    fontSize = 18.sp
                )
                Text(
                    text = "любой",
                    fontSize = 18.sp,
                    color = Color.Gray
                )
            }
        }


        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            RangeSlider(
                value = sliderPositions,
                onValueChange = { newRange ->
                    sliderPositions = newRange
                },
                onValueChangeFinished = {
                    onRangeChange(sliderPositions)
                },
                valueRange = valueRange,
                steps = 9,
                modifier = Modifier.fillMaxWidth(),
                colors = SliderDefaults.colors(
                    thumbColor = Color.White,
                    activeTrackColor = Color.Blue,
                    inactiveTrackColor = Color.LightGray
                )
            )

            val configuration = LocalConfiguration.current
            val screenWidth = configuration.screenWidthDp.dp - 32.dp

            Text(
                text = sliderPositions.start.toInt().toString(),
                color = Color.Black,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .offset(
                        x = (sliderPositions.start / 10f * screenWidth.value).dp - 8.dp,
                        y = 25.dp
                    )
            )

            Text(
                text = sliderPositions.endInclusive.toInt().toString(),
                color = Color.Black,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .offset(
                        x = (sliderPositions.endInclusive / 10f * screenWidth.value).dp - 8.dp,
                        y = 25.dp
                    )
            )
        }
    }
}
