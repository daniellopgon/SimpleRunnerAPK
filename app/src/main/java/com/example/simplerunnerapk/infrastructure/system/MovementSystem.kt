package com.example.simplerunnerapk.infrastructure.system

import com.example.simplerunnerapk.config.GameConstants
import com.example.simplerunnerapk.presentation.game.GameActivity
import com.example.simplerunnerapk.infrastructure.engine.EntityManager

class MovementSystem(
    private val activity: GameActivity,
    private val entityManager: EntityManager
) {
    fun update() {
        updatePlayerPosition()
        updateObstaclePositions()
        updateCoinPositions()
    }

    private fun updatePlayerPosition() {
        entityManager.getPlayer()?.let { player ->
            val model = player.model
            if (model.isJumping) {
                if (Math.abs(player.view.y - GameConstants.PLAYER_INITIAL_Y) >= GameConstants.PLAYER_JUMP_HEIGHT) {
                    player.model = model.copy(isJumping = false)
                } else {
                    player.view.y -= 1f
                }
            } else if (player.view.y < GameConstants.PLAYER_INITIAL_Y) {
                player.view.y += 1f
            }
            player.model = player.model.copy(y = player.view.y)
        }
    }

    private fun updateObstaclePositions() {
        entityManager.getObstacles().forEach { obstacle ->
            if (obstacle.model.x > 0) {
                obstacle.model = obstacle.model.copy(x = obstacle.model.x - 1)
                obstacle.view.x = obstacle.model.x
            } else {
                entityManager.removeObstacle(obstacle)
                activity.runOnUiThread { activity.display?.removeView(obstacle.view) }
            }
        }
    }

    private fun updateCoinPositions() {
        entityManager.getCoins().forEach { coin ->
            if (coin.model.x > 0) {
                coin.model = coin.model.copy(x = coin.model.x - 1)
                coin.view.x = coin.model.x
            } else {
                entityManager.removeCoin(coin)
                activity.runOnUiThread { activity.display?.removeView(coin.view) }
            }
        }
    }
}