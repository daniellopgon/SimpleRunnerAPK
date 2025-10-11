package com.example.simplerunnerapk.data.repository

import com.example.simplerunnerapk.data.local.ScoreDao
import com.example.simplerunnerapk.data.local.ScoreEntity
import com.example.simplerunnerapk.domain.model.ScoreModel
import com.example.simplerunnerapk.domain.repository.ScoreRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ScoreRepositoryImpl @Inject constructor(
    private val scoreDao: ScoreDao
) : ScoreRepository {

    override suspend fun saveScore(name: String, score: Int) {
        scoreDao.insertScore(ScoreEntity(name = name, score = score))
    }

    override fun getScores(): Flow<List<ScoreModel>> {
        return scoreDao.getAllScores().map { entities ->
            entities.map { ScoreModel(id = it.id, name = it.name, score = it.score) }
        }
    }
}