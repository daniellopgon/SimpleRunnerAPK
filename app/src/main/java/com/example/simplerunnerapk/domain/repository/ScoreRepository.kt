package com.example.simplerunnerapk.domain.repository

import com.example.simplerunnerapk.domain.model.ScoreModel
import kotlinx.coroutines.flow.Flow

interface ScoreRepository {
    suspend fun saveScore(name: String, score: Int)
    fun getScores(): Flow<List<ScoreModel>>
}