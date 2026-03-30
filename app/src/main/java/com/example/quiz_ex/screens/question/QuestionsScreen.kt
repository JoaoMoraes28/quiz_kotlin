package com.example.quiz_ex.screens.question

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight.Companion.W600
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.quiz_ex.R

@Composable
fun QuestionScreen(
    modifier: Modifier,
    questionScreenViewModel: QuestionScreenViewModel,
    navController: NavController
) {

    val buttonClicked by questionScreenViewModel.buttonClicked.observeAsState("")

    val validationButton = mutableListOf<Boolean>(
        buttonClicked == "a",
        buttonClicked == "b",
        buttonClicked == "c",
        buttonClicked == "d"
    )

    val colorA = if (buttonClicked == "a" && validationButton[0]) Color.Green else Color.White
    val colorB = if (buttonClicked == "b" && validationButton[1]) Color.Green else Color.White
    val colorC = if (buttonClicked == "c" && validationButton[2]) Color.Green else Color.White
    val colorD = if (buttonClicked == "d" && validationButton[3]) Color.Green else Color.White

    var question by remember {
        mutableStateOf("Quanto é 1 + 1?")
    }

    var answerA by remember {
        mutableStateOf("0")
    }
    var answerB by remember {
        mutableStateOf("2")
    }

    var answerC by remember {
        mutableStateOf("3")
    }

    var answerD by remember {
        mutableStateOf("9")
    }

    var indexQuestions by remember {
        mutableIntStateOf(0)
    };

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colorResource(R.color.pink_question))
            .padding(vertical = 62.dp, horizontal = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(R.drawable.perguntas_frequentes),
                contentDescription = "Imagem principal do Quiz",
                modifier = Modifier.size(90.dp)
            )
        }
        Row(
            modifier = Modifier
                .padding(horizontal = 50.dp)
                .padding(vertical = 20.dp)
        ) {
            Text(
                text = "Pergunta ${indexQuestions + 1} de 3",
                fontSize = 24.sp,
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(colorResource(R.color.green_question))
                    .border(1.dp, Color.Black, RoundedCornerShape(10.dp))
                    .fillMaxWidth()
                    .height(40.dp)
                    .padding(top = 5.dp),
                textAlign = TextAlign.Center
            )
        }
        Card(
            modifier = Modifier
                .clip(RoundedCornerShape(10.dp))
                .background(Color.White)
                .fillMaxWidth()
                .height(380.dp)
        ) {
            Column(
                modifier = Modifier
                    .background(Color.White)
                    .padding(20.dp)
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = question,
                    fontSize = 22.sp,
                    fontWeight = W600
                )
                Button(
                    onClick = {
                        questionScreenViewModel.onButtonClicked("a")
                    },
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .fillMaxWidth()
                        .height(55.dp)
                        .padding(horizontal = 4.dp),
                    colors = ButtonColors(
                        containerColor = colorA,
                        contentColor = Color.Black,
                        disabledContentColor = Color.Black,
                        disabledContainerColor = Color.White
                    ),
                    border = BorderStroke(1.dp, Color.Black),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = answerA,
                        fontSize = 20.sp,
                        textAlign = TextAlign.Left,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                Button(
                    onClick = {
                        questionScreenViewModel.onButtonClicked("b")
                    },
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .fillMaxWidth()
                        .height(55.dp)
                        .padding(horizontal = 4.dp),
                    colors = ButtonColors(
                        containerColor = colorB,
                        contentColor = Color.Black,
                        disabledContentColor = Color.Black,
                        disabledContainerColor = Color.White
                    ),
                    border = BorderStroke(1.dp, Color.Black),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = answerB,
                        fontSize = 20.sp,
                        textAlign = TextAlign.Left,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                Button(
                    onClick = {
                        questionScreenViewModel.onButtonClicked("c")
                    },
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .fillMaxWidth()
                        .height(55.dp)
                        .padding(horizontal = 4.dp),
                    colors = ButtonColors(
                        containerColor = colorC,
                        contentColor = Color.Black,
                        disabledContentColor = Color.Black,
                        disabledContainerColor = Color.White
                    ),
                    border = BorderStroke(1.dp, Color.Black),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = answerC,
                        fontSize = 20.sp,
                        textAlign = TextAlign.Left,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                Button(
                    onClick = {
                        questionScreenViewModel.onButtonClicked("d")
                    },
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .fillMaxWidth()
                        .height(55.dp)
                        .padding(horizontal = 4.dp),
                    colors = ButtonColors(
                        containerColor = colorD,
                        contentColor = Color.Black,
                        disabledContentColor = Color.Black,
                        disabledContainerColor = Color.White
                    ),
                    border = BorderStroke(1.dp, Color.Black),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = answerD,
                        fontSize = 20.sp,
                        textAlign = TextAlign.Left,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .padding(end = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End
        ) {
            Button(
                onClick = {
                    questionScreenViewModel.resultQuestion(indexQuestions, buttonClicked)

                    indexQuestions++

                    if (indexQuestions == 0) {
                        question = "Quanto é 1 + 1?"
                        answerA = "0"
                        answerB = "4"
                        answerC = "2"
                        answerD = "5"

                    } else if (indexQuestions == 1) {
                        question = "Quanto é 2 + 2?"
                        answerA = "4"
                        answerB = "1"
                        answerC = "9"
                        answerD = "3"

                    } else if (indexQuestions == 2) {
                        question = "Quanto é 3 + 3?"
                        answerA = "3"
                        answerB = "1"
                        answerC = "7"
                        answerD = "6"

                    } else if (indexQuestions == 3) {
                        navController.navigate("result")

                    }

                    questionScreenViewModel.onButtonClicked("j")
                },
                modifier = Modifier
                    .width(190.dp)
                    .height(50.dp),
                colors = ButtonColors(
                    containerColor = colorResource(R.color.yellow_question),
                    contentColor = Color.Black,
                    disabledContentColor = Color.Black,
                    disabledContainerColor = colorResource(R.color.yellow_question)
                )
            ) {
                Text(
                    text = "Próxima questão",
                    fontSize = 18.sp,
                )
            }
        }
    }
}

@Composable
fun GetButtonAnswer(answer: String, buttonClicked: String) {

}