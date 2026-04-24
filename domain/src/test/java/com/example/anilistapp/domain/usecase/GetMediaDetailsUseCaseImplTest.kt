package com.example.anilistapp.domain.usecase

import com.example.anilistapp.domain.model.MediaDetails
import com.example.anilistapp.domain.repo.MediaDetailsRepository
import com.example.anilistapp.domain.usecase.impl.GetMediaDetailsUseCaseImpl
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class GetMediaDetailsUseCaseImplTest {

    private lateinit var repository: MediaDetailsRepository
    private lateinit var useCase: GetMediaDetailsUseCaseImpl

    @Before
    fun setUp() {
        repository = mockk()
        useCase = GetMediaDetailsUseCaseImpl(repository)
    }

    @Test
    fun `invoke returns media details from repository`() = runTest {
        val expected = MediaDetails(id = 1, title = "Naruto", titleEnglish = "Naruto")
        coEvery { repository.getMediaDetails(1) } returns expected

        val result = useCase(1)

        assertEquals(expected, result)
    }

    @Test
    fun `invoke calls repository with correct id`() = runTest {
        val expected = MediaDetails(id = 42, title = "Test", titleEnglish = "Test")
        coEvery { repository.getMediaDetails(42) } returns expected

        useCase(42)

        coVerify(exactly = 1) { repository.getMediaDetails(42) }
    }

    @Test
    fun `invoke propagates exception from repository`() = runTest {
        coEvery { repository.getMediaDetails(1) } throws RuntimeException("Network error")

        val exception = runCatching { useCase(1) }.exceptionOrNull()

        assertTrue(exception is RuntimeException)
    }
}
