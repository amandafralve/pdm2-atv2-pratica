package com.example.calculator.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
@Composable
fun CalculatorScreen() {

    var display by remember { mutableStateOf("0") }
    var firstNumber by remember { mutableStateOf<Double?>(null) }
    var operation by remember { mutableStateOf<String?>(null) }

    fun onNumberClick(num: String) {
        display = if (display == "0") num else display + num
    }

    fun onOperationClick(op: String) {
        firstNumber = display.toDoubleOrNull()
        display = "0"
        operation = op
    }

    fun calculate() {
        val secondNumber = display.toDoubleOrNull() ?: return
        val first = firstNumber ?: return

        val result = when (operation) {
            "+" -> first + secondNumber
            "-" -> first - secondNumber
            "*" -> first * secondNumber
            "/" -> {
                if (secondNumber == 0.0) {
                    display = "Erro"
                    return
                }
                first / secondNumber
            }
            else -> return
        }

        display = result.toString()
        firstNumber = null
        operation = null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF101010))
            .padding(16.dp)
    ) {

        // Visor
        Text(
            text = display,
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            fontSize = 48.sp,
            color = Color.White,
            textAlign = TextAlign.End
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Grid de botões
        val buttons = listOf(
            listOf("7", "8", "9", "/"),
            listOf("4", "5", "6", "*"),
            listOf("1", "2", "3", "-"),
            listOf("0", "C", "=", "+")
        )

        buttons.forEach { row ->
            Row(modifier = Modifier.fillMaxWidth()) {
                row.forEach { label ->

                    Button(
                        onClick = {
                            when (label) {
                                "C" -> {
                                    display = "0"
                                    firstNumber = null
                                    operation = null
                                }
                                "+", "-", "*", "/" -> onOperationClick(label)
                                "=" -> calculate()
                                else -> onNumberClick(label)
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .padding(6.dp)
                            .height(70.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(text = label, fontSize = 22.sp)
                    }
                }
            }
        }
    }
}