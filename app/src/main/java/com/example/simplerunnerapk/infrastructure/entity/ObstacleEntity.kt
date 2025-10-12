package com.example.simplerunnerapk.infrastructure.entity

import android.widget.ImageView
import com.example.simplerunnerapk.domain.model.ObstacleModel

data class ObstacleEntity(
    val view: ImageView,
    var model: ObstacleModel
)