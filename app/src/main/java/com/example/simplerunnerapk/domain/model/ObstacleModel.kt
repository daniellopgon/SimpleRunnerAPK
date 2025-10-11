package com.example.simplerunnerapk.domain.model

import android.content.Context
import android.widget.ImageView
import com.example.simplerunnerapk.presentation.game.GameEntity

class ObstacleModel(context: Context) : GameEntity(context) {
    override val view: ImageView = ImageView(context)

    var speed: Int = 10

    fun initialize(startX: Int, startY: Int, size: Int) {
        x = startX.toFloat()
        y = startY.toFloat()
        width = size
        height = size

        view.layoutParams = android.view.ViewGroup.LayoutParams(width, height)
    }

    override fun update() {
        x -= speed
        updateVisualPosition()
    }
}