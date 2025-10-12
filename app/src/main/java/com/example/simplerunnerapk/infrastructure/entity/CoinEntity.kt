package com.example.simplerunnerapk.infrastructure.entity

import android.widget.ImageView
import com.example.simplerunnerapk.domain.model.CoinModel

data class CoinEntity(
    val view: ImageView,
    var model: CoinModel
)