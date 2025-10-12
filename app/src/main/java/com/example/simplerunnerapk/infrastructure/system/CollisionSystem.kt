package com.example.simplerunnerapk.infrastructure.system

import com.example.simplerunnerapk.presentation.game.GameActivity
import com.example.simplerunnerapk.infrastructure.engine.EntityManager

class CollisionSystem(
    private val activity: GameActivity,
    private val entityManager: EntityManager
) {
    private val OBS_FAIL_RAD = 10
    private val MON_COLLECT_RAD = 10
    private var score = 0

    fun update() {
        val player = entityManager.getPlayer() ?: return
        entityManager.getCollidedObstacle(player, OBS_FAIL_RAD)?.let {
            entityManager.removeObstacle(it)
            activity.runOnUiThread { activity.display?.removeView(it.view) }
            activity.runOnUiThread { activity.showScoreDialog(score) }
        }
        entityManager.getCollidedCoin(player, MON_COLLECT_RAD)?.let {
            entityManager.removeCoin(it)
            activity.runOnUiThread { activity.display?.removeView(it.view) }
            score++
            activity.runOnUiThread { activity.scoreDisplay?.text = score.toString() }
        }
    }

    fun getScore(): Int = score
}