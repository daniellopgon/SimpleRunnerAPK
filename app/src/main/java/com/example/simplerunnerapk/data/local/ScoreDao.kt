package com.example.simplerunnerapk.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ScoreDao {
    @Insert
    suspend fun insertScore(score: ScoreEntity)

    @Query("SELECT * FROM scoreboard ORDER BY score DESC")
    fun getAllScores(): Flow<List<ScoreEntity>>
}