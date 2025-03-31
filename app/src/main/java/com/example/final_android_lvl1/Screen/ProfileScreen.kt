
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.final_android_lvl1.MainViewModel
import com.example.final_android_lvl1.ProfileViewModel
import com.example.final_android_lvl1.R
import com.example.final_android_lvl1.RepositoryDb
import com.example.final_android_lvl1.Screen.BottomTabBar
import com.example.final_android_lvl1.database.entity.CustomCollection
import com.example.final_android_lvl1.entity.FilmItem
import com.example.final_android_lvl1.entity.SearchByKinopoiskId
import kotlinx.coroutines.runBlocking

@Composable
fun ProfileScreen(
    viewModel: MainViewModel,
    profileViewModel: ProfileViewModel,
    navController: NavController,
    repositoryDb: RepositoryDb
) {

    val scrollState = rememberScrollState()

    var showCreateCollectionDialog by remember { mutableStateOf(false) }
    var newCollectionName by remember { mutableStateOf("") }


    var editingCollectionId by remember { mutableStateOf<Long?>(null) }
    var editedCollectionName by remember { mutableStateOf("") }


    val allCollections by profileViewModel.collections.collectAsState(initial = emptyList())

    val favorites by profileViewModel.fetchFavorites().collectAsState(initial = emptyList())
    val watchlist by profileViewModel.getWatchList().collectAsState(initial = emptyList())

    val history by profileViewModel.history.collectAsState(initial = emptyList())


    //просмотренные
    val watchedFilmIds by repositoryDb.getWatchedFilmsAll()
        .collectAsState(initial = emptyList())

    //список для просмотра
    val watchedFilmList by repositoryDb.getWatchList()
        .collectAsState(initial = emptyList())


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
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 35.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            )
            {
                Text(
                    modifier = Modifier
                        .padding(16.dp),
                    text = "Просмотрено",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    modifier = Modifier.clickable {
                        navController.navigate("showWatchedList")
                    },
                    text = "${watchedFilmList.size} > ",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            LazyRow (modifier = Modifier.padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ){
                items(watchedFilmIds) { filmId ->
                    WatchedFilmItem(filmId = filmId, navController = navController, viewModel)
                }
                item {
                    Box(
                        modifier = Modifier
                            .width(140.dp)
                            .clickable {
                                profileViewModel.clearHistoryIWatched()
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
                                model = R.drawable.garbage,
                                contentScale = ContentScale.Fit,
                                contentDescription = "poster"
                            )

                            Text(
                                text = "Очистить" +
                                        "историю",
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }


            Text(
                modifier = Modifier.padding(16.dp),
                text = "Коллекции",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                modifier = Modifier
                    .padding(16.dp)
                    .clickable { showCreateCollectionDialog = true },
                text = "+ Создать свою коллекцию",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Row (modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                //2 постоянные
                //favorites
                CollectionItem(
                    modifier = Modifier.size(193.dp, 100.dp),
                    collection = CustomCollection(id = -1, name = "Любимые"),
                    filmCount = favorites.size,
                    onCollectionClick = { navController.navigate("collectiondetailscreen/-1") }
                )
               //flag
                CollectionItem(
                    modifier = Modifier.size(193.dp, 100.dp),
                    collection = CustomCollection(id = -2, name = "Хочу посмотреть"),
                    filmCount = watchlist.size,
                    onCollectionClick = { navController.navigate("collectiondetailscreen/-2") }
                )
            }

            Box(
               modifier = Modifier
                   .height(200.dp)
            ) {
               //созданные коллекции
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.padding(horizontal = 8.dp)
                ) {

                    items(allCollections) { collection ->
                        val filmCount by profileViewModel.getFilmCountForCollection(collection.id)
                            .collectAsState(initial = 0)

                        CollectionItem(
                            modifier = Modifier.size(170.dp, 100.dp),
                            collection = collection,
                            filmCount = filmCount,
                            onCollectionClick = {
                                navController.navigate("collectiondetailscreen/${collection.id}")
                            },
                            onEditClick = {
                                editingCollectionId = collection.id
                                editedCollectionName = collection.name
                            },
                            onDeleteClick = {
                                profileViewModel.deleteCollection(collection)
                            },
                            showActions = true
                        )
                    }
                }
            }

            if (showCreateCollectionDialog) {
                AlertDialog(
                    onDismissRequest = { showCreateCollectionDialog = false },
                    title = { Text("Новая коллекция") },
                    text = {
                        TextField(
                            value = newCollectionName,
                            onValueChange = { newCollectionName = it },
                            label = { Text("Название коллекции") }
                        )
                    },
                    confirmButton = {
                        Button(
                            onClick = {
                                if (newCollectionName.isNotBlank()) {
                                    profileViewModel.createCollection(newCollectionName)
                                    newCollectionName = ""
                                    showCreateCollectionDialog = false
                                }
                            },
                            enabled = newCollectionName.isNotBlank()
                        ) {
                            Text("Создать")
                        }
                    },
                    dismissButton = {
                        Button(
                            onClick = { showCreateCollectionDialog = false }) {
                            Text("Отмена")
                        }
                    }
                )
            }

            editingCollectionId?.let { collectionId ->
                AlertDialog(
                    onDismissRequest = { editingCollectionId = null },
                    title = { Text("Редактировать коллекцию") },
                    text = {
                        TextField(
                            value = editedCollectionName,
                            onValueChange = { editedCollectionName = it },
                            label = { Text("Название коллекции") }
                        )
                    },
                    confirmButton = {
                        Button(
                            onClick = {
                                if (editedCollectionName.isNotBlank()) {
                                    profileViewModel.updateCollectionName(
                                        collectionId,
                                        editedCollectionName
                                    )
                                    editingCollectionId = null
                                }
                            },
                            enabled = editedCollectionName.isNotBlank()
                        ) {
                            Text("Сохранить")
                        }
                    },
                    dismissButton = {
                        Button(onClick = { editingCollectionId = null }) {
                            Text("Отмена")
                        }
                    }
                )
            }


            Text(
                modifier = Modifier
                    .padding(16.dp),
                text = "Вам было интересно",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )


            LazyRow (modifier = Modifier.padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(history) { historyItem ->
                    Box(
                        modifier = Modifier
                            .width(140.dp)
                            .clickable {
                                navController.navigate("detail/${historyItem.itemId}")
                            }
                    ) {
                        Column {
                            AsyncImage(
                                modifier = Modifier.size(200.dp),
                                model = historyItem.posterUrl,
                                contentScale = ContentScale.Crop,
                                contentDescription = "poster"
                            )
                            Text(
                                text = historyItem.name,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }

                item {
                    Box(
                        modifier = Modifier
                            .width(140.dp)
                            .clickable {
                                profileViewModel.clearHistory()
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
                                model = R.drawable.garbage,
                                contentScale = ContentScale.Fit,
                                contentDescription = "poster"
                            )

                            Text(
                                text = "Очистить" +
                                        "историю",
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )

                        }
                    }
                }
            }
        }
        }
    }



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CollectionDetailScreen(
    collectionId: Long,
    profileViewModel: ProfileViewModel,
    viewModel: MainViewModel,
    navController: NavController
) {
    val collection by profileViewModel.currentCollection.collectAsState()
    val filmsInCollection by profileViewModel.getFilmsInCollection(collectionId).collectAsState(initial = emptyList())

    LaunchedEffect(collectionId) {
        profileViewModel.loadCollection(collectionId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(collection?.name ?: "My Collection") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "назад")
                    }
                }
            )
        }
    ) { padding ->
        if (filmsInCollection.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("Нет фильмов в коллекции")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 8.dp)
            ) {
                items(filmsInCollection) { filmId ->
                    WatchedFilmItem(
                        filmId = filmId,
                        navController = navController,
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}

@Composable
fun AddToCollectionDialog(
    collections: List<CustomCollection>,
    onDismiss: () -> Unit,
    onAddToCollection: (Long) -> Unit,
    filmName: String = "",
    poster: String = ""
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = if (filmName.isNotEmpty()) "Добавить '$filmName' в:" else "Добавить в коллекцию") },
        text = {
            LazyColumn {
                items(collections) { collection ->
                    AsyncImage(
                        modifier = Modifier.size(100.dp),
                        model = "Тут типа фото фильма",
                        contentScale = ContentScale.Fit,
                        contentDescription = "pic"
                    )
                    Text(
                        text = collection.name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onAddToCollection(collection.id)
                                onDismiss()
                            }
                            .padding(16.dp)
                    )
                }
            }
        },
        confirmButton = {
            Button(onClick = onDismiss) {
                Text("Отмена")
            }
        }
    )
}

@Composable
fun CollectionItem(
    collection: CustomCollection,
    filmCount: Int = 0,
    onCollectionClick: () -> Unit,
    onEditClick: (() -> Unit)? = null,
    onDeleteClick: (() -> Unit)? = null,
    showActions: Boolean = false,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .padding(8.dp)
            .clickable(onClick = onCollectionClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .padding(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column (
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = collection.name,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )

                    val imageOnCollectionButton = when (collection.id) {
                        -1L -> R.drawable.heart_favorite_24px_gray
                        -2L -> R.drawable.flag_bookmark_24px
                        else -> R.drawable.outline_person_24
                    }

                    imageOnCollectionButton?.let {
                        AsyncImage(
                            modifier = Modifier.size(24.dp),
                            model = it,
                            contentScale = ContentScale.Fit,
                            contentDescription = "pic"
                        )
                    }

                    Text(
                        text = "$filmCount фильмов",
                        color = Color.Gray
                    )
                }

                    if (showActions && onEditClick != null && onDeleteClick != null) {
                        Row {
                            /*IconButton(
                                onClick = { onEditClick?.invoke() },
                                modifier = Modifier.size(24.dp)
                            ) {
                                Icon(
                                    Icons.Default.Edit,
                                    contentDescription = "редактировать"
                                )
                            }*/
                            Spacer(modifier = Modifier.width(8.dp))  // расстояние между кнопками
                            IconButton(
                                onClick = { onDeleteClick?.invoke() },
                                modifier = Modifier.size(24.dp)
                            ) {
                                Icon(
                                    Icons.Default.Clear,
                                    contentDescription = "удалить"
                                )
                            }
                        }
                    }
                }
            }
        }
    }


        @Composable
        fun ShowFilms(repositoryDb: RepositoryDb, navController: NavController, viewModel: MainViewModel ) {

            val watchedFilmIds by repositoryDb.getWatchedFilmsAll()
                .collectAsState(initial = emptyList())

            Scaffold(
                bottomBar = {
                    BottomTabBar(navController)
                }
            ) { paddingValues ->
                Column (Modifier.padding(paddingValues)) {

                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier
                            .padding(horizontal = 8.dp, vertical = 8.dp)
                    ) {
                        items(watchedFilmIds) { filmId ->
                            WatchedFilmItem(
                                filmId = filmId,
                                navController = navController,
                                viewModel
                            )
                        }
                    }
                }
            }
        }

@Composable
fun ShowFilmsHistory(repositoryDb: RepositoryDb, navController: NavController, viewModel: MainViewModel ) {

    val watchedList by repositoryDb.getWatchList()
        .collectAsState(initial = emptyList())

    Scaffold(
        bottomBar = {
            BottomTabBar(navController)
        }
    ) { paddingValues ->
        Column (Modifier.padding(paddingValues)) {

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .padding(horizontal = 8.dp)
            ) {
                items(watchedList) { filmId ->
                    WatchedFilmItem(
                        filmId = filmId,
                        navController = navController,
                        viewModel
                    )
                }
            }
        }
    }
}


@Composable
fun WatchedFilmItem(
    filmId: Int,
    navController: NavController,
    viewModel: MainViewModel) {
    var filmDetails by remember { mutableStateOf<SearchByKinopoiskId?>(null) }

    LaunchedEffect(filmId) {
        filmDetails = viewModel.getByKinopoiskId(filmId)
    }

        Column(
            modifier = Modifier
                .width(140.dp)
                .clickable {
                    navController.navigate("detail/$filmId") }
        ) {
            Box(
                modifier = Modifier
                    .size(width = 160.dp, height = 230.dp)
            )
            {
                AsyncImage(
                    modifier = Modifier
                        .size(200.dp),
                    model = filmDetails?.posterUrlPreview,
                    contentScale = ContentScale.Crop,
                    contentDescription = "Film Poster"
                )

                filmDetails?.ratingImdb?.let { rating ->
                    Text(
                        text = " $rating ",
                        modifier = Modifier
                            .padding(top = 10.dp, end = 10.dp)
                            .background(Color.Blue, CircleShape)
                            .align(Alignment.TopEnd),
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = filmDetails?.nameRu ?: "",
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            filmDetails?.genres?.firstOrNull()?.genre?.let { genre ->
                Text(
                    text = genre,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }

