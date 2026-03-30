package com.example.quiz_ex.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.quiz_ex.R

@Composable
fun MainScreen(
    modifier: Modifier,
    navController: NavController
) {
    Column(
        modifier = modifier.fillMaxSize()
            .background(colorResource(R.color.blue_baby))
            .padding(top = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.weight(1F),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.perguntas_frequentes),
                contentDescription = "Imagem principal do Quiz",
                modifier = Modifier.size(154.dp)
            )
        }
        Column(
            modifier = Modifier.weight(2F)
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(28.dp)
        ) {
            Text(
                text = "QUIZATRON 3000",
                modifier = Modifier.height(40.dp),
                fontSize = 36.sp
            )
            Button(
                onClick = {
                    navController.navigate("quiz")
                },
                colors = ButtonColors(
                    containerColor = colorResource(R.color.yellow_question),
                    contentColor = Color.Black,
                    disabledContentColor = Color.Black,
                    disabledContainerColor = colorResource(R.color.yellow_question)
                ),
                border = BorderStroke(1.dp, Color.Black),
                modifier = Modifier.fillMaxWidth()
                    .height(54.dp)
            ) {
                Text(
                    text = "COMEÇAR",
                    fontSize = 22.sp
                )
            }
        }
    }
}