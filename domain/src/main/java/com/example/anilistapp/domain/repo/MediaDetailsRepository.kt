package com.example.anilistapp.domain.repo

import com.example.anilistapp.domain.model.MediaDetails

interface MediaDetailsRepository {
    suspend fun getMediaDetails(id: Int): MediaDetails
}