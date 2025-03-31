package com.example.final_android_lvl1.Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.final_android_lvl1.R


@Composable
fun BottomTabBar(navController: NavController) {

    val navBackStackEntry by navController.currentBackStackEntryAsState()

    val currentRoute = navBackStackEntry?.destination?.route

    val tabItems = listOf(
        TabItem(
            icon = R.drawable.baseline_home_filled_24,
            route = "main"
        ),
        TabItem(
            icon = R.drawable.baseline_search_24,
            route = "search"
        ),
        TabItem(
            icon = R.drawable.outline_person_24,
            route = "profile"
        )
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(65.dp)
            .shadow(elevation = 16.dp, shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(65.dp)
                .background(Color.White)
                .padding(horizontal = 90.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            tabItems.forEach { tab ->
                val isSelected = currentRoute == tab.route

                Image(
                    modifier = Modifier
                        .size(30.dp)
                        .clickable {
                            if (currentRoute != tab.route) {
                                navController.navigate(tab.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                    painter = painterResource(id = tab.icon),
                    contentDescription = tab.route,
                    colorFilter = if (isSelected) {
                        ColorFilter.tint(Color.Blue)
                    } else {
                        ColorFilter.tint(Color.Gray)
                    }
                )
            }
        }
    }
}

data class TabItem(
    val icon: Int,
    val route: String,
)


/*
@Composable
fun BottomTabBar(navController: NavController) {

    var selectedTab by remember { mutableStateOf(0) }

    val tabIcons = listOf(
        R.drawable.baseline_home_filled_24,
        R.drawable.baseline_search_24,
        R.drawable.outline_person_24
    )

    val destinations = listOf(
        "main",
        "search",
        "profile"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(65.dp)
            .shadow(elevation = 16.dp, shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(65.dp)
                .background(Color.White)
                .padding(horizontal = 90.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            tabIcons.forEachIndexed { index, icon ->
                val isSelected = selectedTab == index

                Image(
                    modifier = Modifier
                        .size(30.dp)
                        .clickable {
                            selectedTab = index
                            navController.navigate(destinations[index])
                        },
                    painter = painterResource(id = icon),
                    contentDescription = "Tab ${index + 1}",
                    colorFilter = if (isSelected) {
                        ColorFilter.tint(Color.Blue)
                    } else {
                        ColorFilter.tint(Color.Gray)
                    }
                )
            }
        }
    }
}*/
