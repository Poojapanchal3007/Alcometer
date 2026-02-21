package com.example.alcometer.ui

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext

@Composable
fun AlcometerScreen() {
    var weight by remember { mutableStateOf("89") }
    var bottles by remember { mutableStateOf("3") }
    var hours by remember { mutableStateOf("1") }
    var gender by remember { mutableStateOf("Male") }

    val context = LocalContext.current // Get the current context

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Alcometer App")

        Spacer(modifier = Modifier.height(16.dp))

        // Weight input
        TextField(
            value = weight,
            onValueChange = { weight = it },
            label = { Text("Enter Weight (kg)") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Gender selection
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Male")
            RadioButton(
                selected = gender == "Male",
                onClick = { gender = "Male" }
            )
            Text("Female")
            RadioButton(
                selected = gender == "Female",
                onClick = { gender = "Female" }
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Number of bottles input
        TextField(
            value = bottles,
            onValueChange = { bottles = it },
            label = { Text("Select Bottles") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Hours input
        TextField(
            value = hours,
            onValueChange = { hours = it },
            label = { Text("Select Hours") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Calculate button
        Button(onClick = {
            val weightValue = weight.toDoubleOrNull()
            val bottlesValue = bottles.toIntOrNull()
            val hoursValue = hours.toIntOrNull()

            if (weightValue != null && bottlesValue != null && hoursValue != null) {
                val litres = bottlesValue * 0.33
                val grams = litres * 8 * 4.5
                val burning = weightValue / 10
                val gramsLeft = grams - (burning * hoursValue)
                val result = if (gender == "Male") {
                    gramsLeft / (weightValue * 0.7) // Male formula
                } else {
                    gramsLeft / (weightValue * 0.6) // Female formula
                }

                // Show Toast directly, no LaunchedEffect needed
                Toast.makeText(context, "Result: $result", Toast.LENGTH_SHORT).show()

            } else {
                // Show Toast directly for invalid input
                Toast.makeText(context, "Invalid input", Toast.LENGTH_SHORT).show()
            }
        }) {
            Text("Calculate")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    AlcometerScreen()
}