package com.example.simplerunnerapk.infrastructure.engine

import com.example.simplerunnerapk.infrastructure.entity.CoinEntity
import com.example.simplerunnerapk.infrastructure.entity.ObstacleEntity
import com.example.simplerunnerapk.infrastructure.entity.PlayerEntity

class EntityManager {
    private val players = mutableListOf<PlayerEntity>()
    private val obstacles = mutableListOf<ObstacleEntity>()
    private val coins = mutableListOf<CoinEntity>()

    fun addPlayer(entity: PlayerEntity) {
        players.add(entity)
    }

    fun addObstacle(entity: ObstacleEntity) {
        obstacles.add(entity)
    }

    fun addCoin(entity: CoinEntity) {
        coins.add(entity)
    }

    fun removeObstacle(entity: ObstacleEntity) {
        obstacles.remove(entity)
    }

    fun removeCoin(entity: CoinEntity) {
        coins.remove(entity)
    }

    fun getPlayer(): PlayerEntity? = players.firstOrNull()

    fun getObstacles(): List<ObstacleEntity> = obstacles

    fun getCoins(): List<CoinEntity> = coins

    fun getCollidedObstacle(player: PlayerEntity, radius: Int): ObstacleEntity? {
        return obstacles.find {
            Math.abs(player.model.x - it.model.x) <= radius &&
                    Math.abs(player.model.y - it.model.y) <= radius
        }
    }

    fun getCollidedCoin(player: PlayerEntity, radius: Int): CoinEntity? {
        return coins.find {
            Math.abs(player.model.x - it.model.x) <= radius &&
                    Math.abs(player.model.y - it.model.y) <= radius
        }
    }
}