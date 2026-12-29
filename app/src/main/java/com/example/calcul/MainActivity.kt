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
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.tooling.preview.Preview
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
    Column(Modifier.fillMaxSize()){
        Row(Modifier.fillMaxWidth()) {
            Button({ }) { Text("1").modifier = modifier.weight(1f)}
            Button({ }) { Text("2").modifier = modifier.weight(1f)}
            Button({ }) { Text("3").modifier = modifier.weight(1f)}
        }
        Row(Modifier.fillMaxWidth()) {
            Button({ }) { Text("4").modifier = modifier.weight(1f)}
            Button({ }) { Text("5").modifier = modifier.weight(1f)}
            Button({ }) { Text("6").modifier = modifier.weight(1f)}
        }
        Row(Modifier.fillMaxWidth()) {
            Button({ }) { Text("7").modifier = modifier.weight(1f)}
            Button({ }) { Text("8").modifier = modifier.weight(1f)}
            Button({ }) { Text("9").modifier = modifier.weight(1f)}
        }
    }
}