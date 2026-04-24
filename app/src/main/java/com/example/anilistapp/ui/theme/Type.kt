package com.example.anilistapp.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.anilistapp.R
import androidx.compose.material3.Typography
import androidx.compose.ui.graphics.Color.Companion.Black
import com.example.anilistapp.presentation.ui.theme.DarkNavy
import com.example.anilistapp.presentation.ui.theme.TextGray

val Merriweather = FontFamily(
    Font(R.font.merriweather_regular, FontWeight.Normal),
    Font(R.font.merriweather_bold, FontWeight.Bold),
    Font(R.font.merriweather_light, FontWeight.Light),
    Font(R.font.merriweather_black, FontWeight.Black)
)

val Mulish = FontFamily(
    Font(R.font.mulish_regular, FontWeight.Normal),
    Font(R.font.mulish_medium, FontWeight.Medium),
    Font(R.font.mulish_bold, FontWeight.Bold),
    Font(R.font.mulish_light, FontWeight.Light)
)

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