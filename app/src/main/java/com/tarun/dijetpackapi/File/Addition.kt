package com.tarun.dijetpackapi.File

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*

@Composable
@Preview(showSystemUi = true)
fun Addition() {
    var num1 by remember { mutableStateOf("") }
    var num2 by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        // Input box 1
        OutlinedTextField(
            value = num1,
            onValueChange = { num1 = it },
            label = { Text("Enter First Number") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )


        Spacer(modifier = Modifier.height(16.dp))

        // Input box 2
        OutlinedTextField(
            value = num2,
            onValueChange = { num2 = it },
            label = { Text("Enter Second Number") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )


        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val number1 = num1.toIntOrNull() ?: 0
                val number2 = num2.toIntOrNull() ?: 0
                result = (number1 + number2).toString()
            }
        ) {
            Text("Add")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Result
        Text(text = "Result: $result", style = MaterialTheme.typography.bodyLarge)

    }
}

