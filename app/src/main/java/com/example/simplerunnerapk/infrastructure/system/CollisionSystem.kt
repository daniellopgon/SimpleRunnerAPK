package com.example.simplerunnerapk.infrastructure.system

import com.example.simplerunnerapk.config.GameConstants
import com.example.simplerunnerapk.presentation.game.GameActivity
import com.example.simplerunnerapk.infrastructure.engine.EntityManager

class CollisionSystem(
    private val activity: GameActivity,
    private val entityManager: EntityManager
) {
    private var score = 0

    fun update() {
        val player = entityManager.getPlayer() ?: return

        entityManager.getCollidedObstacle(player, GameConstants.OBSTACLE_COLLISION_RADIUS)?.let {
            entityManager.removeObstacle(it)
            activity.runOnUiThread { activity.display?.removeView(it.view) }
            activity.runOnUiThread { activity.showScoreDialog(score) }
        }

        entityManager.getCollidedCoin(player, GameConstants.COIN_COLLISION_RADIUS)?.let {
            entityManager.removeCoin(it)
            activity.runOnUiThread { activity.display?.removeView(it.view) }
            score++
            activity.runOnUiThread { activity.scoreDisplay?.text = score.toString() }
        }
    }

    fun getScore(): Int = score
}