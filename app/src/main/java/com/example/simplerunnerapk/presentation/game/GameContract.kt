package com.example.simplerunnerapk.presentation.game

interface GameContract {
    interface View {
        fun updateScore(score: Int)
        fun showScoreDialog(score: Int)
        fun endSession()
    }

    interface Presenter {
        fun startGame()
        fun handleInputDown()
        fun handleInputUp()
    }
}