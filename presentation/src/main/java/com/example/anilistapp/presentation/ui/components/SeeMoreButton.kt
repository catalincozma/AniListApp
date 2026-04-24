package com.example.anilistapp.presentation.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.anilistapp.presentation.R
import com.example.anilistapp.presentation.ui.theme.ChipBorder
import com.example.anilistapp.presentation.ui.theme.Mulish
import com.example.anilistapp.presentation.ui.theme.TextGray

@Composable
fun SeeMoreButton() {
    Surface(
        shape = RoundedCornerShape(100.dp),
        color = Color.Transparent,
        border = BorderStroke(1.dp, ChipBorder)
    ) {
        Text(
            text = stringResource(R.string.see_more),
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            fontFamily = Mulish,
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            color = TextGray
        )
    }
}
