package com.example.simplerunnerapk.presentation.scoreboard

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TableLayout
import android.widget.TableRow
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.simplerunnerapk.R
import com.example.simplerunnerapk.data.local.DBHelper

class ScoreboardActivity : AppCompatActivity() {
    val db = DBHelper(this, null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_scoreboard)
        val scoreBoard = findViewById<TableLayout>(R.id.scoreBoard);
        refreshScoreboard(scoreBoard)

        findViewById<Button>(R.id.btnRetr).setOnClickListener {
            val intent = Intent(this, Game::class.java);
            startActivity(intent);
            finish()
        }
        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }
    }

    var scoreRows = arrayListOf<TableRow>();
    @SuppressLint("Range")
    fun refreshScoreboard(scoreboard : TableLayout){
        for(r in scoreRows)
        {
            scoreboard.removeView(r)
        }

        val cursor = db.getScores()
        cursor!!.moveToFirst()

        var tableRow = TableRow(this)
        var rowCols = LinearLayout(this)
        var nameCol = TextView(this)
        var scoreCol = TextView(this)
        rowCols.orientation = LinearLayout.HORIZONTAL;

        if(cursor.count>0){
            nameCol.text = cursor.getString(cursor.getColumnIndex(DBHelper.Companion.NAME_COl))
            scoreCol.text = cursor.getString(cursor.getColumnIndex(DBHelper.Companion.SCORE_COL))
        }

        rowCols.addView(nameCol)
        rowCols.addView(scoreCol)
        tableRow.addView(rowCols)

        scoreRows.add(tableRow)
        scoreboard.addView(tableRow)

        while(cursor.moveToNext()){
            tableRow = TableRow(this)
            rowCols = LinearLayout(this)
            nameCol = TextView(this)
            scoreCol = TextView(this)
            rowCols.orientation = LinearLayout.HORIZONTAL;

            nameCol.text = cursor.getString(cursor.getColumnIndex(DBHelper.Companion.NAME_COl))
            scoreCol.text = cursor.getString(cursor.getColumnIndex(DBHelper.Companion.SCORE_COL))
            rowCols.addView(nameCol)
            rowCols.addView(scoreCol)
            tableRow.addView(rowCols)

            scoreRows.add(tableRow)
            scoreboard.addView(tableRow)
        }
        cursor.close()
    }
}