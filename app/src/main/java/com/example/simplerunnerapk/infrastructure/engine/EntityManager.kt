package com.example.simplerunnerapk.infrastructure.engine

import android.content.Context
import android.view.ViewGroup
import com.bumptech.glide.Glide
import com.example.simplerunnerapk.R
import com.example.simplerunnerapk.domain.model.CoinModel
import com.example.simplerunnerapk.domain.model.ObstacleModel
import com.example.simplerunnerapk.domain.model.PlayerModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class EntityManager(
    private val context: Context,
    private val container: ViewGroup
) {
    private val obstacles = mutableListOf<ObstacleModel>()
    private val coins = mutableListOf<CoinModel>()

    var player: PlayerModel? = null
        private set

    private val obstaclePool = mutableListOf<ObstacleModel>()
    private val coinPool = mutableListOf<CoinModel>()


    suspend fun createPlayer(x: Float, y: Float, size: Int) {
        withContext(Dispatchers.Main) {
            val p = PlayerModel(context)
            p.initialize(x, y, size)

            Glide.with(context)
                .load(R.drawable.burglar)
                .into(p.view)

            container.addView(p.view)
            player = p
        }
    }


    suspend fun createObstacle(x: Int, y: Int, size: Int) {
        withContext(Dispatchers.Main) {
            val obstacle = if (obstaclePool.isNotEmpty()) {
                obstaclePool.removeAt(0).apply {
                    isActive = true
                }
            } else {
                ObstacleModel(context).apply {
                    view.setImageResource(R.drawable.obstacle)
                }
            }

            obstacle.initialize(x, y, size)

            if (obstacle.view.parent == null) {
                container.addView(obstacle.view)
            }

            obstacles.add(obstacle)
        }
    }

    suspend fun createMoney(x: Int, y: Int, size: Int) {
        withContext(Dispatchers.Main) {
            val coin = if (coinPool.isNotEmpty()) {
                coinPool.removeAt(0).apply {
                    isActive = true
                }
            } else {
                CoinModel(context).apply {
                    Glide.with(context)
                        .load(R.drawable.money)
                        .into(view)
                }
            }

            coin.initialize(x, y, size)

            if (coin.view.parent == null) {
                container.addView(coin.view)
            }

            coins.add(coin)
        }
    }

    fun updateAll(screenWidth: Int) {
        player?.update()

        val inactiveObstacles = mutableListOf<ObstacleModel>()
        obstacles.forEach { obstacle ->
            obstacle.update()
            if (obstacle.isOffScreen(screenWidth)) {
                inactiveObstacles.add(obstacle)
            }
        }

        val inactiveCoins = mutableListOf<CoinModel>()
        coins.forEach { coin ->
            coin.update()
            if (coin.isOffScreen(screenWidth)) {
                inactiveCoins.add(coin)
            }
        }

        inactiveObstacles.forEach { removeObstacle(it) }
        inactiveCoins.forEach { removeMoney(it) }
    }

    private fun removeObstacle(obstacle: ObstacleModel) {
        obstacles.remove(obstacle)
        obstacle.destroy()

        if (obstaclePool.size < 10) {
            obstaclePool.add(obstacle)
        } else {
            container.post {
                container.removeView(obstacle.view)
            }
        }
    }

    private fun removeMoney(coin: CoinModel) {
        coins.remove(coin)
        coin.destroy()

        if (coinPool.size < 10) {
            coinPool.add(coin)
        } else {
            container.post {
                container.removeView(coin.view)
            }
        }
    }

    suspend fun collectMoney(coin: CoinModel) {
        withContext(Dispatchers.Main) {
            removeMoney(coin)
        }
    }

    suspend fun clearAll() {
        withContext(Dispatchers.Main) {
            obstacles.forEach { container.removeView(it.view) }
            coins.forEach { container.removeView(it.view) }
            player?.let { container.removeView(it.view) }

            obstacles.clear()
            coins.clear()
            obstaclePool.clear()
            coinPool.clear()
            player = null
        }
    }

    fun getObstacles(): List<ObstacleModel> = obstacles.toList()
    fun getCoins(): List<CoinModel> = coins.toList()
    fun getObstacleCount(): Int = obstacles.size
    fun getCoinCount(): Int = coins.size
}