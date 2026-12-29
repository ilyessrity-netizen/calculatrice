package com.example.calcul

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calcul.ui.theme.CalculTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Calc()
        }
    }
}

@Composable
fun Calc() {

    var valeur by remember { mutableStateOf( value = 0) }
    Column(Modifier.padding(top=20.dp).fillMaxSize()){
        Text(valeur.toString(), fontSize = 30.sp)
        Row(Modifier.fillMaxWidth()) {
            Button({valeur = 1 },modifier = Modifier.weight(1f)) {
                Text("1", fontSize = 20.sp)
            }
            Button({valeur = 2 },modifier = Modifier.weight(1f)) {
                Text("2", fontSize = 20.sp)
            }
            Button({valeur = 3 },modifier = Modifier.weight(1f)) {
                Text("3", fontSize = 20.sp)
            }
        }
        Row(Modifier.fillMaxWidth()) {
            Button({valeur = 4 },modifier = Modifier.weight(1f)) {
                Text("4", fontSize = 20.sp)
            }
            Button({valeur = 5 },modifier = Modifier.weight(1f)) {
                Text("5", fontSize = 20.sp)
            }
            Button({valeur = 6 },modifier = Modifier.weight(1f)) {
                Text("6", fontSize = 20.sp)
            }
        }
        Row(Modifier.fillMaxWidth()) {
            Button({valeur = 7 },modifier = Modifier.weight(1f)) {
                Text("7", fontSize = 20.sp)
            }
            Button({valeur = 8 },modifier = Modifier.weight(1f)) {
                Text("8", fontSize = 20.sp)
            }
            Button({valeur = 9 },modifier = Modifier.weight(1f)) {
                Text("9", fontSize = 20.sp)
            }
        }
        Row(Modifier.fillMaxWidth()) {
            Button({valeur = 1 },modifier = Modifier.weight(1f)){
               Text("+", fontSize = 20.sp)
            }
            Button({valeur = 2 },modifier = Modifier.weight(1f)) {
                Text("-", fontSize = 20.sp)
            }
            Button({valeur = 3 },modifier = Modifier.weight(1f)) {
                Text("=", fontSize = 20.sp)
            }
        }
    }
}

