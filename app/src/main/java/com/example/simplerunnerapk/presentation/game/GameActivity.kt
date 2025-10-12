package com.example.simplerunnerapk.presentation.game

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.util.DisplayMetrics
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.lifecycle.lifecycleScope
import com.example.simplerunnerapk.R
import com.example.simplerunnerapk.domain.usecase.SaveScoreUseCase
import com.example.simplerunnerapk.infrastructure.engine.GameEngine
import com.example.simplerunnerapk.infrastructure.engine.InputHandler
import com.example.simplerunnerapk.presentation.scoreboard.ScoreboardActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class GameActivity : AppCompatActivity() {
    var display: ConstraintLayout? = null
    var scoreDisplay: TextView? = null
    @Inject lateinit var saveScoreUseCase: SaveScoreUseCase
    @Inject lateinit var gameEngine: GameEngine
    @Inject lateinit var inputHandler: InputHandler

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        display = findViewById(R.id.gameDisplay)
        scoreDisplay = findViewById(R.id.scr)
        val displayMetrics = DisplayMetrics()
        windowManager.defaultDisplay.getMetrics(displayMetrics)

        gameEngine.setScreenDimensions(displayMetrics.widthPixels, displayMetrics.heightPixels)
        gameEngine.start()

        val gamePrompt = findViewById<Button>(R.id.gamePrompt)
        inputHandler.setupInput(gamePrompt)

        val bgScroll = AnimationUtils.loadAnimation(this, R.anim.bg_scroll)
        findViewById<ImageView>(R.id.bg).startAnimation(bgScroll)
    }

    fun showScoreDialog(score: Int) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Record Score?")

        val input = EditText(this).apply {
            hint = "Enter Name"
            inputType = InputType.TYPE_CLASS_TEXT
        }
        builder.setView(input)

        builder.setPositiveButton("OK") { _, _ ->
            lifecycleScope.launch {
                saveScoreUseCase(input.text.toString(), score)
                val intent = Intent(this@GameActivity, ScoreboardActivity::class.java)
                startActivity(intent)
                endSession()
            }
        }
        builder.setNegativeButton("Cancel") { dialog, _ ->
            dialog.cancel()
            endSession()
        }
        builder.show()
    }

    fun endSession() {
        finish()
    }
}