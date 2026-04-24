package com.example.anilistapp.presentation.details

import com.example.anilistapp.domain.model.MediaDetails

sealed class DetailsUiState {
    object Loading : DetailsUiState()
    data class Success(val media: MediaDetails) : DetailsUiState()
    data class Error(val message: String) : DetailsUiState()
}
