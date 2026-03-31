package com.visionary.rockpaperscissorgame.presentation

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.visionary.rockpaperscissorgame.R
import com.visionary.rockpaperscissorgame.data.Result
import com.visionary.rockpaperscissorgame.data.getResult
import com.visionary.rockpaperscissorgame.data.updateBorder
import com.visionary.rockpaperscissorgame.presentation.ui.theme.DarkGreen
import com.visionary.rockpaperscissorgame.presentation.ui.theme.DarkRed
import com.visionary.rockpaperscissorgame.presentation.ui.theme.DarkYellow

@Composable
fun GameScreen(modifier: Modifier) {
    val computerChoice = listOf("Rock", "Paper", "Scissor").random()
    val rockPaperScissorBorder = remember {
        mutableStateListOf(Color.Transparent, Color.Transparent, Color.Transparent)
    }
    var yourChoice by remember { mutableStateOf("") }
    var wins by remember { mutableIntStateOf(0) }
    var loss by remember { mutableIntStateOf(0) }
    var draw by remember { mutableIntStateOf(0) }
    Box(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(vertical = 40.dp, horizontal = 20.dp)

        )
        {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = "Win",
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        color = DarkGreen
                    )
                    AnimatedContent(targetState = wins) { wins ->
                        Text(
                            text = wins.toString(),
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp,
                            color = DarkGreen
                        )
                    }

                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = "Loss",
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        color = DarkRed
                    )
                    AnimatedContent(targetState = loss) { loss ->
                        Text(
                            text = loss.toString(),
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp,
                            color = DarkRed
                        )
                    }

                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = "Draw",
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        color = DarkYellow
                    )
                    AnimatedContent(targetState = draw) { draw ->
                        Text(
                            text = draw.toString(),
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp,
                            color = DarkYellow
                        )
                    }

                }
            }

            Spacer(modifier = Modifier.height(80.dp))
            Text(
                text = "Computer",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            )
            {
                Image(
                    modifier = Modifier
                        .height(100.dp)
                        .width(100.dp)
                        .clip(CircleShape)
                        .border(
                            width = 1.dp,
                            color = rockPaperScissorBorder[0],
                            shape = CircleShape
                        ),
                    painter = painterResource(R.drawable.rock),
                    contentDescription = "Rock",
                    contentScale = ContentScale.Crop
                )
                Image(
                    modifier = Modifier
                        .height(100.dp)
                        .width(100.dp)
                        .clip(CircleShape)
                        .border(
                            width = 1.dp,
                            color = rockPaperScissorBorder[1],
                            shape = CircleShape
                        ),
                    painter = painterResource(R.drawable.paper),
                    contentDescription = "Paper",
                    contentScale = ContentScale.Crop
                )
                Image(
                    modifier = Modifier
                        .height(100.dp)
                        .width(100.dp)
                        .clip(CircleShape)
                        .border(
                            width = 1.dp,
                            color = rockPaperScissorBorder[2],
                            shape = CircleShape
                        ),
                    painter = painterResource(R.drawable.scissors),
                    contentDescription = "Scissor",
                    contentScale = ContentScale.Crop
                )
            }
            Spacer(modifier = Modifier.height(100.dp))
            Text(
                text = "You",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(10.dp))
            Button(
                modifier = Modifier
                    .height(50.dp)
                    .fillMaxWidth(),
                onClick = {
                    yourChoice = "Rock"
                    val result = getResult(user = yourChoice, computer = computerChoice)
                    when (result) {
                        Result.DRAW -> {
                            draw++
                        }

                        Result.WIN -> {
                            wins++
                        }

                        Result.LOSS -> {
                            loss++
                        }
                    }
                    updateBorder(
                        computerChoice = computerChoice,
                        borderList = rockPaperScissorBorder
                    )
                },
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White
                ),
                elevation = ButtonDefaults.elevatedButtonElevation(10.dp)
            )
            {
                Text("Rock")
            }
            Spacer(modifier = Modifier.height(20.dp))
            Button(
                modifier = Modifier
                    .height(50.dp)
                    .fillMaxWidth(),
                onClick = {
                    yourChoice = "Paper"
                    val result = getResult(user = yourChoice, computer = computerChoice)
                    when (result) {
                        Result.DRAW -> {
                            draw++
                        }

                        Result.WIN -> {
                            wins++
                        }

                        Result.LOSS -> {
                            loss++
                        }
                    }
                    updateBorder(
                        computerChoice = computerChoice,
                        borderList = rockPaperScissorBorder
                    )
                },
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White
                ),
                elevation = ButtonDefaults.elevatedButtonElevation(10.dp)
            )
            {
                Text("Paper")
            }
            Spacer(modifier = Modifier.height(20.dp))
            Button(
                modifier = Modifier
                    .height(50.dp)
                    .fillMaxWidth(),
                onClick = {
                    yourChoice = "Scissor"
                    val result = getResult(user = yourChoice, computer = computerChoice)
                    when (result) {
                        Result.DRAW -> {
                            draw++
                        }

                        Result.WIN -> {
                            wins++
                        }

                        Result.LOSS -> {
                            loss++
                        }
                    }
                    updateBorder(
                        computerChoice = computerChoice,
                        borderList = rockPaperScissorBorder
                    )
                },
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White
                ),
                elevation = ButtonDefaults.elevatedButtonElevation(10.dp)
            )
            {
                Text("Scissor")
            }
        }

    }
}
