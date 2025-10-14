package com.example.simplerunnerapk.infrastructure.engine

import android.widget.ImageView
import com.bumptech.glide.Glide
import com.example.simplerunnerapk.config.GameConstants
import com.example.simplerunnerapk.presentation.game.GameActivity
import com.example.simplerunnerapk.domain.model.PlayerModel
import com.example.simplerunnerapk.infrastructure.entity.PlayerEntity
import com.example.simplerunnerapk.R
import com.example.simplerunnerapk.infrastructure.system.CollisionSystem
import com.example.simplerunnerapk.infrastructure.system.MovementSystem
import com.example.simplerunnerapk.infrastructure.system.ScoreSystem
import com.example.simplerunnerapk.infrastructure.system.SpawnSystem
import kotlinx.coroutines.*

class GameEngine(
    private val activity: GameActivity,
    private val entityManager: EntityManager,
    private val spawnSystem: SpawnSystem,
    private val collisionSystem: CollisionSystem,
    private val movementSystem: MovementSystem,
    private val scoreSystem: ScoreSystem
) {
    private var gameJob: Job? = null
    private var gameCounter = 0
    private var screenWidth = 0

    fun start() {
        gameJob = CoroutineScope(Dispatchers.Default).launch {
            addPlayer()
            while (isActive) {
                gameCounter++
                if (gameCounter % GameConstants.GAME_SPEED == 0) {
                    gameCounter = 0
                    update()
                    withContext(Dispatchers.Main) {
                        updateUI()
                    }
                }
                delay(GameConstants.GAME_LOOP_DELAY_MS)
            }
        }
    }

    fun stop() {
        gameJob?.cancel()
    }

    private fun addPlayer() {
        val playerView = ImageView(activity)
        activity.runOnUiThread {
            Glide.with(activity).load(R.drawable.burglar).into(playerView)
            activity.display?.addView(playerView)
            playerView.layoutParams.width = GameConstants.PLAYER_SIZE
            playerView.layoutParams.height = GameConstants.PLAYER_SIZE
            playerView.x = GameConstants.PLAYER_INITIAL_X
            playerView.y = GameConstants.PLAYER_INITIAL_Y
        }
        entityManager.addPlayer(
            PlayerEntity(
                playerView,
                PlayerModel(
                    GameConstants.PLAYER_INITIAL_X,
                    GameConstants.PLAYER_INITIAL_Y,
                    GameConstants.PLAYER_JUMP_HEIGHT,
                    false
                )
            )
        )
    }

    private fun update() {
        spawnSystem.update()
        movementSystem.update()
        collisionSystem.update()
        scoreSystem.updateScore(collisionSystem.getScore())
    }

    private fun updateUI() {
        entityManager.getPlayer()?.let { it.view.x = it.model.x; it.view.y = it.model.y }
        entityManager.getObstacles().forEach { it.view.x = it.model.x; it.view.y = it.model.y }
        entityManager.getCoins().forEach { it.view.x = it.model.x; it.view.y = it.model.y }
    }

    fun setScreenDimensions(width: Int, height: Int) {
        screenWidth = width
        spawnSystem.setScreenWidth(width)
    }

    fun inputDown() {
        entityManager.getPlayer()?.let {
            it.model = it.model.copy(isJumping = true)
        }
    }

    fun inputUp() {
        entityManager.getPlayer()?.let {
            it.model = it.model.copy(isJumping = false)
        }
    }
}