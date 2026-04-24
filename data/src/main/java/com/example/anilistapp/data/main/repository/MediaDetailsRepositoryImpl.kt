package com.example.anilistapp.data.main.repository

import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.api.Optional
import com.example.anilistapp.data.graphql.GetMediaDetailsQuery
import com.example.anilistapp.data.main.mapper.toMediaDetails
import com.example.anilistapp.domain.model.MediaDetails
import com.example.anilistapp.domain.repo.MediaDetailsRepository
import javax.inject.Inject

class MediaDetailsRepositoryImpl @Inject constructor(
    private val apolloClient: ApolloClient
) : MediaDetailsRepository {

    override suspend fun getMediaDetails(id: Int): MediaDetails {
        val response = apolloClient.query(
            GetMediaDetailsQuery(id = Optional.present(id))
        ).execute()
        return response.data?.Media?.toMediaDetails()
            ?: throw Exception("Media not found for id: $id")
    }
}
