package com.example.simplerunnerapk.domain.usecase

import com.example.simplerunnerapk.domain.repository.ScoreRepository
import javax.inject.Inject

class SaveScoreUseCase @Inject constructor(
    private val scoreRepository: ScoreRepository
) {
    suspend operator fun invoke(name: String, score: Int) {
        if (name.isNotBlank() && score >= 0) {
            scoreRepository.saveScore(name, score)
        }
    }
}