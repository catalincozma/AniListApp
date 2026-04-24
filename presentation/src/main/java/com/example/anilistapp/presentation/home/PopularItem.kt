package com.example.anilistapp.presentation.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.anilistapp.domain.model.Media
import com.example.anilistapp.presentation.R
import com.example.anilistapp.presentation.formatDuration
import com.example.anilistapp.presentation.ui.components.GenreChip
import com.example.anilistapp.presentation.ui.theme.Black
import com.example.anilistapp.presentation.ui.theme.Mulish
import com.example.anilistapp.presentation.ui.theme.TextGray

@Composable
fun PopularItem(
    media: Media,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(start = 24.dp, end = 24.dp, bottom = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        AsyncImage(
            model = media.coverImage,
            contentDescription = media.title,
            modifier = Modifier
                .width(95.dp)
                .size(95.dp, 135.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(top = 4.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = media.title ?: "",
                fontFamily = Mulish,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = Black,
                maxLines = 2,
                lineHeight = 18.sp
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "⭐", fontSize = 12.sp)
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "${media.averageScore?.div(10.0)}/10 IMDb",
                    fontFamily = Mulish,
                    fontWeight = FontWeight.Normal,
                    fontSize = 12.sp,
                    color = TextGray
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                media.genres.take(3).forEach { genre ->
                    GenreChip(genre)
                }
            }
            media.duration?.let { duration ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_clock),
                        contentDescription = null,
                    )
                    Text(
                        text = formatDuration(duration),
                        fontFamily = Mulish,
                        fontWeight = FontWeight.Normal,
                        fontSize = 12.sp,
                        color = Black
                    )
                }
            }
        }
    }
}
