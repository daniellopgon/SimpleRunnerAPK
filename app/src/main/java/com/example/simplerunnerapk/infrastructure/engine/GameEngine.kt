package com.example.simplerunnerapk.infrastructure.engine

import android.widget.ImageView
import com.bumptech.glide.Glide
import com.example.simplerunnerapk.presentation.game.GameActivity
import com.example.simplerunnerapk.domain.model.PlayerModel
import com.example.simplerunnerapk.infrastructure.entity.PlayerEntity
import com.example.simplerunnerapk.R
import com.example.simplerunnerapk.infrastructure.system.CollisionSystem
import com.example.simplerunnerapk.infrastructure.system.MovementSystem
import com.example.simplerunnerapk.infrastructure.system.ScoreSystem
import com.example.simplerunnerapk.infrastructure.system.SpawnSystem

class GameEngine(
    private val activity: GameActivity,
    private val entityManager: EntityManager,
    private val spawnSystem: SpawnSystem,
    private val collisionSystem: CollisionSystem,
    private val movementSystem: MovementSystem,
    private val scoreSystem: ScoreSystem
) : Thread() {
    private var running = true
    private var gameCounter = 0
    private val GAME_SPEED = 50
    private val PLAYER_SIZES = 400

    override fun run() {
        addPlayer()
        while (running) {
            gameCounter++
            if (gameCounter % GAME_SPEED == 0) {
                gameCounter = 0
                update()
                activity.runOnUiThread {
                    updateUI()
                }
            }
            Thread.sleep(16)
        }
    }

    private fun addPlayer() {
        val playerView = ImageView(activity)
        activity.runOnUiThread {
            Glide.with(activity).load(R.drawable.burglar).into(playerView)
            activity.display?.addView(playerView)
            playerView.layoutParams.width = PLAYER_SIZES
            playerView.layoutParams.height = PLAYER_SIZES
            playerView.x = 250f
            playerView.y = 500f
        }
        entityManager.addPlayer(PlayerEntity(playerView, PlayerModel(250f, 500f, 200, false)))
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