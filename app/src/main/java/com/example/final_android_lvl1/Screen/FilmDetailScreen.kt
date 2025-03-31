package com.example.final_android_lvl1.Screen

import AddToCollectionDialog
import android.annotation.SuppressLint
import android.content.Intent
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import coil3.Image
import coil3.compose.AsyncImage
import com.example.final_android_lvl1.MainViewModel
import com.example.final_android_lvl1.ProfileViewModel
import com.example.final_android_lvl1.R
import com.example.final_android_lvl1.RepositoryDb
import com.example.final_android_lvl1.database.entity.HistoryItem
import com.example.final_android_lvl1.entity.ActersItem
import com.example.final_android_lvl1.entity.FilmImages
import com.example.final_android_lvl1.entity.SearchByKinopoiskId
import com.example.final_android_lvl1.entity.SearchTvSeriesSeasons
import com.example.final_android_lvl1.entity.SimilarsFilms

@SuppressLint("SuspiciousIndentation")
@Composable
fun DetailScreen(
    kinopoiskId: Int?,
    viewModel: MainViewModel,
    profileViewModel: ProfileViewModel,
    repositoryDb: RepositoryDb,
    onClick: () -> Unit,
    navController: NavController
) {
    Log.d("TTTDetailScreen1", "$kinopoiskId")

    val scrollState = rememberScrollState()

    val customTitleLineBreak = LineBreak(
        strategy = LineBreak.Strategy.HighQuality,
        strictness = LineBreak.Strictness.Strict,
        wordBreak = LineBreak.WordBreak.Phrase
    )

    var searchByKinopoiskId by remember { mutableStateOf<SearchByKinopoiskId?>(null) }
    var acters by remember { mutableStateOf<List<ActersItem>?>(null) }
    var filmImages by remember { mutableStateOf<FilmImages?>(null) }
    var similarsFilms by remember { mutableStateOf<SimilarsFilms?>(null) }
    var seasonsAndSeries by remember { mutableStateOf<SearchTvSeriesSeasons?>(null) }

    //flag
    val watchListFilm by repositoryDb.getWatchList().collectAsState(emptyList())
    val isInWatchList = kinopoiskId?.let { watchListFilm.contains(it) } ?: false

    //eye
    val watchedFilm by repositoryDb.getWatchedFilmsAll().collectAsState(emptyList())
    val isWatched = kinopoiskId?.let { watchedFilm.contains(it) } ?: false

    //heart - favorite
    val favoritesFilm by repositoryDb.getFavorites().collectAsState(emptyList())
    //getFilmsInCollection(-1L).collectAsState(emptyList())
    val isFavorites = kinopoiskId?.let { favoritesFilm.contains(it) } ?: false

    val collections by profileViewModel.collections.collectAsState(initial = emptyList())



    LaunchedEffect(Unit) {
        if (kinopoiskId != null) {
            searchByKinopoiskId = viewModel.getByKinopoiskId(kinopoiskId)
            Log.d("TTTDetailScreenActers111", "$acters")
            acters = viewModel.getActers(kinopoiskId)
            Log.d("TTTDetailScreenActers222", "$acters")
            Log.d("TTTDetailScreen2", "$searchByKinopoiskId")
            filmImages = viewModel.getFilmImages(kinopoiskId, "SHOOTING", 1)
            Log.d("TTTDetailScreenFilmImages", "$filmImages")
            similarsFilms = viewModel.getSimilarsFilms(kinopoiskId)
            Log.d("TTTDetailScreenSimilarsFilms", "$similarsFilms")
            seasonsAndSeries = viewModel.getSearchTvSeriesAmdSeasons(kinopoiskId)

        }
    }

    Log.d("TTTDetailScreen7", "$searchByKinopoiskId")


    Scaffold(
        bottomBar = {
            BottomTabBar(navController)
        }
    ) { paddingValues ->
    Card(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(scrollState)
    )
    {
        //добавляем в историю
        searchByKinopoiskId?.let { data ->
            if (kinopoiskId != null) {
                profileViewModel.addToHistory(
                    HistoryItem(
                        itemId = kinopoiskId,
                        type = if (data.type == "FILM") "FILM" else "TV_SERIES",
                        name = data.nameRu ?: data.nameOriginal ?: "",
                        posterUrl = data.posterUrlPreview
                    )
                )
            }
        }

        Box(
            //хз почему не работает
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = paddingValues.calculateBottomPadding())
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0x001B1B1B),
                            Color(0xFF1B1B1B)
                        ),
                        startY = 0f,
                        endY = Float.POSITIVE_INFINITY
                    )
                )
        ) {

            Box(
                modifier = Modifier
            ) {
                searchByKinopoiskId?.let { data ->
                    Log.d("TTTActorPageData", "${data}")

                    AsyncImage(
                        modifier = Modifier
                            .fillMaxSize(),
                        model = data.coverUrl ?: "Нет coverurl",
                        contentScale = ContentScale.Crop,
                        contentDescription = "poster"
                    )
                    AsyncImage(
                        modifier = Modifier
                            .padding(start = 20.dp, top = 30.dp)
                            .clickable {
                                navController.popBackStack()
                            }
                            .size(height = 20.dp, width = 30.dp),
                        //   .padding(start = 10.dp),
                        model = R.drawable.baseline_arrow_back_ios_24,
                        contentScale = ContentScale.Crop,
                        contentDescription = "back"
                    )




                    Column(modifier = Modifier.align(Alignment.BottomCenter)) {
                        Row(
                            modifier = Modifier.padding(4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                modifier = Modifier,
                                text = " ${data.ratingKinopoisk ?: "Нет рейтинга"}",
                                fontSize = 20.sp,
                                fontWeight = Bold,
                                textAlign = TextAlign.End,
                                color = Color.White
                            )
                            Text(
                                modifier = Modifier,
                                text = " ${data.nameRu ?: data.nameOriginal}",
                                fontSize = 20.sp,
                                textAlign = TextAlign.End,
                                color = Color.White
                            )
                        }

                        val inMinutes = data.filmLength
                        val hours = inMinutes?.div(60)
                        val minutes = inMinutes?.rem(60)
                        val formattedTime = if (hours != null && minutes != null) {
                            if (hours > 0) {
                                "$hours ч $minutes мин"
                            } else {
                                "$minutes мин"
                            }
                        } else {
                            ""
                        }

                        val ageLimit = data.ratingAgeLimits?.replace("age", "")

                        Text(
                            modifier = Modifier,
                            text = "${data.year}, ${data.genres?.getOrNull(0)?.genre ?: "нет жанра"} ${
                                data.genres?.getOrNull(
                                    1
                                )?.genre ?: "нет жанра"
                            }",
                            fontSize = 20.sp,
                            textAlign = TextAlign.End,
                            color = Color.White
                        )
                        Text(
                            modifier = Modifier,
                            text = "${data.countries?.get(0)?.country}, $formattedTime, $ageLimit+ ",
                            fontSize = 20.sp,
                            textAlign = TextAlign.End,
                            color = Color.White
                        )

                        Row (modifier = Modifier.padding(4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center){

                            AsyncImage(model = if (isFavorites) R.drawable.heart_favorite_24px_blue else R.drawable.heart_favorite_24px_gray, contentDescription = "любимыйфильм", modifier = Modifier
                                .size(48.dp)
                                .padding(8.dp)
                                .clickable {
                                    if (kinopoiskId != null) {
                                        if (isFavorites) {
                                            profileViewModel.removeFromFavorites(kinopoiskId)
                                          //  profileViewModel.deleteFilmFromCollection (-1L,kinopoiskId)
                                            Log.d("TTTTT", "add flag favorite heart $kinopoiskId")
                                        } else {
                                            profileViewModel.addToFavorites(kinopoiskId)
                                         //   profileViewModel.addFilmToCollection(-1L,kinopoiskId)
                                            Log.d("TTTTT", "delete from flag favorite heart $kinopoiskId")
                                        }
                                    }
                                })

                            AsyncImage(model = if (isInWatchList) R.drawable.flag_bookmark_24px_red else R.drawable.flag_bookmark_24px, contentDescription = "хочупосмотреть", modifier = Modifier
                                .size(48.dp)
                                .padding(8.dp)
                                .clickable {
                                    if (kinopoiskId != null) {
                                        if (isInWatchList) {
                                            profileViewModel.removeFromWatchlist(kinopoiskId)
                                            profileViewModel.deleteFilmFromCollection(-2L,kinopoiskId)
                                            Log.d("TTTTT", "removeFromWatchlist deleteFilmFromCollection(-2L) add flag favorite $kinopoiskId")
                                        } else {
                                            profileViewModel.addToWatchlist(kinopoiskId)
                                            profileViewModel.addFilmToCollection(-2L,kinopoiskId)
                                            Log.d("TTTTT", "delete from flag favorite $kinopoiskId")
                                        }
                                    }
                                })

                            AsyncImage(model = if (isWatched) R.drawable.outline_eye_24_blue else R.drawable.outline_eye_24_gray, contentDescription = "смотрел", modifier = Modifier
                                .size(48.dp)
                                .padding(8.dp)
                                .clickable {
                                    if (kinopoiskId != null) {
                                        if (isWatched) {
                                            profileViewModel.deleteFromWatched(kinopoiskId)
                                            Log.d("TTTTT", "add flag favorite $kinopoiskId")
                                        } else {
                                            profileViewModel.addToWatched(kinopoiskId)
                                            Log.d("TTTTT", "delete from flag favorite $kinopoiskId")
                                        }
                                    }
                                })

                            val context = LocalContext.current

                            AsyncImage(model = R.drawable.share_24px_gray, contentDescription = "поделиться", modifier = Modifier
                                .size(48.dp)
                                .padding(8.dp)
                                .clickable {
                                    if (data.imdbId != null) {
                                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                            type = "text/plain"
                                            putExtra(
                                                Intent.EXTRA_TEXT,
                                                "https://www.imdb.com/title/${data.imdbId}/"
                                            )
                                        }
                                        context.startActivity(Intent.createChooser(shareIntent, "Поделиться фильмом"))
                                    }
                                })
                            AsyncImage(model = R.drawable.three_points_24px_gray, contentDescription = "добавить в коллекцию", modifier = Modifier
                                .size(48.dp)
                                .padding(8.dp)
                                .clickable {
                                    if (kinopoiskId != null) {
                                        profileViewModel.showAddToCollectionDialog(kinopoiskId)
                                    }
                                })
                            if (profileViewModel.showAddToCollectionDialog && profileViewModel.selectedFilmIdForCollection == kinopoiskId) {
                                AddToCollectionDialog(
                                    collections = collections,
                                    onDismiss = { profileViewModel.hideAddToCollectionDialog() },
                                    onAddToCollection = { collectionId ->
                                        if (kinopoiskId != null) {
                                            profileViewModel.addFilmToCollection(
                                                collectionId = collectionId,
                                                filmId = kinopoiskId
                                            )
                                        }
                                    },
                                    filmName = data?.nameRu ?: ""
                                )
                            }
                        }
                    }
                }
            }
        }

        Box(
            modifier = Modifier
                .padding(10.dp)
        ) {
            Box(
            )
            {
                Column(
                    modifier = Modifier
                        .padding(10.dp)
                ) {
                    searchByKinopoiskId?.let { data ->
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = data.shortDescription ?: "Нет короткого описания",
                            fontSize = 18.sp,
                            color = Color.Black,
                            fontWeight = Bold,
                            style = TextStyle.Default.copy(
                                lineBreak = customTitleLineBreak
                            )
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = data.description ?: "Нет описания",
                            fontSize = 14.sp,
                            color = Color.Black,
                            style = TextStyle.Default.copy(
                                lineBreak = customTitleLineBreak
                            )
                        )

                        if (data.type == "TV_SERIES") {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    modifier = Modifier.padding(top = 16.dp),
                                    text = "Сезоны и серии",
                                    fontSize = 18.sp,
                                    fontWeight = Bold,
                                    color = Color.Black,
                                    style = TextStyle.Default.copy(
                                        lineBreak = customTitleLineBreak
                                    )
                                )
                                Text(
                                    modifier = Modifier
                                        .padding(top = 16.dp, end = 50.dp)
                                        .clickable {
                                            navController.navigate("tvSeriesEpisodesAndSeries/$kinopoiskId")
                                        }
                                    ,
                                    text = "Все",
                                    fontSize = 16.sp,
                                    fontWeight = Bold,
                                    color = Color.Blue,
                                    style = TextStyle.Default.copy(
                                        lineBreak = customTitleLineBreak
                                    )
                                )
                            }

                                (seasonsAndSeries?.items)?.forEach {
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Text(
                                        text = "${it.number} сезон ${it.episodes?.size} серий",
                                        fontSize = 18.sp,
                                        color = Color.Black,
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



                Column(
                    modifier = Modifier
                        .padding(start = 10.dp, top = 10.dp)
                )
                {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 4.dp, end = 50.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "В фильме снимались",
                            fontSize = 18.sp,
                            color = Color.Black,
                            fontWeight = Bold,
                            style = TextStyle.Default.copy(
                                lineBreak = customTitleLineBreak
                            )
                        )
                        Text(
                            text = "${acters?.size}  >",
                            fontSize = 18.sp,
                            color = Color.Blue,
                            fontWeight = Bold,
                            style = TextStyle.Default.copy(
                                lineBreak = customTitleLineBreak
                            ),
                            modifier = Modifier.clickable {
                                navController.navigate("actorsPage/$kinopoiskId")
                                Log.d("TTTtoacrorspage", "${acters}")
                            }
                        )
                    }
                }

                val rows = 4
                val itemsPerRow = (acters?.size ?: 0) / rows

                Column(
                    modifier = Modifier
                        .padding(start = 10.dp)
                ) {
                    LazyRow(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(itemsPerRow) { itemIndex ->
                            Column(
                            ) {
                                repeat(rows) { rowIndex ->
                                    val actorIndex = rowIndex * itemsPerRow + itemIndex
                                    val actor = acters?.getOrNull(actorIndex)
                                    actor?.let {
                                        Row(
                                            modifier = Modifier
                                                .size(width = 250.dp, height = 120.dp)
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
                                                    .size(width = 95.dp, height = 120.dp)
                                                    .padding(4.dp),
                                                model = actor.posterUrl,
                                                contentScale = ContentScale.Crop,
                                                contentDescription = "Acter photo"
                                            )
                                            Column(
                                                modifier = Modifier
                                                    .align(Alignment.CenterVertically)
                                            ) {
                                                Text(
                                                    text = "${actor.nameRu}",
                                                    fontSize = 16.sp,
                                                    color = Color.Black,
                                                    style = TextStyle.Default.copy(
                                                        lineBreak = customTitleLineBreak
                                                    )
                                                )
                                                Text(
                                                    text = actor.description ?: "Нет описания",
                                                    maxLines = 3,
                                                    fontSize = 14.sp,
                                                    color = Color.Black,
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


                Column(
                    modifier = Modifier
                        .padding(start = 10.dp, top = 16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 4.dp, end = 50.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,

                        ) {
                        Text(
                            text = "Галерея",
                            fontSize = 18.sp,
                            color = Color.Black,
                            fontWeight = Bold,
                            style = TextStyle.Default.copy(
                                lineBreak = customTitleLineBreak
                            )
                        )
                        Text(
                            text = "${filmImages?.items?.size}  >",
                            fontSize = 18.sp,
                            color = Color.Blue,
                            fontWeight = Bold,
                            style = TextStyle.Default.copy(
                                lineBreak = customTitleLineBreak
                            ),
                            modifier = Modifier.clickable {
                                navController.navigate("gallery/${kinopoiskId}")
                                Log.d("TTTid", "$kinopoiskId")
                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    LazyRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                    )
                    {
                        items(filmImages?.items?.take(20) ?: emptyList()) { item ->
                            Box(
                                modifier = Modifier
                                    .size(width = 200.dp, height = 100.dp)
                                    .clickable {
                                        navController.navigate("gallery/${kinopoiskId}")
                                        Log.d("TTTid", "$kinopoiskId")
                                    }
                            )
                            {
                                AsyncImage(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(4.dp),
                                    model = item.previewUrl,
                                    contentScale = ContentScale.Crop,
                                    contentDescription = "Gallery image",

                                    )
                            }
                        }
                    }
                }


                Column(
                    modifier = Modifier
                        .padding(start = 10.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 4.dp, end = 50.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            modifier = Modifier.padding(4.dp),
                            text = "Похожие фильмы",
                            fontSize = 18.sp,
                            color = Color.Black,
                            fontWeight = Bold,
                            style = TextStyle.Default.copy(
                                lineBreak = customTitleLineBreak
                            )
                        )
                        Text(
                            text = "${similarsFilms?.items?.size}  >",
                            fontSize = 18.sp,
                            color = Color.Blue,
                            fontWeight = Bold,
                            style = TextStyle.Default.copy(
                                lineBreak = customTitleLineBreak
                            ),
                            modifier = Modifier.clickable {
                                println("First text clicked!")
                            }
                        )
                    }

                    LazyRow(
                        modifier = Modifier
                            .padding(start = 4.dp)
                            .fillMaxWidth()
                            .size(270.dp)

                    ) {
                        similarsFilms?.items?.let { items ->
                            items(items) { similarFilm ->
                                var ratingForSimilar by remember {
                                    mutableStateOf<SearchByKinopoiskId?>(
                                        null
                                    )
                                }

                                LaunchedEffect(similarFilm.filmId) {
                                    if (similarFilm.filmId != null) {
                                        ratingForSimilar =
                                            viewModel.getByKinopoiskId(similarFilm.filmId!!)
                                    }
                                }

                                Column(
                                    modifier = Modifier
                                        .padding(start = 4.dp)
                                        .width(140.dp)
                                        .clickable {
                                            navController.navigate("detail/${similarFilm.filmId}")
                                            Log.d("TTTid", "$kinopoiskId")
                                        }
                                )
                                {
                                    Box {
                                        AsyncImage(
                                            modifier = Modifier
                                                .size(200.dp)
                                                .padding(4.dp),
                                            model = similarFilm.posterUrl,
                                            contentScale = ContentScale.Crop,
                                            contentDescription = "poster"
                                        )
                                        if (ratingForSimilar?.ratingKinopoisk != null){
                                        Text(
                                            modifier = Modifier
                                                .padding(top = 10.dp, end = 10.dp)
                                                .background(Color.Blue, CircleShape)
                                                .align(Alignment.TopEnd),
                                            text = "  ${ratingForSimilar?.ratingKinopoisk.toString() ?: ""}  ",
                                            maxLines = 1,
                                            color = Color.White,
                                            overflow = TextOverflow.Ellipsis,
                                            style = TextStyle.Default.copy(
                                                lineBreak = customTitleLineBreak
                                            )
                                        )

                                        Log.d("TTTsimilarRating", "${ratingForSimilar?.ratingImdb}")
                                        Log.d("TTTsimilarRating", "${similarFilm.filmId}")
                                    }
                                    }
                                    Column {
                                        Text(
                                            modifier = Modifier
                                                .padding(4.dp),
                                            text = similarFilm.nameRu ?: "",
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            style = TextStyle.Default.copy(
                                                lineBreak = customTitleLineBreak
                                            )
                                        )
                                        Text(
                                            modifier = Modifier
                                                .padding(4.dp),
                                            text = ratingForSimilar?.genres?.get(0)?.genre ?: "",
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
