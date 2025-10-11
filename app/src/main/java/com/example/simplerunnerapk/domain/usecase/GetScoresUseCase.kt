package com.example.simplerunnerapk.domain.usecase

import com.example.simplerunnerapk.domain.model.ScoreModel
import com.example.simplerunnerapk.domain.repository.ScoreRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetScoresUseCase @Inject constructor(
    private val scoreRepository: ScoreRepository
) {
    operator fun invoke(): Flow<List<ScoreModel>> {
        return scoreRepository.getScores()
    }
}