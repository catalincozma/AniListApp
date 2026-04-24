package com.example.anilistapp.domain.usecase

import androidx.paging.PagingData
import com.example.anilistapp.domain.model.Media
import com.example.anilistapp.domain.repo.MediaRepository
import com.example.anilistapp.domain.usecase.impl.GetPopularUseCaseImpl
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class GetPopularUseCaseImplTest {

    private lateinit var repository: MediaRepository
    private lateinit var useCase: GetPopularUseCaseImpl

    @Before
    fun setUp() {
        repository = mockk()
        useCase = GetPopularUseCaseImpl(repository)
    }

    @Test
    fun `invoke returns flow from repository`() {
        val expected: Flow<PagingData<Media>> = flowOf(PagingData.empty())
        every { repository.getPopular() } returns expected

        val result = useCase()

        assertEquals(expected, result)
    }
}
