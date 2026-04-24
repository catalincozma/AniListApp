package com.example.anilistapp.presentation.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val AniListTypography = Typography(
    headlineMedium = TextStyle(
        fontFamily = Merriweather,
        fontWeight = FontWeight.Black,
        fontSize = 16.sp,
        color = DarkNavy,
        letterSpacing = 0.32.sp
    ),
    titleMedium = TextStyle(
        fontFamily = Mulish,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        color = Black,
        letterSpacing = 0.28.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = Mulish,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        color = TextGray,
        letterSpacing = 0.24.sp
    ),
    labelSmall = TextStyle(
        fontFamily = Mulish,
        fontWeight = FontWeight.Medium,
        fontSize = 10.sp,
        color = TextGray
    )
)