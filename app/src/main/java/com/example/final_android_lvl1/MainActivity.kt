package com.example.final_android_lvl1


import CollectionDetailScreen
import ProfileScreen
import ShowFilms
import ShowFilmsHistory
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import coil3.compose.AsyncImage
import com.example.final_android_lvl1.Screen.ActorFilmographyWithTabs
import com.example.final_android_lvl1.Screen.ActorPage
import com.example.final_android_lvl1.Screen.ActorsPage
import com.example.final_android_lvl1.Screen.BottomTabBar
import com.example.final_android_lvl1.Screen.DetailScreen
import com.example.final_android_lvl1.Screen.FilmGalleryWithTabs
import com.example.final_android_lvl1.Screen.FullListPopular
import com.example.final_android_lvl1.Screen.FullListPopularRandom1
import com.example.final_android_lvl1.Screen.FullListPopularRandom2
import com.example.final_android_lvl1.Screen.FullListPremiers
import com.example.final_android_lvl1.Screen.FullListTVSeries
import com.example.final_android_lvl1.Screen.FullListTop250

import com.example.final_android_lvl1.Screen.SearchScreen
import com.example.final_android_lvl1.Screen.SearchSettingsScreen
import com.example.final_android_lvl1.Screen.TvSeriesEpisodesAndSeriesScreen
import com.example.final_android_lvl1.database.AppDatabase
import com.example.final_android_lvl1.entity.ApiStatus
import com.example.final_android_lvl1.entity.GenresCountriesList
import com.example.final_android_lvl1.entity.Popular
import com.example.final_android_lvl1.entity.Premiers
import com.example.final_android_lvl1.entity.Top250
import com.example.final_android_lvl1.entity.WelcomePage
import java.time.LocalDate
import kotlin.random.Random


class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()
    private val profileViewModel: ProfileViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val navController = rememberNavController()
            val repositoryDb = RepositoryDb(AppDatabase.getDatabase(application))


            val isFirstLaunch = rememberIsFirstLaunch()



            NavHost(
                navController = navController,
                startDestination = if (isFirstLaunch) "welcome" else "main"
            ) {
                // Start Screen
                composable("start") {
                    StartScreen(navController, viewModel)
                }

                // Main Screen
                composable("main") {
                    MainScreen(navController, viewModel, profileViewModel)
                }

                composable("welcome") {
                    WelcomeScreen(
                        onSkipClicked = { navController.navigate("main") },
                        onGetStarted = { navController.navigate("main") })
                }

                //страница поиска
                composable("search") {
                    SearchScreen(viewModel, navController)
                }

                //настройки поиска
                composable("searchSettings") {
                    SearchSettingsScreen(viewModel, navController)

                }

                // Детальная информация по фильму
                composable(
                    "detail/{kinopoiskId}",
                    arguments = listOf(navArgument("kinopoiskId") { type = NavType.IntType })
                ) { backStackEntry ->
                    DetailScreen(
                        kinopoiskId = backStackEntry.arguments?.getInt("kinopoiskId"),
                        viewModel,
                        profileViewModel,
                        repositoryDb,
                        onClick = {
                            navController.popBackStack()
                        },
                        navController
                    )
                }

                // фото постер, со съемок и т.п.
                composable(
                    "gallery/{kinopoiskId}",
                    arguments = listOf(navArgument("kinopoiskId") { type = NavType.IntType })
                ) { backStackEntry ->
                    FilmGalleryWithTabs(
                        kinopoiskId = backStackEntry.arguments?.getInt("kinopoiskId"),
                        viewModel,
                        onClick = {
                            navController.popBackStack()
                        },
                        navController
                    )
                }

                // Страница со списком актеров
                composable(
                    "actorsPage/{kinopoiskId}",
                    arguments = listOf(navArgument("kinopoiskId") { type = NavType.IntType })
                ) { backStackEntry ->
                    ActorsPage(
                        kinopoiskId = backStackEntry.arguments?.getInt("kinopoiskId"),
                        viewModel,
                        onClick = {
                            navController.popBackStack()
                        },
                        navController
                    )
                }

                // Страница актера с фильмами
                composable(
                    "pageAboutActor/{staffId}",
                    arguments = listOf(navArgument("staffId") { type = NavType.IntType })
                ) { backStackEntry ->
                    ActorPage(
                        acterId = backStackEntry.arguments?.getInt("staffId"),
                        viewModel,
                        onClick = {
                            navController.popBackStack()
                        },
                        navController
                    )
                }
                //
                composable(route = "popularTop")
                {
                    FullListPopular(
                        viewModel = viewModel,
                        navController = navController
                    )
                }

                composable(route = "Top250")
                {
                    FullListTop250(
                        viewModel = viewModel,
                        navController = navController
                    )
                }


                composable(
                    route = "popularRandom1/{nameGenre}/{nameCountry}/{country}/{genre}",
                    arguments = listOf(
                        navArgument("nameGenre") { type = NavType.StringType },
                        navArgument("nameCountry") { type = NavType.StringType },
                        navArgument("country") { type = NavType.IntType },
                        navArgument("genre") { type = NavType.IntType })
                ) { navBackStackEntry ->
                    val nameGenre = navBackStackEntry.arguments?.getString("nameGenre") ?: ""
                    val nameCountry = navBackStackEntry.arguments?.getString("nameCountry") ?: ""
                    val country = navBackStackEntry.arguments?.getInt("country") ?: 0
                    val genre = navBackStackEntry.arguments?.getInt("genre") ?: 0

                    FullListPopularRandom1(
                        nameGenre = nameGenre,
                        nameCountry = nameCountry,
                        country = country,
                        genre = genre,
                        viewModel = viewModel,
                        navController = navController
                    )
                }

                composable(
                    route = "popularRandom2/{country}/{genre}",
                    arguments = listOf(
                        navArgument("country") { type = NavType.IntType },
                        navArgument("genre") { type = NavType.IntType })
                ) { navBackStackEntry ->
                    val country = navBackStackEntry.arguments?.getInt("country") ?: 0
                    val genre = navBackStackEntry.arguments?.getInt("genre") ?: 0

                    FullListPopularRandom2(
                        country = country,
                        genre = genre,
                        viewModel = viewModel,
                        navController = navController
                    )
                }

                composable(
                    route = "fullList/{year}/{month}",
                    arguments = listOf(
                        navArgument("year") { type = NavType.IntType },
                        navArgument("month") { type = NavType.StringType }
                    )
                ) { navBackStackEntry ->
                    val year = navBackStackEntry.arguments?.getInt("year") ?: 0
                    val month = navBackStackEntry.arguments?.getString("month") ?: ""

                    FullListPremiers(
                        year = year,
                        month = month,
                        viewModel = viewModel,
                        navController = navController
                    )
                }

                composable(route = "TvSeries")
                {
                    FullListTVSeries(
                        viewModel = viewModel,
                        navController = navController
                    )
                }

                composable(route = "profile")
                {
                    ProfileScreen(
                        viewModel, profileViewModel, navController, repositoryDb
                    )
                }

                composable(route = "showWatchedList")
                {
                    ShowFilms(repositoryDb, navController, MainViewModel())
                }

                composable(route = "showListHistory")
                {
                    ShowFilmsHistory(repositoryDb, navController, MainViewModel())
                }


                //список фильмов в коллекции
                composable(
                    "collectiondetailscreen/{collectionId}",
                    arguments = listOf(navArgument("collectionId") { type = NavType.LongType })
                ) { backStackEntry ->
                    backStackEntry.arguments?.getLong("collectionId")?.let {
                        CollectionDetailScreen(
                            collectionId = it,
                            profileViewModel,
                            viewModel,
                            navController
                        )
                    }
                }


                // TvSeriesEpisodesAndSeriesScreen
                composable(
                    "tvSeriesEpisodesAndSeries/{kinopoiskId}",
                    arguments = listOf(navArgument("kinopoiskId") { type = NavType.IntType })
                ) { backStackEntry ->
                    TvSeriesEpisodesAndSeriesScreen(
                        kinopoiskId = backStackEntry.arguments?.getInt("kinopoiskId"),
                        viewModel,
                        onClick = {
                            navController.popBackStack()
                        },
                        navController
                    )
                }

                // Actor Page Filmography
                composable(
                    "actorFilmography/{staffId}",
                    arguments = listOf(navArgument("staffId") { type = NavType.IntType })
                ) { backStackEntry ->
                    ActorFilmographyWithTabs(
                        acterId = backStackEntry.arguments?.getInt("staffId"),
                        viewModel,
                        onClick = {
                            navController.popBackStack()
                        },
                        navController
                    )
                }
            }
        }
    }


    @Composable
    fun rememberIsFirstLaunch(): Boolean {
        val context = LocalContext.current
        var isFirstLaunch by remember { mutableStateOf(true) }

        LaunchedEffect(Unit) {
            val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
            isFirstLaunch = prefs.getBoolean("is_first_launch", true)
            if (isFirstLaunch) {
                prefs.edit().putBoolean("is_first_launch", false).apply()
            }
        }

        return isFirstLaunch
    }


    @Composable
    fun StartScreen(navController: NavController, viewModel: MainViewModel) {

        var showDialog by remember { mutableStateOf(!isOnline(this@MainActivity)) }
        var isConnected by remember { mutableStateOf(isOnline(this)) }
        val apiStatus by viewModel.apiState.collectAsState()
        Log.d("TTTMainScreen1", "${apiStatus}")

        LaunchedEffect(Unit) {
            viewModel.checkApiStatus()
        }

        //viewModel.repeatGetData()
        Log.d("TTTMainScreen3", "${apiStatus}")

        if (showDialog) {
            ShowConnectionErrorDialog(viewModel, onDismiss = {
                isConnected = isOnline(this@MainActivity)
                showDialog = !isConnected
            })
        } else {
            Log.d("TTTMainScreen4", "${apiStatus}")
            when (apiStatus) {
                ApiStatus.IDLE -> Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                )
                { CircularProgressIndicator() }

                ApiStatus.LOADING -> Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                )
                { CircularProgressIndicator() }

                ApiStatus.SUCCESS -> LaunchedEffect(apiStatus) {
                    navController.navigate("main") {
                        //   popUpTo("start") { inclusive = true } // Remove StartScreen from back stack
                    }
                }

                ApiStatus.ERROR -> ShowApiErrorDialog(viewModel, apiStatus) { }
            }
        }
    }

    @Composable
    fun gcList(): GenresCountriesList? {
        var gcList by remember { mutableStateOf<GenresCountriesList?>(null) }
        LaunchedEffect(Unit) {
            gcList = viewModel.getGenresAndCountries()
        }
        return gcList
    }


    @Composable
    fun MainScreen(
        navController: NavController,
        viewModel: MainViewModel,
        profileViewModel: ProfileViewModel,
    ) {

        var isFirstStartApp by rememberSaveable { mutableStateOf(true) }

        // Генерация случайных значений один раз
        val (randomCountriesSize1, randomGenresSize1, randomCountriesSize2, randomGenresSize2) = remember {
            if (isFirstStartApp) {
                val newCountriesSize1 = Random.nextInt(1, 21)
                val newGenresSize1 = Random.nextInt(1, 21)
                val newCountriesSize2 = Random.nextInt(1, 21)
                val newGenresSize2 = Random.nextInt(1, 21)
                isFirstStartApp = false
                listOf(newCountriesSize1, newGenresSize1, newCountriesSize2, newGenresSize2)
            } else {
                listOf(1, 1, 2, 2)
            }
        }

        // текущий месяц и дата для премьер
        val currentDate = LocalDate.now()
        val currentYear = currentDate.year
        val currentMonth = currentDate.month.toString().lowercase()

        //перенос строки в тексте с ..
        val customTitleLineBreak = LineBreak(
            strategy = LineBreak.Strategy.HighQuality,
            strictness = LineBreak.Strictness.Strict,
            wordBreak = LineBreak.WordBreak.Phrase
        )

        val scrollState = rememberScrollState()

        var premiers by remember { mutableStateOf<Premiers?>(null) }
        var popularTop by remember { mutableStateOf<Top250?>(null) }
        var popular by remember { mutableStateOf<Popular?>(null) }
        var randomPopular1 by remember { mutableStateOf<Popular?>(null) }
        var randomPopular2 by remember { mutableStateOf<Popular?>(null) }
        var top250 by remember { mutableStateOf<Top250?>(null) }
        var tvSeries by remember { mutableStateOf<Popular?>(null) }

        LaunchedEffect(Unit) {
            premiers = viewModel.getPremiers(currentYear, currentMonth, 1)
            popularTop = viewModel.getPopularTop()
            randomPopular1 = viewModel.getPopular(randomCountriesSize1, randomGenresSize1, 1)
            randomPopular2 = viewModel.getPopular(randomCountriesSize2, randomGenresSize2, 1)
            top250 = viewModel.getTop250(1)
            tvSeries = viewModel.getTvSeries(1)
            Log.d("TTTrandomPopular1", randomPopular1.toString())
            Log.d("TTTtvSeries", tvSeries.toString())
            Log.d("TTTTop250", top250.toString())
            Log.d("TTTpopularTop", popularTop.toString())
        }

        Scaffold(
            bottomBar = {
                BottomTabBar(navController)
            }
        ) { paddingValues ->

            Column(
                modifier = Modifier
                    .verticalScroll(scrollState)
                    .padding(paddingValues)
                    .padding(start = 8.dp)
                    .background(Color.White)
            )
            {
                Row(
                    modifier = Modifier
                ) {
                    Text(
                        text = "Skillcinema",
                        fontSize = 20.sp,
                        fontWeight = Bold,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween

                ) {
                    Text(
                        text = "Премьеры",
                        fontSize = 20.sp,
                        fontWeight = Bold,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        modifier = Modifier
                            .padding(4.dp)
                            .clickable {
                                navController.navigate("fullList/$currentYear/$currentMonth")
                            },
                        text = "Все",
                        fontSize = 12.sp
                    )
                }

                LazyRow(
                    modifier = Modifier
                        .padding(top = 4.dp)
                        .fillMaxWidth()
                        .size(270.dp)
                ) {
                    premiers?.items?.let { items ->
                        val first20Items = items.take(20)
                        items(first20Items) {
                            Column(
                                modifier = Modifier
                                    .width(140.dp)
                                    .clickable {
                                        navController.navigate("detail/${it.kinopoiskId}")
                                        Log.d("TTTid", "${it.kinopoiskId}")
                                    }
                            )
                            {
                                Box {
                                    AsyncImage(
                                        modifier = Modifier
                                            .size(200.dp)
                                            .padding(4.dp),
                                        model = it.posterUrl,
                                        contentScale = ContentScale.Crop,
                                        contentDescription = "poster"
                                    )
                                    if (it.ratingKinopoisk != null) {
                                        Text(
                                            modifier = Modifier
                                                .padding(top = 10.dp, end = 10.dp)
                                                .background(Color.Blue, CircleShape)
                                                .align(Alignment.TopEnd),
                                            text = "  ${it.ratingKinopoisk ?: ""}  ",
                                            maxLines = 1,
                                            color = Color.White,
                                            overflow = TextOverflow.Ellipsis,
                                            style = TextStyle.Default.copy(
                                                lineBreak = customTitleLineBreak
                                            )
                                        )
                                    }
                                }
                                Column {
                                    Text(
                                        modifier = Modifier
                                            .padding(4.dp),
                                        text = it.nameRu ?: "Unknown",
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        style = TextStyle.Default.copy(
                                            lineBreak = customTitleLineBreak
                                        )
                                    )

                                    it.genres?.get(0)?.genre?.let { it1 ->
                                        Text(
                                            modifier = Modifier
                                                .padding(4.dp),
                                            text = it1,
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
                        item {
                            Box(
                                modifier = Modifier
                                    .width(140.dp)
                                    .clickable {
                                        navController.navigate("fullList/$currentYear/$currentMonth")
                                    }
                                    .padding(8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(
                                    modifier = Modifier
                                        .align(Alignment.Center)
                                ) {
                                    AsyncImage(
                                        modifier = Modifier
                                            .size(200.dp),
                                        model = R.drawable.all_list_arrow2,
                                        contentScale = ContentScale.Fit,
                                        contentDescription = "poster"
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Log.d("TTTGenre777Size13", randomCountriesSize1.toString())
                Log.d("TTTCountry777Size13", randomGenresSize1.toString())
                Log.d("TTTGenre777Size113", randomCountriesSize2.toString())
                Log.d("TTTCountry777Size113", randomGenresSize2.toString())

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween

                ) {
                    Text(
                        text = "Популярное",
                        fontSize = 20.sp,
                        fontWeight = Bold,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        modifier = Modifier
                            .padding(4.dp)
                            .clickable {
                                navController.navigate("popularTop")
                            },
                        text = "Все",
                        fontSize = 12.sp
                    )
                }
                LazyRow(
                    modifier = Modifier
                        .padding(top = 4.dp, bottom = 8.dp)
                        .fillMaxWidth()
                    //  .size(270.dp)
                ) {
                    popularTop?.items?.let { items ->
                        // val first20Items = items.take(20)
                        items(items) {
                            Column(
                                modifier = Modifier
                                    .width(140.dp)
                                    .clickable {
                                        navController.navigate("detail/${it.kinopoiskId}")
                                        Log.d("TTTid", "${it.kinopoiskId}")
                                    }
                            )
                            {
                                Box {
                                    AsyncImage(
                                        modifier = Modifier
                                            .size(200.dp)
                                            .padding(4.dp),
                                        model = it.posterUrl,
                                        contentScale = ContentScale.Crop,
                                        contentDescription = "poster"
                                    )
                                    if (it.ratingKinopoisk != null) {
                                        Text(
                                            modifier = Modifier
                                                .padding(top = 10.dp, end = 10.dp)
                                                .background(Color.Blue, CircleShape)
                                                .align(Alignment.TopEnd),
                                            text = "  ${it.ratingKinopoisk ?: ""}  ",
                                            maxLines = 1,
                                            color = Color.White,
                                            overflow = TextOverflow.Ellipsis,
                                            style = TextStyle.Default.copy(
                                                lineBreak = customTitleLineBreak
                                            )
                                        )
                                    }
                                }
                                Column {
                                    Text(
                                        modifier = Modifier
                                            .padding(4.dp),
                                        text = it.nameRu ?: "Unknown",
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        style = TextStyle.Default.copy(
                                            lineBreak = customTitleLineBreak
                                        )
                                    )

                                    it.genres[0].genre?.let { it1 ->
                                        Text(
                                            modifier = Modifier
                                                .padding(4.dp),
                                            text = it1,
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
                        item {
                            Box(
                                modifier = Modifier
                                    .width(140.dp)
                                    .clickable {
                                        navController.navigate("popularTop")
                                    }
                                    .padding(8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(
                                    modifier = Modifier
                                        .align(Alignment.Center)
                                ) {
                                    AsyncImage(
                                        modifier = Modifier
                                            .size(200.dp),
                                        model = R.drawable.all_list_arrow2,
                                        contentScale = ContentScale.Fit,
                                        contentDescription = "poster"
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                val nameGenre = randomPopular1?.items?.firstOrNull()?.genres?.firstOrNull()?.genre
                    ?: "Загрузка жанра ..."
                val nameCountry =
                    randomPopular1?.items?.firstOrNull()?.countries?.firstOrNull()?.country
                        ?: "Загрузка страны ..."

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween

                ) {

                    Log.d("TTTtitles", "$nameGenre $nameCountry")

                    Text(
                        text = "${nameGenre?.replaceFirstChar { char -> char.uppercase() }} ${nameCountry.replaceFirstChar { char -> char.uppercase() }}",
                        fontSize = 20.sp,
                        fontWeight = Bold,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        modifier = Modifier
                            .padding(4.dp)
                            .clickable {
                                navController.navigate("popularRandom1/$nameGenre/$nameCountry/$randomCountriesSize1/$randomGenresSize1")
                            },
                        text = "Все",
                        fontSize = 12.sp
                    )
                }

                LazyRow(
                    modifier = Modifier
                        .padding(top = 4.dp, bottom = 8.dp)
                        .fillMaxWidth()
                ) {
                    Log.d("TTT99999999", randomCountriesSize1.toString())
                    Log.d("TTT99999999", randomGenresSize1.toString())
                    Log.d("TTT99999999", randomCountriesSize2.toString())
                    Log.d("TTT99999999", randomGenresSize2.toString())
                    Log.d("TTTрэндомлист1", "$randomPopular1")
                    randomPopular1?.items?.let { items ->
                        items(items) {
                            Column(
                                modifier = Modifier
                                    .width(140.dp)
                                    .clickable {
                                        navController.navigate("detail/${it.kinopoiskId}")
                                        Log.d("TTTid", "${it.kinopoiskId}")
                                    }
                            ) {
                                Box {
                                    AsyncImage(
                                        modifier = Modifier
                                            .size(200.dp)
                                            .padding(4.dp),
                                        model = it.posterUrl,
                                        contentScale = ContentScale.Crop,
                                        contentDescription = "poster"
                                    )
                                    if (it.ratingImdb != null) {
                                        Text(
                                            modifier = Modifier
                                                .padding(top = 10.dp, end = 10.dp)
                                                .background(Color.Blue, CircleShape)
                                                .align(Alignment.TopEnd),
                                            text = "  ${it.ratingImdb.toString() ?: ""}  ",
                                            maxLines = 1,
                                            color = Color.White,
                                            overflow = TextOverflow.Ellipsis,
                                            style = TextStyle.Default.copy(
                                                lineBreak = customTitleLineBreak
                                            )
                                        )
                                    }
                                }
                                Column {
                                    Text(
                                        modifier = Modifier
                                            .padding(4.dp),
                                        text = it.nameRu ?: "Нет имени",
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        style = TextStyle.Default.copy(
                                            lineBreak = customTitleLineBreak
                                        )
                                    )

                                    it.genres[0].genre?.let { it1 ->
                                        Text(
                                            modifier = Modifier
                                                .padding(4.dp),
                                            text = it1,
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

                    item {
                        Box(
                            modifier = Modifier
                                .width(140.dp)
                                .clickable {
                                    navController.navigate("popularRandom1/$nameGenre/$nameCountry/$randomCountriesSize1/$randomGenresSize1")
                                }
                                .padding(8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                modifier = Modifier
                                    .align(Alignment.Center)
                            ) {
                                AsyncImage(
                                    modifier = Modifier
                                        .size(200.dp),
                                    model = R.drawable.all_list_arrow2,
                                    contentScale = ContentScale.Fit,
                                    contentDescription = "poster"
                                )
                            }
                        }
                    }
                }


                Spacer(modifier = Modifier.height(4.dp))

                val nameGenre2 = randomPopular2?.items?.firstOrNull()?.genres?.firstOrNull()?.genre
                    ?: "Нет жанра"
                val nameCountry2 =
                    randomPopular2?.items?.firstOrNull()?.countries?.firstOrNull()?.country
                        ?: "Нет страны"

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween

                ) {

                    Log.d("TTTtitles", "$nameGenre $nameCountry")

                    Text(
                        text = "${nameGenre2.replaceFirstChar { char -> char.uppercase() }} ${nameCountry2.replaceFirstChar { char -> char.uppercase() }}",
                        fontSize = 20.sp,
                        fontWeight = Bold,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        modifier = Modifier
                            .padding(4.dp)
                            .clickable {
                                navController.navigate("popularRandom1/$nameGenre2/$nameCountry2/$randomCountriesSize2/$randomGenresSize2")
                            },
                        text = "Все",
                        fontSize = 12.sp
                    )
                }

                LazyRow(
                    modifier = Modifier
                        .padding(top = 4.dp, bottom = 8.dp)
                        .fillMaxWidth()
                    //  .size(270.dp)
                ) {
                    Log.d("TTT88888888", randomCountriesSize1.toString())
                    Log.d("TTT88888888", randomGenresSize1.toString())
                    Log.d("TTT88888888", randomCountriesSize2.toString())
                    Log.d("TTT88888888", randomGenresSize2.toString())


                    randomPopular2?.items?.let { items ->
                        items(items) {
                            Column(
                                modifier = Modifier
                                    .width(140.dp)
                                    .clickable {
                                        navController.navigate("detail/${it.kinopoiskId}")
                                        Log.d("TTTid", "${it.kinopoiskId}")
                                    }
                            )
                            {
                                Box {
                                    AsyncImage(
                                        modifier = Modifier
                                            .size(200.dp)
                                            .padding(4.dp),
                                        model = it.posterUrl,
                                        contentScale = ContentScale.Crop,
                                        contentDescription = "poster"
                                    )
                                    if (it.ratingImdb != null) {
                                        Text(
                                            modifier = Modifier
                                                .padding(top = 10.dp, end = 10.dp)
                                                .background(Color.Blue, CircleShape)
                                                .align(Alignment.TopEnd),
                                            text = "  ${it.ratingImdb.toString() ?: ""}  ",
                                            maxLines = 1,
                                            color = Color.White,
                                            overflow = TextOverflow.Ellipsis,
                                            style = TextStyle.Default.copy(
                                                lineBreak = customTitleLineBreak
                                            )
                                        )
                                    }
                                }
                                Column {
                                    Text(
                                        modifier = Modifier
                                            .padding(4.dp),
                                        text = it.nameRu ?: "Нет имени",
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        style = TextStyle.Default.copy(
                                            lineBreak = customTitleLineBreak
                                        )
                                    )

                                    it.genres[0].genre?.let { it1 ->
                                        Text(
                                            modifier = Modifier
                                                .padding(4.dp),
                                            text = it1,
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

                    item {
                        Box(
                            modifier = Modifier
                                .width(140.dp)
                                .clickable {
                                    navController.navigate("popularRandom1/$nameGenre2/$nameCountry2/$randomCountriesSize2/$randomGenresSize2")
                                }
                                .padding(8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                modifier = Modifier
                                    .align(Alignment.Center)
                            ) {
                                AsyncImage(
                                    modifier = Modifier
                                        .size(200.dp),
                                    model = R.drawable.all_list_arrow2,
                                    contentScale = ContentScale.Fit,
                                    contentDescription = "poster"
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween

                ) {
                    Text(
                        text = "Топ-250",
                        fontSize = 20.sp,
                        fontWeight = Bold,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        modifier = Modifier
                            .padding(4.dp)
                            .clickable {
                                navController.navigate("Top250")
                            },
                        text = "Все",
                        fontSize = 12.sp
                    )
                }
                LazyRow(
                    modifier = Modifier
                        .padding(top = 8.dp)
                        .fillMaxWidth()
                    //  .size(270.dp)
                ) {
                    top250?.items?.let { items ->
                        items(items) {
                            Column(
                                modifier = Modifier
                                    .width(140.dp)
                                    .clickable {
                                        navController.navigate("detail/${it.kinopoiskId}")
                                        Log.d("TTTid", "${it.kinopoiskId}")
                                    }
                            )
                            {
                                Box {
                                    AsyncImage(
                                        modifier = Modifier
                                            .size(200.dp)
                                            .padding(4.dp),
                                        model = it.posterUrl,
                                        contentScale = ContentScale.Crop,
                                        contentDescription = "poster"
                                    )
                                    Text(
                                        modifier = Modifier
                                            .padding(top = 10.dp, end = 10.dp)
                                            .background(Color.Blue, CircleShape)
                                            .align(Alignment.TopEnd),
                                        text = "  ${it.ratingKinopoisk.toString() ?: ""}  ",
                                        maxLines = 1,
                                        color = Color.White,
                                        overflow = TextOverflow.Ellipsis,
                                        style = TextStyle.Default.copy(
                                            lineBreak = customTitleLineBreak
                                        )
                                    )
                                }
                                Column {
                                    it.nameRu?.let { it1 ->
                                        Text(
                                            modifier = Modifier
                                                .padding(4.dp),
                                            text = it1,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            style = TextStyle.Default.copy(
                                                lineBreak = customTitleLineBreak
                                            )
                                        )
                                    }

                                    it.genres[0].genre?.let { it1 ->
                                        Text(
                                            modifier = Modifier
                                                .padding(4.dp),
                                            text = it1,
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

                    item {
                        Box(
                            modifier = Modifier
                                .width(140.dp)
                                .clickable {
                                    navController.navigate("Top250")
                                }
                                .padding(8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                modifier = Modifier
                                    .align(Alignment.Center)
                            ) {
                                AsyncImage(
                                    modifier = Modifier
                                        .size(200.dp),
                                    model = R.drawable.all_list_arrow2,
                                    contentScale = ContentScale.Fit,
                                    contentDescription = "poster"
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween

                ) {
                    Text(
                        text = "Сериалы",
                        fontSize = 20.sp,
                        fontWeight = Bold,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        modifier = Modifier
                            .padding(4.dp)
                            .clickable {
                                navController.navigate("TvSeries")
                            },
                        text = "Все",
                        fontSize = 12.sp
                    )
                }
                LazyRow(
                    modifier = Modifier
                        .padding(top = 4.dp)
                        .fillMaxWidth()
                    //  .size(270.dp)
                ) {
                    tvSeries?.items?.let { items ->
                        items(items) {
                            Column(
                                modifier = Modifier
                                    .width(140.dp)
                                    .clickable {
                                        navController.navigate("detail/${it.kinopoiskId}")
                                        Log.d("TTTid", "${it.kinopoiskId}")
                                    }
                            )
                            {
                                Box {
                                    AsyncImage(
                                        modifier = Modifier
                                            .size(200.dp)
                                            .padding(4.dp),
                                        model = it.posterUrl,
                                        contentScale = ContentScale.Crop,
                                        contentDescription = "poster"
                                    )
                                    if (it.ratingKinopoisk != null) {
                                        Text(
                                            modifier = Modifier
                                                .padding(top = 10.dp, end = 10.dp)
                                                .background(Color.Blue, CircleShape)
                                                .align(Alignment.TopEnd),
                                            text = "  ${it.ratingKinopoisk.toString() ?: ""}  ",
                                            maxLines = 1,
                                            color = Color.White,
                                            overflow = TextOverflow.Ellipsis,
                                            style = TextStyle.Default.copy(
                                                lineBreak = customTitleLineBreak
                                            )
                                        )
                                    }
                                }
                                Column {
                                    it.nameRu?.let { it1 ->
                                        Text(
                                            modifier = Modifier
                                                .padding(4.dp),
                                            text = it1,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            style = TextStyle.Default.copy(
                                                lineBreak = customTitleLineBreak
                                            )
                                        )
                                    }

                                    it.genres[0].genre?.let { it1 ->
                                        Text(
                                            modifier = Modifier
                                                .padding(4.dp),
                                            text = it1,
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
                    item {
                        Box(
                            modifier = Modifier
                                .width(140.dp)
                                .clickable {
                                    navController.navigate("TvSeries")
                                }
                                .padding(8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                modifier = Modifier
                                    .align(Alignment.Center)
                            ) {
                                AsyncImage(
                                    modifier = Modifier
                                        .size(200.dp),
                                    model = R.drawable.all_list_arrow2,
                                    contentScale = ContentScale.Fit,
                                    contentDescription = "poster"
                                )
                            }
                        }
                    }
                }
            }
        }
    }


    @Composable
    fun loading(viewModel: MainViewModel) {
        CircularProgressIndicator()
    }

    @Composable
    fun WelcomeScreen(
        onSkipClicked: () -> Unit,
        onGetStarted: () -> Unit,
    ) {
        val configuration = LocalConfiguration.current
        val isPortrait = configuration.screenHeightDp > configuration.screenWidthDp

        val pages = listOf(
            WelcomePage(R.drawable.wfh_41, "Узнавай\no премьерах"),
            WelcomePage(R.drawable.wfh_42, "Создавай\nколлекции"),
            WelcomePage(R.drawable.wfh_43, "Делись\nс друзьями")
        )

        val pagerState = rememberPagerState(pageCount = { pages.size })

        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Skillcinema",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = "Пропустить",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.clickable { onSkipClicked() }
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Pager
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.weight(1f)
                ) { page ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        AsyncImage(
                            model = pages[page].image,
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = if (isPortrait) 300.dp else 200.dp),
                            contentScale = ContentScale.Fit
                        )

                        Spacer(modifier = Modifier.height(32.dp))

                        Text(
                            text = pages[page].description,
                            style = MaterialTheme.typography.displaySmall,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                // Page indicators
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    repeat(pagerState.pageCount) { index ->
                        val size = if (pagerState.currentPage == index) 12.dp else 8.dp
                        Box(
                            modifier = Modifier
                                .size(size)
                                .clip(CircleShape)
                                .background(if (pagerState.currentPage == index) MaterialTheme.colorScheme.primary else Color.Gray)
                                .padding(4.dp)
                        )
                        if (index < pagerState.pageCount - 1) Spacer(modifier = Modifier.width(8.dp))
                    }
                }

                // Get Started button (only on last page)
                if (pagerState.currentPage == pages.lastIndex) {
                    Button(
                        onClick = onGetStarted,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp)
                    ) {
                        Text("Начать")
                    }
                }
            }
        }
    }


    private fun onClick() {
        Log.d("TTT", "Clickedddddd2")

    }

    //check connection
    private fun isOnline(context: Context): Boolean {
        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

        // For 29 api or above
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            val capabilities =
                connectivityManager.getNetworkCapabilities(connectivityManager.activeNetwork)
                    ?: return false
            return when {
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> true
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> true
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> true
                else -> false
            }
        }
        // For below 29 api
        else {
            @Suppress("DEPRECATION")
            if (connectivityManager.activeNetworkInfo != null && connectivityManager.activeNetworkInfo!!.isConnectedOrConnecting) {
                return true
            }
        }
        return false
    }

    //error with http-api request
    @Composable
    fun ShowApiErrorDialog(viewModel: MainViewModel, apiStatus: ApiStatus, onDismiss: () -> Unit) {
        //val apiStatus by remember { mutableStateOf(apiStatus) }
        var showDialog by remember { mutableStateOf(apiStatus) }

        AlertDialog(
            onDismissRequest = { onDismiss() },
            title = { Text(text = "Connection with API not working") },
            text = { Text(text = "No data in API") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.checkApiStatus()
                    if (showDialog == ApiStatus.SUCCESS) {
                        Log.d("TTTalertinapi", "жму жму")
                        // viewModel.repeatGetData()
                        onDismiss()
                    } else {
                        Toast.makeText(
                            this@MainActivity,
                            "Pls check API working!",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }) {
                    Text(text = "Retry")
                    BackHandler {
                        (this@MainActivity).finish()
                    }
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        (this@MainActivity).finish()
                    }
                ) {
                    Text(text = "Cancel")
                }
            }
        )
    }

    //error window no internet connection
    @Composable
    fun ShowConnectionErrorDialog(viewModel: MainViewModel, onDismiss: () -> Unit) {
        val isConnected by remember { mutableStateOf(isOnline(this)) }
        var showDialog by remember { mutableStateOf(!isConnected) }

        AlertDialog(
            onDismissRequest = { onDismiss() },
            title = { Text(text = "Connection Error") },
            text = { Text(text = "No internet connection. Please check your connection.") },
            confirmButton = {
                TextButton(onClick = {
                    if (isOnline(this)) {
                        Log.d("TTTalert", "жму жму")
                        //viewModel.repeatGetData()
                        showDialog = false
                        onDismiss()
                    } else {
                        Toast.makeText(
                            this@MainActivity,
                            "Pls check connection!",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }) {
                    Text(text = "Retry")
                    BackHandler {
                        (this@MainActivity).finish()
                    }
                    Log.d("TTTshow", "$showDialog")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                        (this@MainActivity).finish()
                    }
                ) {
                    Text(text = "Cancel")
                    Log.d("TTTshow", "$showDialog")
                }
            }
        )
    }
}