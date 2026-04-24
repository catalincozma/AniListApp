package com.example.anilistapp.domain.usecase.impl

import androidx.paging.PagingData
import com.example.anilistapp.domain.model.Media
import com.example.anilistapp.domain.repo.MediaRepository
import com.example.anilistapp.domain.usecase.GetPopularUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPopularUseCaseImpl @Inject constructor(
    private val repository: MediaRepository
) : GetPopularUseCase {
    override operator fun invoke(): Flow<PagingData<Media>> {
        return repository.getPopular()
    }
}