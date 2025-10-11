package com.example.simplerunnerapk.infrastructure.system

import kotlin.random.Random

class SpawnSystem(
    private val entityManager: EntityManager,
    private val screenWidth: Int,
    private val baseY: Int
) {
    private var spawnCounter = 0
    private val SPAWN_INTERVAL = 25
    private val MAX_OBSTACLES = 3
    private val MAX_COINS = 2
    private val OBSTACLE_SIZE = 250
    private val COIN_SIZE = 250
    private var obstacleSpawnChance = 40
    private var coinSpawnChance = 30


    suspend fun update() {
        spawnCounter++

        if (spawnCounter >= SPAWN_INTERVAL) {
            spawnCounter = 0
            trySpawnEntities()
        }
    }
    private suspend fun trySpawnEntities() {
        if (entityManager.getObstacleCount() > 0 &&
            entityManager.getCoinCount() < MAX_COINS) {
            if (Random.Default.nextInt(0, 100) < coinSpawnChance) {
                spawnCoin()
            }
        }

        if (entityManager.getObstacleCount() < MAX_OBSTACLES) {
            if (Random.Default.nextInt(0, 100) < obstacleSpawnChance) {
                spawnObstacle()
            }
        }
    }

    private suspend fun spawnObstacle() {
        entityManager.createObstacle(
            x = screenWidth,
            y = baseY,
            size = OBSTACLE_SIZE
        )
    }

    private suspend fun spawnCoin() {
        val randomYOffset = Random.Default.nextInt(-150, 150)
        entityManager.createMoney(
            x = screenWidth,
            y = baseY + randomYOffset,
            size = COIN_SIZE
        )
    }

    fun increaseDifficulty() {
        obstacleSpawnChance = (obstacleSpawnChance + 5).coerceAtMost(70)
        coinSpawnChance = (coinSpawnChance + 3).coerceAtMost(50)
    }

    fun resetDifficulty() {
        obstacleSpawnChance = 40
        coinSpawnChance = 30
        spawnCounter = 0
    }
}