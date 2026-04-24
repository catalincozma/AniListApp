package com.example.anilistapp.presentation.details

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.anilistapp.domain.model.Character
import com.example.anilistapp.domain.model.MediaDetails
import com.example.anilistapp.presentation.R
import com.example.anilistapp.presentation.formatDuration
import com.example.anilistapp.presentation.ui.components.GenreChip
import com.example.anilistapp.presentation.ui.components.SeeMoreButton
import com.example.anilistapp.presentation.ui.theme.*

private val BannerHeight = 300.dp

@Composable
fun DetailsScreen(
    onBack: () -> Unit,
    viewModel: DetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    when (val state = uiState) {
        is DetailsUiState.Loading -> LoadingState()
        is DetailsUiState.Error -> ErrorState(
            message = state.message,
            onRetry = viewModel::retry
        )
        is DetailsUiState.Success -> DetailsContent(media = state.media, onBack = onBack)
    }
}

@Composable
private fun LoadingState() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(White),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(color = DarkNavy)
    }
}

@Composable
private fun ErrorState(message: String, onRetry: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(White),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = message, color = Color.Red)
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(containerColor = DarkNavy)
            ) {
                Text(stringResource(R.string.retry), color = White)
            }
        }
    }
}

@Composable
private fun DetailsContent(media: MediaDetails, onBack: () -> Unit) {
    val density = LocalDensity.current
    var toolbarHeightPx by remember { mutableIntStateOf(0) }
    val listState = rememberLazyListState()
    val bannerHeightPx = remember { with(density) { BannerHeight.toPx().toInt() } }

    val contentReachedTop by remember {
        derivedStateOf {
            listState.firstVisibleItemIndex >= 1 ||
                bannerHeightPx - listState.firstVisibleItemScrollOffset  <= toolbarHeightPx
        }
    }
    val toolbarBackground by animateColorAsState(
        targetValue = if (contentReachedTop) White else Color.Transparent,
        label = "toolbarBg"
    )
    val iconTint by animateColorAsState(
        targetValue = if (contentReachedTop) DarkNavy else White,
        label = "iconTint"
    )

    Scaffold(
        contentWindowInsets = WindowInsets.systemBars.only(WindowInsetsSides.Bottom),
        topBar = {
            DetailsToolbar(
                background = toolbarBackground,
                iconTint = iconTint,
                onBack = onBack,
                onSizeChanged = { toolbarHeightPx = it }
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize()) {
            BannerSection(media = media)
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = paddingValues.calculateBottomPadding() + 16.dp)
            ) {
                item { Spacer(modifier = Modifier.height(BannerHeight)) }
                item { MediaInfoSection(media = media) }
            }
        }
    }
}

@Composable
private fun BannerSection(media: MediaDetails) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(BannerHeight),
        contentAlignment = Alignment.Center
    ) {
        AsyncImage(
            model = media.bannerImage ?: media.coverImage,
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Black.copy(alpha = 0.3f),
                            Color.Transparent,
                            Black.copy(alpha = 0.3f)
                        )
                    )
                )
        )
        if (media.trailerUrl != null) {
            PlayButton()
        }
    }
}

@Composable
private fun PlayButton() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .background(White, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.PlayArrow,
                contentDescription = stringResource(R.string.cd_play_trailer),
                tint = DarkNavy,
                modifier = Modifier.size(32.dp)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = stringResource(R.string.play_trailer),
            color = White,
            fontFamily = Mulish,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp
        )
    }
}

@Composable
private fun DetailsToolbar(
    background: Color,
    iconTint: Color,
    onBack: () -> Unit,
    onSizeChanged: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .onSizeChanged { onSizeChanged(it.height) }
            .background(background)
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBack) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = stringResource(R.string.cd_back),
                tint = iconTint
            )
        }
        IconButton(onClick = {}) {
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = stringResource(R.string.cd_more),
                tint = iconTint
            )
        }
    }
}

@Composable
private fun MediaInfoSection(media: MediaDetails) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .offset(y = (-24).dp)
            .background(White, RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
            .padding(horizontal = 24.dp, vertical = 24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Text(
                text = media.titleEnglish ?: "",
                fontFamily = Mulish,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = Black,
                modifier = Modifier.weight(1f),
                lineHeight = 26.sp
            )
            Spacer(modifier = Modifier.width(8.dp))
            Icon(
                imageVector = Icons.Default.BookmarkBorder,
                contentDescription = stringResource(R.string.cd_bookmark),
                tint = DarkNavy,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = "⭐", fontSize = 14.sp)
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "${media.averageScore?.div(10.0)}/10 IMDb",
                fontFamily = Mulish,
                fontWeight = FontWeight.Normal,
                fontSize = 14.sp,
                color = TextGray
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            media.genres.take(3).forEach { GenreChip(it) }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            media.duration?.let {
                InfoColumn(
                    label = stringResource(R.string.label_length),
                    value = formatDuration(it),
                    icon = R.drawable.ic_clock
                )
            }
            media.language?.let { InfoColumn(stringResource(R.string.label_language), it) }
            media.status?.let { InfoColumn(stringResource(R.string.label_status), it) }
        }

        Spacer(modifier = Modifier.height(24.dp))

        SectionTitle(stringResource(R.string.section_description))
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = media.description ?: "",
            fontFamily = Mulish,
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            color = TextGray,
            lineHeight = 22.sp,
        )

        if (media.characters.isNotEmpty()) {
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SectionTitle(stringResource(R.string.section_cast))
                SeeMoreButton()
            }
            Spacer(modifier = Modifier.height(16.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(media.characters) { CharacterItem(it) }
            }
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        fontFamily = Merriweather,
        fontWeight = FontWeight.Black,
        fontSize = 16.sp,
        color = DarkNavy,
        letterSpacing = 0.32.sp
    )
}

@Composable
private fun InfoColumn(label: String, value: String, icon: Int? = null) {
    Column {
        Text(
            text = label,
            fontFamily = Mulish,
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            color = TextGray,
        )
        Spacer(modifier = Modifier.height(4.dp))
        if (icon != null) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    painter = painterResource(icon),
                    contentDescription = null,
                )
                Text(
                    text = value,
                    fontFamily = Mulish,
                    fontWeight = FontWeight.Normal,
                    fontSize = 12.sp,
                    color = Black
                )
            }
        } else {
            Text(
                text = value,
                fontFamily = Mulish,
                fontWeight = FontWeight.Normal,
                fontSize = 12.sp,
                color = Black
            )
        }
    }
}

@Composable
private fun CharacterItem(character: Character) {
    Column(
        horizontalAlignment = Alignment.Start,
        modifier = Modifier.width(72.dp)
    ) {
        AsyncImage(
            model = character.image,
            contentDescription = character.name,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = character.name ?: "",
            fontFamily = Mulish,
            fontWeight = FontWeight.Normal,
            fontSize = 11.sp,
            color = Black,
            maxLines = 2,
            lineHeight = 14.sp
        )
    }
}
