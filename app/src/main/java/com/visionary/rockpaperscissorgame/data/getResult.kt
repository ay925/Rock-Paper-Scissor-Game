package com.visionary.rockpaperscissorgame.data

fun getResult(user: String, computer: String): Result {
    return when (user) {
        computer -> Result.DRAW
        "Rock" if computer == "Scissor" -> Result.WIN
        "Paper" if computer == "Rock" -> Result.WIN
        "Scissor" if computer == "Paper" -> Result.WIN
        else -> Result.LOSS
    }
}