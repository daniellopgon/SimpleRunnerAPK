package com.example.simplerunnerapk.infrastructure.system

import com.example.simplerunnerapk.domain.model.CoinModel
import com.example.simplerunnerapk.domain.model.ObstacleModel
import com.example.simplerunnerapk.domain.model.PlayerModel
import com.example.simplerunnerapk.presentation.game.GameEntity
import kotlin.math.abs

class CollisionSystem {

    private val OBSTACLE_COLLISION_RADIUS = 100f
    private val COIN_COLLECTION_RADIUS = 100f

    fun checkObstacleCollision(player: PlayerModel, obstacles: List<ObstacleModel>): ObstacleModel? {
        for (obstacle in obstacles) {
            if (checkCircleCollision(
                    player.x, player.y,
                    obstacle.x, obstacle.y,
                    OBSTACLE_COLLISION_RADIUS
                )
            ) {
                return obstacle
            }
        }
        return null
    }

    fun checkCoinCollection(player: PlayerModel, coins: List<CoinModel>): CoinModel? {
        for (coin in coins) {
            if (checkCircleCollision(
                    player.x, player.y,
                    coin.x, coin.y,
                    COIN_COLLECTION_RADIUS
                )
            ) {
                return coin
            }
        }
        return null
    }

    private fun checkCircleCollision(
        x1: Float, y1: Float,
        x2: Float, y2: Float,
        radius: Float
    ): Boolean {
        return abs(x1 - x2) <= radius && abs(y1 - y2) <= radius
    }

    fun checkAABBCollision(entity1: GameEntity, entity2: GameEntity): Boolean {
        val bounds1 = entity1.getBounds()
        val bounds2 = entity2.getBounds()

        return bounds1[0] < bounds2[2] &&
                bounds1[2] > bounds2[0] &&
                bounds1[1] < bounds2[3] &&
                bounds1[3] > bounds2[1]
    }
}