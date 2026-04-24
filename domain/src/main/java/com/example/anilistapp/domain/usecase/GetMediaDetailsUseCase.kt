package com.example.anilistapp.domain.usecase

import com.example.anilistapp.domain.model.MediaDetails

interface GetMediaDetailsUseCase {
    suspend operator fun invoke(id: Int): MediaDetails
}