import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.util.DisplayMetrics
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.simplerunnerapk.R
import com.example.simplerunnerapk.infrastructure.engine.InputHandler
import com.example.simplerunnerapk.presentation.scoreboard.ScoreboardActivity
import dagger.hilt.android.AndroidEntryPoint
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@AndroidEntryPoint
class GameActivity : AppCompatActivity() {
    var display: ConstraintLayout? = null
    var scoreDisplay: TextView? = null

    @Inject
    lateinit var gameEngine: GameEngine

    @Inject
    lateinit var inputHandler: InputHandler

    private lateinit var viewModel: GameViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        display = findViewById(R.id.gameDisplay)
        scoreDisplay = findViewById(R.id.scr)

        viewModel = ViewModelProvider(this).get(GameViewModel::class.java)

        gameEngine.initialize(this, display!!)
        gameEngine.setCallbacks(
            onGameOver = { score -> showScoreDialog(score) },
            onScoreUpdate = { score -> scoreDisplay?.text = score.toString() }
        )

        lifecycleScope.launch {
            viewModel.gameEnded.collect { hasEnded ->
                if (hasEnded) {
                    navigateToScoreboard()
                }
            }
        }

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
            viewModel.endGameAndSaveScore(input.text.toString(), score)
        }

        builder.setNegativeButton("Cancel") { dialog, _ ->
            dialog.cancel()
            finish()
        }

        builder.show()
    }

    private fun navigateToScoreboard() {
        val intent = Intent(this, ScoreboardActivity::class.java)
        startActivity(intent)
        finish()
    }

    override fun onDestroy() {
        super.onDestroy()
        gameEngine.stop()
    }
}