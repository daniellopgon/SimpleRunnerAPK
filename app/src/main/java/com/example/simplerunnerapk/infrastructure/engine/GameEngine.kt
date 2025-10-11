package com.example.simplerunnerapk.infrastructure.engine

import android.app.AlertDialog
import android.text.InputType
import android.widget.EditText
import com.example.simplerunnerapk.infrastructure.system.CollisionSystem
import com.example.simplerunnerapk.infrastructure.system.ScoreSystem
import com.example.simplerunnerapk.infrastructure.system.SpawnSystem
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class GameEngine(private val g: Game) : ScoreSystem.ScoreListener {

    private val gameScope = CoroutineScope(Dispatchers.Default + SupervisorJob())
    private var gameJob: Job? = null

    private var gameLoop = true
    private var screenWidth = 0
    private var screenHeight = 0

    private val GAME_SPEED = 20L
    private var gameCounter = 0

    private val PLAYER_X = 250f
    private val PLAYER_Y = 500f
    private val PLAYER_SIZE = 400

    private lateinit var entityManager: EntityManager
    private lateinit var collisionDetector: CollisionSystem
    private lateinit var spawnController: SpawnSystem
    private lateinit var scoreManager: ScoreSystem


    fun start() {
        entityManager = EntityManager(g, g.display!!)
        collisionDetector = CollisionSystem()
        scoreManager = ScoreSystem(g.scoreDisplay)
        scoreManager.addListener(this)

        spawnController = SpawnSystem(
            entityManager = entityManager,
            screenWidth = screenWidth,
            baseY = PLAYER_Y.toInt()
        )

        gameScope.launch {
            entityManager.createPlayer(PLAYER_X, PLAYER_Y, PLAYER_SIZE)
            startGameLoop()
        }
    }

    private suspend fun startGameLoop() {
        gameJob = gameScope.launch {
            while (gameLoop && isActive) {
                gameCounter++

                spawnController.update()

                entityManager.updateAll(screenWidth)

                entityManager.player?.let { player ->
                    collisionDetector.checkObstacleCollision(
                        player,
                        entityManager.getObstacles()
                    )?.let {
                        handleGameOver()
                    }

                    collisionDetector.checkCoinCollection(
                        player,
                        entityManager.getCoins()
                    )?.let { coin ->
                        handleCoinCollection(coin)
                    }
                }

                delay(GAME_SPEED)
            }

            recordScore()
        }
    }

    private suspend fun handleCoinCollection(coin: com.example.simplerunnerapk.entities.Money) {
        entityManager.collectMoney(coin)
        scoreManager.addPoints(1)
    }

    private fun handleGameOver() {
        gameLoop = false
        println("Game Over!")
    }

    fun stop() {
        gameLoop = false
        gameJob?.cancel()
        gameScope.cancel()
        scoreManager.removeListener(this)
    }

    fun inputDown() {
        entityManager.player?.jump()
    }

    fun inputUp() {
        entityManager.player?.stopJump()
    }

    fun endGame() {
        gameLoop = false
    }

    private suspend fun recordScore() {
        withContext(Dispatchers.Main) {
            if (scoreManager.getCurrentScore() compareTo 0) {
                showScoreDialog()
            } else {
                g.endSession()
            }
        }
    }

    private fun showScoreDialog() {
        val builder = AlertDialog.Builder(g)
        builder.setTitle("Record Score?")

        val inPName = EditText(g)
        inPName.hint = "Enter Name"
        inPName.inputType = InputType.TYPE_CLASS_TEXT
        builder.setView(inPName)

        builder.setPositiveButton("OK") { _, _ ->
            gameScope.launch(Dispatchers.IO) {
                g.recordScore(
                    inPName.text.toString(),
                    scoreManager.getCurrentScore()
                )
                withContext(Dispatchers.Main) {
                    g.endSession()
                }
            }
        }

        builder.setNegativeButton("Cancel") { dialog, _ ->
            dialog.cancel()
            g.endSession()
        }

        builder.show()
    }

    fun setScreenDimensions(width: Int, height: Int) {
        screenWidth = width
        screenHeight = height
    }

    override fun onScoreChanged(newScore: Int) {
        println("Score changed: $newScore")
    }

    override fun onMilestoneReached(milestone: Int) {
        println("Milestone reached: $milestone")
        spawnController.increaseDifficulty()
    }
}