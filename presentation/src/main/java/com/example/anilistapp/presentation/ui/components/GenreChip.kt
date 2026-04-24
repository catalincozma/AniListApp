package com.example.anilistapp.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Text
import com.example.anilistapp.presentation.ui.theme.GenreChipBackground
import com.example.anilistapp.presentation.ui.theme.GenreChipText
import com.example.anilistapp.presentation.ui.theme.Mulish

@Composable
fun GenreChip(genre: String) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .height(18.dp)
            .background(
                color = GenreChipBackground,
                shape = RoundedCornerShape(100.dp)
            )
            .padding(horizontal = 12.dp)
    ) {
        Text(
            text = genre.uppercase(),
            fontFamily = Mulish,
            fontSize = 8.sp,
            color = GenreChipText,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 0.3.sp,
            maxLines = 1,
            lineHeight = 8.sp
        )
    }
}
