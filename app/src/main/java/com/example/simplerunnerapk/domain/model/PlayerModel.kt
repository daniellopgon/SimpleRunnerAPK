package com.example.simplerunnerapk.domain.model

import android.content.Context
import android.widget.ImageView
import com.example.simplerunnerapk.presentation.game.GameEntity

class PlayerModel(context: Context) : GameEntity(context) {
    override val view: ImageView = ImageView(context)

    var isJumping: Boolean = false
    var jumpHeight: Int = 200
    var jumpSpeed: Int = 5
    var fallSpeed: Int = 5

    private var initialY: Float = 0f

    fun initialize(startX: Float, startY: Float, size: Int) {
        x = startX
        y = startY
        initialY = startY
        width = size
        height = size

        view.layoutParams = android.view.ViewGroup.LayoutParams(width, height)
    }

    override fun update() {
        if (isJumping) {
            if (Math.abs(y - initialY) >= jumpHeight) {
                isJumping = false
            } else {
                y -= jumpSpeed
            }
        } else {
            if (y >= initialY) {
                y = initialY
            } else {
                y += fallSpeed
            }
        }
        updateVisualPosition()
    }

    fun jump() {
        isJumping = true
    }

    fun stopJump() {
        isJumping = false
    }
}