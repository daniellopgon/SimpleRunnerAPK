package com.example.simplerunnerapk.domain.usecase

import com.example.simplerunnerapk.domain.repository.ScoreRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Test

class SaveScoreUseCaseTest {

    @Test
    fun `when saving score with valid name and score should call repository once`() = runBlocking {
        val scoreRepository = mockk<ScoreRepository>()
        coEvery { scoreRepository.saveScore(any(), any()) } returns Unit
        val saveScoreUseCase = SaveScoreUseCase(scoreRepository)

        saveScoreUseCase("Player1", 100)

        coVerify(exactly = 1) { scoreRepository.saveScore("Player1", 100) }
    }

    @Test
    fun `when saving score with empty name should not call repository`() = runBlocking {
        val scoreRepository = mockk<ScoreRepository>()
        coEvery { scoreRepository.saveScore(any(), any()) } returns Unit
        val saveScoreUseCase = SaveScoreUseCase(scoreRepository)

        saveScoreUseCase("", 100)

        coVerify(exactly = 0) { scoreRepository.saveScore(any(), any()) }
    }

    @Test
    fun `when saving score with negative score should not call repository`() = runBlocking {
        val scoreRepository = mockk<ScoreRepository>()
        coEvery { scoreRepository.saveScore(any(), any()) } returns Unit
        val saveScoreUseCase = SaveScoreUseCase(scoreRepository)

        saveScoreUseCase("Player1", -1)

        coVerify(exactly = 0) { scoreRepository.saveScore(any(), any()) }
    }

    @Test
    fun `when saving score with blank name should not call repository`() = runBlocking {
        val scoreRepository = mockk<ScoreRepository>()
        coEvery { scoreRepository.saveScore(any(), any()) } returns Unit
        val saveScoreUseCase = SaveScoreUseCase(scoreRepository)

        saveScoreUseCase("   ", 100)

        coVerify(exactly = 0) { scoreRepository.saveScore(any(), any()) }
    }

    @Test
    fun `when saving score with zero score should call repository once`() = runBlocking {
        val scoreRepository = mockk<ScoreRepository>()
        coEvery { scoreRepository.saveScore(any(), any()) } returns Unit
        val saveScoreUseCase = SaveScoreUseCase(scoreRepository)

        saveScoreUseCase("Player1", 0)

        coVerify(exactly = 1) { scoreRepository.saveScore("Player1", 0) }
    }
}