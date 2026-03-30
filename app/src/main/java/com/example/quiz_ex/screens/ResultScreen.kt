package com.example.quiz_ex.screens

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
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
import com.example.quiz_ex.screens.question.QuestionScreenViewModel

@Composable
fun ScreenResult(
    modifier: Modifier,
    questionScreenViewModel: QuestionScreenViewModel,
    navController: NavController
) {
    val confirmResult by questionScreenViewModel.resultQuestions.observeAsState()

    Column(
        modifier = modifier.fillMaxSize()
            .padding(vertical = 38.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.perguntas_frequentes),
                contentDescription = "Imagem principal do Quiz.",
                modifier = Modifier.size(90.dp)
            )
        }
        Column(
            modifier = Modifier.background(colorResource(R.color.blue_baby))
                .fillMaxWidth()
                .height(190.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(
                text = "Bom trabalho",
                modifier = Modifier.clip(RoundedCornerShape(10.dp))
                    .width(280.dp)
                    .height(60.dp)
                    .background(colorResource(R.color.green_question))
                    .padding(top = 15.dp),
                fontWeight = W600,
                textAlign = TextAlign.Center,
                fontSize = 22.sp
            )
            Text(
                text = "Voce acertou ${confirmResult}!",
                fontWeight = W600,
                fontSize = 22.sp
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    Log.i("confirmResult", "${confirmResult}")
                },
                modifier = Modifier.clip(RoundedCornerShape(10.dp))
                    .width(280.dp)
                    .height(58.dp),
                colors = ButtonColors(
                    containerColor = colorResource(R.color.yellow_question),
                    contentColor = Color.Black,
                    disabledContentColor = Color.Black,
                    disabledContainerColor = colorResource(R.color.yellow_question)
                )
            ) {
                Text(
                    text = "JOGAR NOVAMENTE",
                    fontSize = 18.sp
                )
            }
        }
    }
}