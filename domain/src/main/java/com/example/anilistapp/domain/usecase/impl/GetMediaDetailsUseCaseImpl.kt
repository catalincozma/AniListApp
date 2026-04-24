package com.example.anilistapp.domain.usecase.impl

import com.example.anilistapp.domain.model.MediaDetails
import com.example.anilistapp.domain.repo.MediaDetailsRepository
import com.example.anilistapp.domain.usecase.GetMediaDetailsUseCase
import javax.inject.Inject

class GetMediaDetailsUseCaseImpl @Inject constructor(
    private val repository: MediaDetailsRepository
) : GetMediaDetailsUseCase {
    override suspend operator fun invoke(id: Int): MediaDetails {
        return repository.getMediaDetails(id)
    }
}
