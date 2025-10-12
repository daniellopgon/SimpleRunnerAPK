package com.example.simplerunnerapk.infrastructure.entity

import android.widget.ImageView
import com.example.simplerunnerapk.domain.model.PlayerModel

data class PlayerEntity(
    val view: ImageView,
    var model: PlayerModel
)