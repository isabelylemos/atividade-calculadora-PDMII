package com.example.atividade_calculadora_pdmii

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.atividade_calculadora_pdmii.ui.theme.AtividadecalculadoraPDMIITheme

class Calculadora {

    var num01: Double = 8.0
    var num02: Double = 2.0

    fun somar(): Double = num01 + num02
    fun subtrair(): Double = num01 - num02
    fun multiplicar(): Double = num01 * num02
    fun dividir(): Double = if (num02 != 0.0) num01 / num02 else 0.0
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AtividadecalculadoraPDMIITheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CalculadoraScreen()
                }
            }
        }
    }
}

@Composable
fun CalculadoraScreen() {

    var resultado by rememberSaveable { mutableStateOf("Resultado: ") }
    val calc = remember { Calculadora() }

    val cor = ButtonDefaults.buttonColors(
        containerColor = Color(0xFFD32F2F),
        contentColor = Color.White
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Calcule",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Número 1: ${calc.num01}",
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = "Número 2: ${calc.num02}",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(20.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                Button(
                    onClick = { resultado = "Resultado: ${calc.somar()}" },
                    modifier = Modifier.weight(1f),
                    colors = cor
                ) { Text("+") }

                Button(
                    onClick = { resultado = "Resultado: ${calc.subtrair()}" },
                    modifier = Modifier.weight(1f),
                    colors = cor
                ) { Text("-") }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                Button(
                    onClick = { resultado = "Resultado: ${calc.multiplicar()}" },
                    modifier = Modifier.weight(1f),
                    colors = cor
                ) { Text("*") }

                Button(
                    onClick = { resultado = "Resultado: ${calc.dividir()}" },
                    modifier = Modifier.weight(1f),
                    colors = cor
                ) { Text("/") }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = resultado,
            style = MaterialTheme.typography.headlineSmall
        )
    }
}