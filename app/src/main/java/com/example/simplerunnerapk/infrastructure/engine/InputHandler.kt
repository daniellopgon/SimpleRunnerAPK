package com.example.simplerunnerapk.infrastructure.engine

import android.view.MotionEvent
import android.widget.Button

class InputHandler(
    private val gameEngine: GameEngine
) {
    fun setupInput(button: Button) {
        button.setOnTouchListener { _, motionEvent ->
            when (motionEvent.action) {
                MotionEvent.ACTION_DOWN -> {
                    println("input ON")
                    gameEngine.inputDown()
                }
                MotionEvent.ACTION_UP -> {
                    println("input OFF")
                    gameEngine.inputUp()
                }
            }
            true
        }
    }
}