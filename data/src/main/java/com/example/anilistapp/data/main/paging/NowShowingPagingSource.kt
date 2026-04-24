package com.example.anilistapp.data.main.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.api.Optional
import com.example.anilistapp.data.graphql.GetNowShowingQuery
import com.example.anilistapp.data.main.mapper.toMedia
import com.example.anilistapp.domain.model.Media

class NowShowingPagingSource(
    private val apolloClient: ApolloClient
) : PagingSource<Int, Media>() {

    override fun getRefreshKey(state: PagingState<Int, Media>): Int? {
        return state.anchorPosition?.let {
            state.closestPageToPosition(it)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(it)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Media> {
        val page = params.key ?: 1
        return try {
            val response = apolloClient.query(
                GetNowShowingQuery(
                    page = Optional.present(page),
                    perPage = Optional.present(params.loadSize)
                )
            ).execute()
            val media = response.data?.Page?.media
                ?.mapNotNull { it?.toMedia() } ?: emptyList()
            LoadResult.Page(
                data = media,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (media.isEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}
