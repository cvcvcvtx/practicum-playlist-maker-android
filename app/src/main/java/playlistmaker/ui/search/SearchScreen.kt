package playlistmaker.ui.search


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.practicum.playlist_maker_android_dmitrikovvitaly.R
import org.koin.androidx.compose.koinViewModel
import playlistmaker.domain.model.Track
import playlistmaker.ui.view_model.SearchState
import playlistmaker.ui.view_model.SearchViewModel

//
//@Composable
//fun SearchScreen(
//    navigateToDetailScreen: (Track) -> Unit,
//    navigateBack: () -> Unit
//) {
//    val searchViewModel: SearchViewModel = koinViewModel()
//    val screenState by searchViewModel.searchScreenState.collectAsState()
//    var text by remember { mutableStateOf("") }
//    val focusRequester = remember { FocusRequester() }
//    val focusManager = LocalFocusManager.current
//
//
//
//    Box(modifier = Modifier.fillMaxSize().background(Color.White)){
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .statusBarsPadding()
//
//        ) {
//
//
//            Row(
//                modifier = Modifier.statusBarsPadding().fillMaxWidth().height(56.dp).padding(4.dp),
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//
//                IconButton(
//                    onClick = { navigateBack() },
//                    modifier = Modifier.padding(12.dp)
//                ) {
//                    Icon(
//                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
//                        contentDescription = null
//                    )
//                }
//
//                Text(
//                    text = stringResource(R.string.search_text),
//                    color = Color.Black,
//                    fontSize = 22.sp,
//
//
//
//                    )
//
//                Spacer(
//                    modifier = Modifier.weight(1f)
//                )
//            }
//
//
//            OutlinedTextField(
//                modifier = Modifier
//                    .padding(vertical = 8.dp, horizontal = 16.dp)
//                    .fillMaxWidth()
//                    .focusRequester(focusRequester),
//                shape = RoundedCornerShape(8.dp),
//                colors = TextFieldDefaults.colors(
//                    focusedContainerColor = Color.LightGray,
//                    unfocusedContainerColor = Color.LightGray
//                ),
//                value = text,
//                onValueChange = { newText ->
//                    text = newText
//                },
//                placeholder = {
//                    Text(stringResource(R.string.search_tracks_placeholder), fontSize = 16.sp, color = Color.Gray)
//                },
//                leadingIcon = {
//                    Icon(
//                        modifier = Modifier.clickable {
//                            if (text.isNotEmpty()) {
//                                searchViewModel.searchTracks(text)
//                                focusManager.clearFocus()
//                            }
//                        },
//                        imageVector = Icons.Filled.Search,
//                        tint = Color.Gray,
//                        contentDescription = null
//                    )
//                },
//                trailingIcon = {
//                    if (text.isNotEmpty()) {
//                        Icon(
//                            modifier = Modifier.clickable {
//                                text = ""
//                                searchViewModel.clearSearch()
//                            },
//                            imageVector = Icons.Filled.Clear,
//                            contentDescription = null
//                        )
//                    }
//                },
//                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
//                textStyle = TextStyle(color = Color.Gray, fontSize = 16.sp),
//                singleLine = true,
//            )
//
//            SearchResults(
//                screenState = screenState,
//                modifier = Modifier.padding(top = 16.dp),
//                onTrackClick = navigateToDetailScreen // Передаём обновлённый параметр
//            )
//        }
//    }
//
//}

@Composable
fun SearchScreen(
    modifier: Modifier,
    searchViewModel: SearchViewModel,
    navigateBack: () -> Unit
) {


    val screenState by searchViewModel.searchScreenState.collectAsState()
    var historyList by remember { mutableStateOf<List<String>>(emptyList()) }
    var text by remember { mutableStateOf("") }
    var isFocused by remember { mutableStateOf(false) }
    val focusRequester = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current

    LaunchedEffect(text) {
        searchViewModel.updateQuery(text)
    }

    LaunchedEffect(screenState) {
        when (screenState) {
            is SearchState.Success -> {
                focusManager.clearFocus()
            }
            else -> Unit
        }
    }

    LaunchedEffect(Unit) {
        historyList = searchViewModel.getHistoryList()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {

        Row(
            modifier = Modifier.statusBarsPadding().fillMaxWidth().height(56.dp).padding(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(
                onClick = { navigateBack() },
                modifier = Modifier.padding(12.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null
                )
            }

            Text(
                text = stringResource(R.string.search_text),
                color = Color.Black,
                fontSize = 22.sp,



                )

            Spacer(
                modifier = Modifier.weight(1f)
            )
        }


        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
        ) {


            TextField(
                value = text,
                onValueChange = { newText -> text = newText },
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
                    .onFocusChanged { focusState -> isFocused = focusState.isFocused },
                shape = RoundedCornerShape(8.dp), // Скругление можно передать прямо сюда
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.LightGray,
                    unfocusedContainerColor = Color.LightGray,
                    disabledContainerColor = Color.LightGray,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent,
                    errorIndicatorColor = Color.Transparent
                ),
                placeholder = {
                    Text(stringResource(R.string.search_tracks_placeholder))
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = null
                    )
                },
                trailingIcon = {
                    if (text.isNotEmpty()) {
                        Icon(
                            modifier = Modifier.clickable {
                                text = ""
                                searchViewModel.clearSearch()
                            },
                            imageVector = Icons.Filled.Clear,
                            contentDescription = null
                        )
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                singleLine = true
            )

            if (isFocused && text.isEmpty() && historyList.isNotEmpty()) {
                HistoryRequests(
                    historyList = historyList,
                    onClick = { word ->
                        text = word
                    }
                )
            }

            when (screenState) {
                is SearchState.Initial -> {
                    if (text.isEmpty()) {
                        Box(
                            modifier = modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            //Text(stringResource(R.string.search_text))
                        }
                    } else {
                        Box(
                            modifier = modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }

                is SearchState.Searching -> {
                    Box(
                        modifier = modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is SearchState.Success -> {
                    val tracks = (screenState as SearchState.Success).foundList
                    if (tracks.isEmpty()) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                stringResource(R.string.no_tracks_found),
                                color = Color.Red
                            )
                        }
                    } else {
                        LazyColumn (

                        ){
                            items(tracks.size) { index ->
                                TrackListItem(
                                    track = tracks[index]
                                ) {
                                    //some func
                                }
                            }
                        }
                    }
                }

                is SearchState.Fail -> {
                    val error = (screenState as SearchState.Fail).error
                    Box(
                        modifier = modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                stringResource(R.string.check_connection),
                                color = Color.Red
                            )
                            Text(
                                error,
                                color = Color.Red,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SearchResults(
    screenState: SearchState,
    modifier: Modifier,
    onTrackClick: (Track) -> Unit // Используем новое имя параметра
) {
    when (screenState) {
        is SearchState.Initial -> {
            // Ничего не показываем в начальном состоянии
        }

        is SearchState.Searching -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is SearchState.Success -> {
            val tracks = screenState.foundList
            if (tracks.isEmpty()) {
                InformerState(stringResource(R.string.no_tracks_found))
            } else {
                LazyColumn(modifier = modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    items(tracks.size) { index ->
                        TrackListItem(
                            track = tracks[index],
                            onClick = { onTrackClick(tracks[index]) } // Вызываем навигацию по клику
                        )
                    }
                }
            }
        }

        is SearchState.Fail -> {
            InformerState(
                titleText = screenState.error, // Берём сообщение прямо из состояния
                subtitleText = stringResource(R.string.check_connection) // Дополнительный текст из ресурсов
            )
        }
    }
}




@Composable
private fun InformerState(
    titleText: String,
    subtitleText: String? = null,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = titleText,
            fontSize = 18.sp,
            color = Color.Black,
            textAlign = TextAlign.Center
        )

        subtitleText?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = it,
                fontSize = 14.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )
        }
    }
}



@Composable
fun TrackListItem(
    track: Track,
    onLongClick: (() -> Unit)? = null,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .combinedClickable(
                onClick = { onClick() },
                onLongClick = { onLongClick?.invoke() }
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Image(
            modifier = Modifier.size(64.dp),
            painter = painterResource(id = android.R.drawable.ic_menu_gallery),
            contentDescription = "Трек ${track.trackName}"
        )
        Spacer(Modifier.size(8.dp))
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.Start
        ) {
            Text(track.trackName, fontWeight = FontWeight.Bold)

            Row(){
                Text(track.artistName)
                Spacer(Modifier.size(16.dp))
                Text(track.trackTime)
                Spacer(Modifier.weight(1f))
            }
        }
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
            tint = Color.Gray,
            contentDescription = null,
            modifier = Modifier.size(24.dp)
        )
    }
}



@Composable
fun HistoryRequests(
    historyList: List<String>,
    onClick: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = 200.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(Color.LightGray)
//            .border(
//                width = 1.dp,
//                color = Color.Gray,
//                shape = RoundedCornerShape(4.dp)
//            )
    ) {
        items(historyList.size) { index ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onClick(historyList[index]) }
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.History,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = historyList[index])
            }
            if (historyList[index] != historyList.last()) {
                HorizontalDivider(thickness = 0.5.dp)
            }
        }
    }
}