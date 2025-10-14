package com.example.simplerunnerapk.infrastructure.engine

import GameEngine
import android.annotation.SuppressLint
import android.view.MotionEvent
import android.widget.Button

class InputHandler(
    private val gameEngine: GameEngine
) {
    @SuppressLint("ClickableViewAccessibility")
    fun setupInput(button: Button, onInputChange: (isDown: Boolean) -> Unit = {}) {
        button.setOnTouchListener { _, motionEvent ->
            when (motionEvent.action) {
                MotionEvent.ACTION_DOWN -> {
                    println("input ON")
                    gameEngine.inputDown()
                    onInputChange(true)
                }
                MotionEvent.ACTION_UP -> {
                    println("input OFF")
                    gameEngine.inputUp()
                    onInputChange(false)
                }
            }
            true
        }
    }
}