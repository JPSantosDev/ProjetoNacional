package br.senai.myapplication.ui.util

import android.app.AlertDialog
import androidx.compose.foundation.Image
import androidx.compose.material.AlertDialog
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.res.painterResource
import br.senai.myapplication.R

@Composable
fun AlertDialog(
    showNoInternet: MutableState<Boolean>,
    showBatteryLow: MutableState<Boolean>,
    showBatterySaver: MutableState<Boolean>


){

    if (showNoInternet.value){
        AlertDialog(
            onDismissRequest = {showNoInternet.value = false},
            confirmButton = {
                TextButton(
                    onClick = {showNoInternet.value = false}
                ){
                    Text("OK")
                }
            },
            title = { Text("Sem conexão com a internet") },
            text = { Text("Seus dados podem não estar completamente salvos") }

        )
    }
    if (showBatterySaver.value){
        AlertDialog(
            onDismissRequest = {showBatterySaver.value = false},
            confirmButton = {
                TextButton(
                    onClick = {showBatterySaver.value = false}
                ){
                    Text("OK")
                }
            },
            title = { Text("Modo economia de energia") },
            text = { Text("Seu dispositivo está no modo economia de energia, alguns recursos podem ser limitados") }

        )
    }
    if (showBatteryLow.value){
        AlertDialog(
            onDismissRequest = {showBatteryLow.value = false},
            confirmButton = {
                TextButton(
                    onClick = {showBatteryLow.value = false}
                ){
                    Text("OK")
                }
            },
            title = { Text("Bateria baixa") },
            text = {
                Image(
                    painter = painterResource(R.drawable.bateria),
                    contentDescription = "Bateria baixa")
                Text("Atenção, bateria baixa") },

        )
    }
}