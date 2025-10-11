package com.example.simplerunnerapk.infrastructure.system

import android.widget.TextView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ScoreSystem(private val scoreDisplay: TextView?) {

    private var currentScore = 0
    private val listeners = mutableListOf<ScoreListener>()

    interface ScoreListener {
        fun onScoreChanged(newScore: Int)
        fun onMilestoneReached(milestone: Int)
    }

    suspend fun addPoints(points: Int) {
        currentScore += points
        updateDisplay()
        notifyListeners()
        checkMilestones()
    }

    private suspend fun updateDisplay() {
        withContext(Dispatchers.Main) {
            scoreDisplay?.text = currentScore.toString()
        }
    }

    private fun notifyListeners() {
        listeners.forEach { it.onScoreChanged(currentScore) }
    }

    private fun checkMilestones() {
        when {
            currentScore % 10 == 0 && currentScore > 0 -> {
                listeners.forEach { it.onMilestoneReached(currentScore) }
            }
        }
    }

    fun addListener(listener: ScoreListener) {
        listeners.add(listener)
    }

    fun removeListener(listener: ScoreListener) {
        listeners.remove(listener)
    }

    fun getCurrentScore(): Int = currentScore

    suspend fun reset() {
        currentScore = 0
        updateDisplay()
    }
}