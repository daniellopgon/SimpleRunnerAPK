package com.example.simplerunnerapk.presentation.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.simplerunnerapk.domain.usecase.SaveScoreUseCase
import com.example.simplerunnerapk.infrastructure.engine.GameEngine
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GameViewModel @Inject constructor(
    private val gameEngine: GameEngine,
    private val saveScoreUseCase: SaveScoreUseCase
) : ViewModel() {

    private val _gameScore = MutableStateFlow(0)
    val gameScore: StateFlow<Int> = _gameScore

    private val _gameEnded = MutableStateFlow(false)
    val gameEnded: StateFlow<Boolean> = _gameEnded

    fun startGame(screenWidth: Int, screenHeight: Int) {
        gameEngine.setScreenDimensions(screenWidth, screenHeight)
        gameEngine.start()
    }

    fun handleInputDown() {
        gameEngine.inputDown()
    }

    fun handleInputUp() {
        gameEngine.inputUp()
    }

    fun endGameAndSaveScore(playerName: String, score: Int) {
        viewModelScope.launch {
            saveScoreUseCase(playerName, score)
            _gameEnded.value = true
        }
    }

    fun updateScore(score: Int) {
        _gameScore.value = score
    }

    fun resetGame() {
        _gameScore.value = 0
        _gameEnded.value = false
    }

    override fun onCleared() {
        super.onCleared()
        gameEngine.stop()
    }
}