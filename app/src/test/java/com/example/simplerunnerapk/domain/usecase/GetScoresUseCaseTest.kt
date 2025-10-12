package com.example.simplerunnerapk.domain.usecase

import com.example.simplerunnerapk.domain.model.ScoreModel
import com.example.simplerunnerapk.domain.repository.ScoreRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking
import org.junit.Test

class GetScoresUseCaseTest {

    @Test
    fun `when getting scores should return expected list from repository`() = runBlocking {
        val scoreRepository = mockk<ScoreRepository>()
        val expectedScores = listOf(ScoreModel(id = 1, name = "Player1", score = 100))
        coEvery { scoreRepository.getScores() } returns flowOf(expectedScores)
        val getScoresUseCase = GetScoresUseCase(scoreRepository)

        val result = getScoresUseCase().toList()

        assertEquals(listOf(expectedScores), result)
        coVerify(exactly = 1) { scoreRepository.getScores() }
    }

    @Test
    fun `when getting scores with empty repository should return empty list`() = runBlocking {
        val scoreRepository = mockk<ScoreRepository>()
        coEvery { scoreRepository.getScores() } returns flowOf(emptyList())
        val getScoresUseCase = GetScoresUseCase(scoreRepository)

        val result = getScoresUseCase().toList()

        assertEquals(listOf(emptyList<ScoreModel>()), result)
        coVerify(exactly = 1) { scoreRepository.getScores() }
    }

    @Test
    fun `when getting scores should call repository exactly once`() = runBlocking {
        val scoreRepository = mockk<ScoreRepository>()
        coEvery { scoreRepository.getScores() } returns flowOf(emptyList())
        val getScoresUseCase = GetScoresUseCase(scoreRepository)

        getScoresUseCase().toList()

        coVerify(exactly = 1) { scoreRepository.getScores() }
    }
}