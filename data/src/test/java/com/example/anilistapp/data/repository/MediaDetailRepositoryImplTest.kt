package com.example.anilistapp.data.repository

import com.apollographql.apollo.ApolloCall
import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.api.ApolloResponse
import com.example.anilistapp.data.graphql.GetMediaDetailsQuery
import com.example.anilistapp.data.main.repository.MediaDetailsRepositoryImpl
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.fail
import org.junit.Before
import org.junit.Test

class MediaDetailRepositoryImplTest {

    private lateinit var apolloClient: ApolloClient
    private lateinit var repository: MediaDetailsRepositoryImpl

    @Before
    fun setUp() {
        apolloClient = mockk()
        repository = MediaDetailsRepositoryImpl(apolloClient)
    }

    private fun mockCall(response: ApolloResponse<GetMediaDetailsQuery.Data>): ApolloCall<GetMediaDetailsQuery.Data> {
        val call = mockk<ApolloCall<GetMediaDetailsQuery.Data>>()
        every { apolloClient.query(any<GetMediaDetailsQuery>()) } returns call
        coEvery { call.execute() } returns response
        return call
    }

    @Test
    fun `getMediaDetails throws when response data is null`() = runTest {
        val response = mockk<ApolloResponse<GetMediaDetailsQuery.Data>>()
        every { response.data } returns null
        mockCall(response)

        try {
            repository.getMediaDetails(1)
            fail("Expected Exception was not thrown")
        } catch (e: Exception) {
        }
    }

    @Test
    fun `getMediaDetails throws when media field is null`() = runTest {
        val data = mockk<GetMediaDetailsQuery.Data>()
        every { data.Media } returns null
        val response = mockk<ApolloResponse<GetMediaDetailsQuery.Data>>()
        every { response.data } returns data
        mockCall(response)

        try {
            repository.getMediaDetails(1)
            fail("Expected Exception was not thrown")
        } catch (e: Exception) {
        }
    }

    @Test
    fun `getMediaDetails returns mapped result on success`() = runTest {
        val mockMedia = mockk<GetMediaDetailsQuery.Media>(relaxed = true)
        every { mockMedia.id } returns 1
        every { mockMedia.title } returns mockk(relaxed = true) {
            every { english } returns "Naruto"
            every { romaji } returns "Naruto"
        }
        every { mockMedia.genres } returns listOf("Action", "Adventure")
        every { mockMedia.characters } returns mockk(relaxed = true) {
            every { nodes } returns emptyList()
        }

        val data = mockk<GetMediaDetailsQuery.Data>()
        every { data.Media } returns mockMedia
        val response = mockk<ApolloResponse<GetMediaDetailsQuery.Data>>()
        every { response.data } returns data
        mockCall(response)

        val result = repository.getMediaDetails(1)

        assertEquals(1, result.id)
        assertEquals("Naruto", result.titleEnglish)
    }
}
