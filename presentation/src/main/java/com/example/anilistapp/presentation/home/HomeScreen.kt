package com.example.anilistapp.presentation.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.anilistapp.domain.model.Media
import com.example.anilistapp.presentation.R
import com.example.anilistapp.presentation.ui.components.SeeMoreButton
import com.example.anilistapp.presentation.ui.theme.DarkNavy
import com.example.anilistapp.presentation.ui.theme.Merriweather
import com.example.anilistapp.presentation.ui.theme.White

@Composable
fun HomeScreen(
    onMediaClick: (Int) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val nowShowing = viewModel.nowShowing.collectAsLazyPagingItems()
    val popular = viewModel.popular.collectAsLazyPagingItems()

    when (nowShowing.loadState.refresh) {
        is LoadState.Loading -> LoadingState()
        is LoadState.Error -> ErrorState(onRetry = { nowShowing.retry(); popular.retry() })
        else -> HomeContent(
            nowShowing = nowShowing,
            popular = popular,
            onMediaClick = onMediaClick
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeContent(
    nowShowing: LazyPagingItems<Media>,
    popular: LazyPagingItems<Media>,
    onMediaClick: (Int) -> Unit
) {
    Scaffold(
        contentWindowInsets = WindowInsets(0),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.app_title),
                        fontFamily = Merriweather,
                        fontWeight = FontWeight.Black,
                        fontSize = 16.sp,
                        color = DarkNavy,
                        letterSpacing = 0.32.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(
                            painter = painterResource(R.drawable.menu),
                            contentDescription = stringResource(R.string.cd_menu)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(
                            painter = painterResource(R.drawable.notif),
                            contentDescription = stringResource(R.string.cd_notifications),
                            tint = Color.Unspecified
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = White),
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(paddingValues),
        ) {
            item { SectionHeader(title = stringResource(R.string.now_showing)) }
            item { NowShowingRow(items = nowShowing, onMediaClick = onMediaClick) }
            item { SectionHeader(title = stringResource(R.string.popular)) }
            items(popular.itemCount) { index ->
                popular[index]?.let { media ->
                    PopularItem(media = media, onClick = { onMediaClick(media.id) })
                }
            }
            item { AppendState(popular.loadState.append) }
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Spacer(modifier = Modifier.height(24.dp))
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontFamily = Merriweather,
            fontWeight = FontWeight.Black,
            fontSize = 16.sp,
            color = DarkNavy,
            letterSpacing = 0.32.sp
        )
        SeeMoreButton()
    }
    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
private fun LoadingState() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
private fun ErrorState(onRetry: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = stringResource(R.string.error_loading_data), color = Color.Red)
            Button(onClick = onRetry) {
                Text(stringResource(R.string.retry))
            }
        }
    }
}

@Composable
private fun AppendState(loadState: LoadState) {
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        when (loadState) {
            is LoadState.Loading -> CircularProgressIndicator(modifier = Modifier.padding(16.dp))
            is LoadState.Error -> Text(text = stringResource(R.string.error_loading_more), color = Color.Red)
            else -> {}
        }
    }
}
