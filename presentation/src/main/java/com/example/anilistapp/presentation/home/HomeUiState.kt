package com.example.anilistapp.presentation.home

import androidx.paging.PagingData
import com.example.anilistapp.domain.model.Media

data class HomeUiState(
    val isLoading: Boolean = false,
    val nowShowing: PagingData<Media> = PagingData.empty(),
    val popular: PagingData<Media> = PagingData.empty(),
    val error: String? = null
)