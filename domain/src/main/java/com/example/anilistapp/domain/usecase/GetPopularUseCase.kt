package com.example.anilistapp.domain.usecase

import androidx.paging.PagingData
import com.example.anilistapp.domain.model.Media
import kotlinx.coroutines.flow.Flow

interface GetPopularUseCase {
    operator fun invoke(): Flow<PagingData<Media>>
}