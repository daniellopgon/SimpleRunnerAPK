package com.example.simplerunnerapk.infrastructure.system

import android.widget.ImageView
import com.example.simplerunnerapk.config.GameConstants
import com.example.simplerunnerapk.presentation.game.GameActivity
import com.example.simplerunnerapk.domain.model.CoinModel
import com.example.simplerunnerapk.domain.model.ObstacleModel
import com.example.simplerunnerapk.infrastructure.engine.EntityManager
import com.example.simplerunnerapk.infrastructure.entity.CoinEntity
import com.example.simplerunnerapk.infrastructure.entity.ObstacleEntity
import com.bumptech.glide.Glide
import com.example.simplerunnerapk.R
import kotlin.random.Random

class SpawnSystem(
    private val activity: GameActivity,
    private val entityManager: EntityManager
) {
    private var spawnCounter = 0
    private var screenWidth = 0

    fun update() {
        spawnCounter++
        if (spawnCounter % GameConstants.SPAWN_SPEED == 0) {
            spawnCounter = 0
            if (entityManager.getObstacles().size < GameConstants.OBSTACLE_SPAWN_LIMIT &&
                Random.nextInt(GameConstants.SPAWN_RANDOM_RANGE) > GameConstants.OBSTACLE_SPAWN_CHANCE) {
                spawnObstacle()
            }
            if (entityManager.getCoins().size < GameConstants.COIN_SPAWN_LIMIT &&
                Random.nextInt(GameConstants.SPAWN_RANDOM_RANGE) > GameConstants.COIN_SPAWN_CHANCE) {
                spawnCoin()
            }
        }
    }

    private fun spawnObstacle() {
        val obstacleView = ImageView(activity)
        activity.runOnUiThread {
            obstacleView.setImageResource(R.drawable.obstacle)
            activity.display?.addView(obstacleView)
            obstacleView.layoutParams.width = GameConstants.OBSTACLE_SIZE
            obstacleView.layoutParams.height = GameConstants.OBSTACLE_SIZE
        }
        entityManager.addObstacle(
            ObstacleEntity(obstacleView, ObstacleModel(screenWidth.toFloat(), GameConstants.PLAYER_INITIAL_Y))
        )
    }

    private fun spawnCoin() {
        val coinView = ImageView(activity)
        activity.runOnUiThread {
            Glide.with(activity).load(R.drawable.money).into(coinView)
            activity.display?.addView(coinView)
            coinView.layoutParams.width = GameConstants.COIN_SIZE
            coinView.layoutParams.height = GameConstants.COIN_SIZE
        }
        entityManager.addCoin(
            CoinEntity(coinView, CoinModel(screenWidth.toFloat(), GameConstants.PLAYER_INITIAL_Y))
        )
    }

    fun setScreenWidth(width: Int) {
        screenWidth = width
    }
}