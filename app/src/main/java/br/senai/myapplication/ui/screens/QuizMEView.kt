package br.senai.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import br.senai.myapplication.ui.model.Question


@Composable
fun QuizMEView(
    question: Question,
    selected: Int,
    showAnswer: Boolean,
    onSelect: (Int) -> Unit,
    onEncerrar: ()->Unit,
    onProximo: ()->Unit

){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("QuizMyBrain")
        Spacer(Modifier.height(16.dp))
        Text(question.enunciado)
        Spacer(Modifier.height(16.dp))

        question.alternativas.forEachIndexed { i, alternativa ->

            val letra = 'a'+i
            val isSelected = i == selected
            val isCorrect = showAnswer && question.resposta == i
            val bgColor = when{
                isCorrect -> Color.Green
                isSelected -> Color.LightGray
                else -> Color.Transparent

            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp)
                    .background(bgColor)
                    .clickable { if (!showAnswer) onSelect(i) }
            ){
                Text("$letra) $alternativa")
            }

            Spacer(Modifier.weight(1f))

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {

                Button(onClick = onEncerrar) {
                    Text("Encerrar")
                }
                Button(onClick = onProximo) {
                    Text("Próximo")
                }
            }


        }
    }
}
