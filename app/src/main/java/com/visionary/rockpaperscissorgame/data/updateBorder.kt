package com.visionary.rockpaperscissorgame.data

import androidx.compose.ui.graphics.Color

fun updateBorder(
    computerChoice: String,
    borderList: MutableList<Color>
) {
    val n=borderList.size
    for (i in 0 until n) {
        borderList[i] = Color.Transparent
    }

    when (computerChoice) {
        "Rock" -> borderList[0] = Color.Green
        "Paper" -> borderList[1] = Color.Green
        "Scissor" -> borderList[2] = Color.Green
    }
}