import androidx.constraintlayout.widget.ConstraintLayout
import com.example.simplerunnerapk.config.GameConstants
import com.example.simplerunnerapk.infrastructure.engine.EntityManager

class CollisionSystem(
    private val entityManager: EntityManager
) {
    private var score = 0
    private var onGameOver: ((Int) -> Unit)? = null
    private var onScoreUpdate: ((Int) -> Unit)? = null

    fun setCallbacks(onGameOver: (Int) -> Unit, onScoreUpdate: (Int) -> Unit) {
        this.onGameOver = onGameOver
        this.onScoreUpdate = onScoreUpdate
    }

    fun update(display: ConstraintLayout?) {
        val player = entityManager.getPlayer() ?: return

        entityManager.getCollidedObstacle(player, GameConstants.OBSTACLE_COLLISION_RADIUS)?.let {
            entityManager.removeObstacle(it)
            display?.removeView(it.view)
            onGameOver?.invoke(score)
        }

        entityManager.getCollidedCoin(player, GameConstants.COIN_COLLISION_RADIUS)?.let {
            entityManager.removeCoin(it)
            display?.removeView(it.view)
            score++
            onScoreUpdate?.invoke(score)
        }
    }

    fun getScore(): Int = score
}