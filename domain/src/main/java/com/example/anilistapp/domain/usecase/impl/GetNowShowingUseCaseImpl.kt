package com.example.anilistapp.domain.usecase.impl

import androidx.paging.PagingData
import com.example.anilistapp.domain.model.Media
import com.example.anilistapp.domain.repo.MediaRepository
import com.example.anilistapp.domain.usecase.GetNowShowingUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetNowShowingUseCaseImpl @Inject constructor(
    private val repository: MediaRepository
) : GetNowShowingUseCase {
    override operator fun invoke(): Flow<PagingData<Media>> {
        return repository.getNowShowing()
    }
}