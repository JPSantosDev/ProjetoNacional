package br.senai.myapplication.ui.util

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun DrawerContent(
    onSelect: (String) -> Unit,
){
    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {

        Icon(
            modifier = Modifier
                .clickable{onSelect("home")} ,
            imageVector = Icons.Default.ArrowBack,
            contentDescription =   "Voltar"
        )

        Spacer(
            modifier = Modifier
                .height(20.dp)
        )

        Icon(
            modifier = Modifier
                .align(Alignment.CenterHorizontally) ,
            imageVector = Icons.Default.AccountCircle,
            contentDescription = "Conta"
        )

        listOf(
            "Home" to "home",
            "QuizMyBrain" to "quiz",
            "GeniusPLay" to "genius",
            "MemoCheck" to "memo",
            "Sair" to "sair"
        ).forEach { (text,route) ->

            Text(
                text = text,
                modifier = Modifier.clickable{onSelect(route)}
            )

        }
    }
}