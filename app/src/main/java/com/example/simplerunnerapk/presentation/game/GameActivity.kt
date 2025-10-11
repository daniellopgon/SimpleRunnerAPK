package com.example.simplerunnerapk.presentation.game

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.simplerunnerapk.R
import com.example.simplerunnerapk.presentation.scoreboard.ScoreboardActivity

class GameActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toScoreboard = findViewById<Button>(R.id.toScoreboard);
        toScoreboard.setOnClickListener {
            val intent = Intent(this, ScoreboardActivity::class.java);
            startActivity(intent);
        }

        val toStartGame = findViewById<Button>(R.id.toStartGame);
        toStartGame.setOnClickListener {
            val intent = Intent(this, Game::class.java);
            startActivity(intent);
        }
    }
}