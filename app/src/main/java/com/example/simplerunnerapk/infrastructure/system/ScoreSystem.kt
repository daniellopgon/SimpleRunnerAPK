package com.example.simplerunnerapk.infrastructure.system

import com.example.simplerunnerapk.presentation.game.GameActivity

class ScoreSystem(
    private val activity: GameActivity
) {
    fun updateScore(score: Int) {
        activity.runOnUiThread {
            activity.scoreDisplay?.text = score.toString()
        }
    }
}