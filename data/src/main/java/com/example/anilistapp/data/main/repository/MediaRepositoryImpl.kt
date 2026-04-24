package com.example.anilistapp.data.main.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.apollographql.apollo.ApolloClient
import com.example.anilistapp.data.main.paging.NowShowingPagingSource
import com.example.anilistapp.data.main.paging.PopularPagingSource
import com.example.anilistapp.domain.model.Media
import com.example.anilistapp.domain.repo.MediaRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MediaRepositoryImpl @Inject constructor(
    private val apolloClient: ApolloClient
) : MediaRepository {

    override fun getNowShowing(): Flow<PagingData<Media>> {
        return Pager(
            config = PagingConfig(
                pageSize = 10,
                prefetchDistance = 2,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { NowShowingPagingSource(apolloClient) }
        ).flow
    }

    override fun getPopular(): Flow<PagingData<Media>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                prefetchDistance = 3,
                enablePlaceholders = false
            ),
            pagingSourceFactory = { PopularPagingSource(apolloClient) }
        ).flow
    }
}