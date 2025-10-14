import android.content.Context
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import com.bumptech.glide.Glide
import com.example.simplerunnerapk.R
import com.example.simplerunnerapk.config.GameConstants
import com.example.simplerunnerapk.domain.model.PlayerModel
import com.example.simplerunnerapk.infrastructure.engine.EntityManager
import com.example.simplerunnerapk.infrastructure.entity.PlayerEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class GameEngine(
    private val entityManager: EntityManager,
    private val spawnSystem: SpawnSystem,
    private val collisionSystem: CollisionSystem,
    private val movementSystem: MovementSystem,
    private val scoreSystem: ScoreSystem
) {
    private var gameJob: Job? = null
    private var gameCounter = 0
    private var context: Context? = null
    private var display: ConstraintLayout? = null

    fun initialize(context: Context, display: ConstraintLayout) {
        this.context = context
        this.display = display
        spawnSystem.setContext(context, display)
    }

    fun setCallbacks(
        onGameOver: (Int) -> Unit,
        onScoreUpdate: (Int) -> Unit
    ) {
        collisionSystem.setCallbacks(onGameOver, onScoreUpdate)
        scoreSystem.setCallback(onScoreUpdate)
    }

    fun start() {
        gameJob = CoroutineScope(Dispatchers.Default).launch {
            addPlayer()
            while (isActive) {
                gameCounter++
                if (gameCounter % GameConstants.GAME_SPEED == 0) {
                    gameCounter = 0
                    update()
                    withContext(Dispatchers.Main) {
                        updateUI()
                    }
                }
                delay(GameConstants.GAME_LOOP_DELAY_MS)
            }
        }
    }

    fun stop() {
        gameJob?.cancel()
    }

    private suspend fun addPlayer() {
        val ctx = context ?: return
        val playerView = ImageView(ctx)

        withContext(Dispatchers.Main) {
            Glide.with(ctx).load(R.drawable.burglar).into(playerView)
            display?.addView(playerView)
            playerView.layoutParams.width = GameConstants.PLAYER_SIZE
            playerView.layoutParams.height = GameConstants.PLAYER_SIZE
            playerView.x = GameConstants.PLAYER_INITIAL_X
            playerView.y = GameConstants.PLAYER_INITIAL_Y
        }

        entityManager.addPlayer(
            PlayerEntity(
                playerView,
                PlayerModel(
                    GameConstants.PLAYER_INITIAL_X,
                    GameConstants.PLAYER_INITIAL_Y,
                    GameConstants.PLAYER_JUMP_HEIGHT,
                    false
                )
            )
        )
    }

    private fun update() {
        spawnSystem.update()
        movementSystem.update(display)
        collisionSystem.update(display)
        scoreSystem.updateScore(collisionSystem.getScore())
    }

    private fun updateUI() {
        entityManager.getPlayer()?.let { it.view.x = it.model.x; it.view.y = it.model.y }
        entityManager.getObstacles().forEach { it.view.x = it.model.x; it.view.y = it.model.y }
        entityManager.getCoins().forEach { it.view.x = it.model.x; it.view.y = it.model.y }
    }

    fun setScreenDimensions(width: Int, height: Int) {
        spawnSystem.setScreenWidth(width)
    }

    fun inputDown() {
        entityManager.getPlayer()?.let {
            it.model = it.model.copy(isJumping = true)
        }
    }

    fun inputUp() {
        entityManager.getPlayer()?.let {
            it.model = it.model.copy(isJumping = false)
        }
    }
}