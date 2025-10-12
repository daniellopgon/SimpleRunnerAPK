package com.example.simplerunnerapk.presentation.scoreboard

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TableLayout
import android.widget.TableRow
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.simplerunnerapk.R
import com.example.simplerunnerapk.domain.model.ScoreModel
import com.example.simplerunnerapk.domain.usecase.GetScoresUseCase
import com.example.simplerunnerapk.presentation.game.GameActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class ScoreboardActivity : AppCompatActivity() {
    @Inject lateinit var getScoresUseCase: GetScoresUseCase
    private val scoreRows = arrayListOf<TableRow>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_scoreboard)

        val scoreBoard = findViewById<TableLayout>(R.id.scoreBoard)
        lifecycleScope.launch {
            getScoresUseCase().collectLatest { scores ->
                refreshScoreboard(scoreBoard, scores)
            }
        }

        findViewById<Button>(R.id.btnRetr).setOnClickListener {
            val intent = Intent(this, GameActivity::class.java)
            startActivity(intent)
            finish()
        }
        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun refreshScoreboard(scoreboard: TableLayout, scores: List<ScoreModel>) {
        scoreRows.forEach { scoreboard.removeView(it) }
        scoreRows.clear()

        scores.forEach { score ->
            val tableRow = TableRow(this)
            val rowCols = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
            }
            val nameCol = TextView(this).apply {
                text = score.name
                setPadding(8, 8, 8, 8)
            }
            val scoreCol = TextView(this).apply {
                text = score.score.toString()
                setPadding(8, 8, 8, 8)
            }
            rowCols.addView(nameCol)
            rowCols.addView(scoreCol)
            tableRow.addView(rowCols)
            scoreRows.add(tableRow)
            scoreboard.addView(tableRow)
        }
    }
}