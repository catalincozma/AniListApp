package com.example.anilistapp.domain.repo

import androidx.paging.PagingData
import com.example.anilistapp.domain.model.Media
import kotlinx.coroutines.flow.Flow

interface MediaRepository {
    fun getNowShowing(): Flow<PagingData<Media>>
    fun getPopular(): Flow<PagingData<Media>>
}