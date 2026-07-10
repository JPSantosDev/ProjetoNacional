package br.senai.myapplication.ui.screens

import android.app.Activity
import android.content.Context
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import br.senai.myapplication.ui.model.Question
import br.senai.myapplication.ui.model.QuestionREL
import br.senai.myapplication.ui.model.QuestionRaw
import br.senai.myapplication.ui.model.QuestionsList
import kotlinx.coroutines.delay
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.decodeFromJsonElement

@Composable
fun QuizMyBrain(){

    val context = LocalContext.current
    val activity = context as? Activity
    val all = remember { mutableStateListOf<Any>() }


    var finished by remember { mutableStateOf(false) }
    var isLoaded by rememberSaveable { mutableStateOf(false) }


    LaunchedEffect(Unit) {

        if(all.isEmpty()){
            all.addAll(allQuestions(context))
        }
        delay(2000)
        isLoaded = true
    }

    if(!isLoaded){

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ){
            Text("Carregando")
        }
        return
    }
}


fun allQuestions(context: Context): List<Any>{
    val json = context.assets.open("assets/json/bancoQuestoes.json").bufferedReader().use { it.readText() }
    val perguntas = Json.decodeFromString<QuestionsList>(json)

    val perguntasNormal = mutableListOf<Question>()
    val perguntasREL = mutableListOf<QuestionREL>()
    val allPerguntas = mutableListOf<Any>()

    perguntas.questionRaw.forEach { question ->

        when (question.tipo) {
            "ME", "VF" -> {
                perguntasNormal.add(Question(
                    id = question.id,
                    peso = question.peso,
                    tipo = question.tipo,
                    enunciado = question.enunciado,
                    alternativas = Json.decodeFromJsonElement(question.alternativas),
                    resposta = Json.decodeFromJsonElement(question.resposta)
                ))
            }
            "REL"->{
                perguntasREL.add(
                    QuestionREL(
                        id = question.id,
                        peso = question.peso,
                        tipo = question.tipo,
                        enunciado = question.enunciado,
                        alternativas = Json.decodeFromJsonElement(question.alternativas),
                        resposta = Json.decodeFromJsonElement(question.resposta)
                    )
                )
            }
        }

    }
    allPerguntas.addAll(perguntasNormal)
    allPerguntas.addAll(perguntasREL)

    return allPerguntas
}