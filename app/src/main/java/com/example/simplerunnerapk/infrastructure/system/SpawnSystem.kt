import android.content.Context
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import com.bumptech.glide.Glide
import com.example.simplerunnerapk.R
import com.example.simplerunnerapk.config.GameConstants
import com.example.simplerunnerapk.domain.model.CoinModel
import com.example.simplerunnerapk.domain.model.ObstacleModel
import com.example.simplerunnerapk.infrastructure.engine.EntityManager
import com.example.simplerunnerapk.infrastructure.entity.CoinEntity
import com.example.simplerunnerapk.infrastructure.entity.ObstacleEntity
import kotlin.random.Random

class SpawnSystem(
    private val entityManager: EntityManager
) {
    private var spawnCounter = 0
    private var screenWidth = 0
    private var context: Context? = null
    private var display: ConstraintLayout? = null

    fun setContext(context: Context, display: ConstraintLayout) {
        this.context = context
        this.display = display
    }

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
        val ctx = context ?: return
        val obstacleView = ImageView(ctx)
        obstacleView.setImageResource(R.drawable.obstacle)
        display?.addView(obstacleView)
        obstacleView.layoutParams.width = GameConstants.OBSTACLE_SIZE
        obstacleView.layoutParams.height = GameConstants.OBSTACLE_SIZE

        entityManager.addObstacle(
            ObstacleEntity(
                obstacleView,
                ObstacleModel(screenWidth.toFloat(), GameConstants.PLAYER_INITIAL_Y)
            )
        )
    }

    private fun spawnCoin() {
        val ctx = context ?: return
        val coinView = ImageView(ctx)
        display?.addView(coinView)
        coinView.layoutParams.width = GameConstants.COIN_SIZE
        coinView.layoutParams.height = GameConstants.COIN_SIZE
        Glide.with(ctx).load(R.drawable.money).into(coinView)

        entityManager.addCoin(
            CoinEntity(coinView, CoinModel(screenWidth.toFloat(), GameConstants.PLAYER_INITIAL_Y))
        )
    }

    fun setScreenWidth(width: Int) {
        screenWidth = width
    }
}