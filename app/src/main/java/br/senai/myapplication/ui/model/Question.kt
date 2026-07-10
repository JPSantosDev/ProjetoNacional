package br.senai.myapplication.ui.model

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
data class Question(
    val id:Int,
    val peso:Int,
    val tipo:String,
    val enunciado: String,
    val alternativas: List<String>,
    val resposta: Int
)
@Serializable
data class QuestionREL(
    val id:Int,
    val peso:Int,
    val tipo:String,
    val enunciado:String,
    val alternativas: List<List<String>>,
    val resposta: List<List<Int>>,
)
@Serializable
data class QuestionRaw(
    val id:Int,
    val peso:Int,
    val tipo:String,
    val enunciado:String,
    val alternativas: JsonElement,
    val resposta: JsonElement,
)
@Serializable
data class QuestionsList(
    val questionRaw: List<QuestionRaw>
)
