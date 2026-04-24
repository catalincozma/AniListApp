package com.example.anilistapp.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.anilistapp.domain.model.Media
import com.example.anilistapp.domain.usecase.GetNowShowingUseCase
import com.example.anilistapp.domain.usecase.GetPopularUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getNowShowingUseCase: GetNowShowingUseCase,
    private val getPopularUseCase: GetPopularUseCase
) : ViewModel() {

    val nowShowing: Flow<PagingData<Media>> = getNowShowingUseCase()
        .cachedIn(viewModelScope)

    val popular: Flow<PagingData<Media>> = getPopularUseCase()
        .cachedIn(viewModelScope)
}
