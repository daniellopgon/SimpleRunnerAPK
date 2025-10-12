package com.example.simplerunnerapk.infrastructure.system

import android.widget.ImageView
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
    private val SPAWN_SPEED = 25
    private val OBS_SIZES = 250
    private val MON_SIZES = 250
    private val OBS_LIMIT = 1
    private val MON_LIMIT = 1
    private var screenWidth = 0

    fun update() {
        spawnCounter++
        if (spawnCounter % SPAWN_SPEED == 0) {
            spawnCounter = 0
            if (entityManager.getObstacles().size < OBS_LIMIT && Random.nextInt(100) > 90) {
                spawnObstacle()
            }
            if (entityManager.getCoins().size < MON_LIMIT && Random.nextInt(100) > 90) {
                spawnCoin()
            }
        }
    }

    private fun spawnObstacle() {
        val obstacleView = ImageView(activity)
        activity.runOnUiThread {
            obstacleView.setImageResource(R.drawable.obstacle)
            activity.display?.addView(obstacleView)
            obstacleView.layoutParams.width = OBS_SIZES
            obstacleView.layoutParams.height = OBS_SIZES
        }
        entityManager.addObstacle(ObstacleEntity(obstacleView, ObstacleModel(screenWidth.toFloat(), 500f)))
    }

    private fun spawnCoin() {
        val coinView = ImageView(activity)
        activity.runOnUiThread {
            Glide.with(activity).load(R.drawable.money).into(coinView)
            activity.display?.addView(coinView)
            coinView.layoutParams.width = MON_SIZES
            coinView.layoutParams.height = MON_SIZES
        }
        entityManager.addCoin(CoinEntity(coinView, CoinModel(screenWidth.toFloat(), 500f)))
    }

    fun setScreenWidth(width: Int) {
        screenWidth = width
    }
}