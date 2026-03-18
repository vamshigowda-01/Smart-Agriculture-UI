package com.example.smartagricultureui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AdvisorScreen() {

    var location by remember { mutableStateOf("") }
    var question by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        // Title
        Text(
            text = "Smart Agriculture Advisor 🌱",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Location Input
        OutlinedTextField(
            value = location,
            onValueChange = { location = it },
            label = { Text("Enter Location") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Question Input
        OutlinedTextField(
            value = question,
            onValueChange = { question = it },
            label = { Text("Ask your question") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Button
        Button(
            onClick = {
                result = generateAdvice(location, question)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Get Advice")
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Result Section
        if (result.isNotEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Text(
                    text = result,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

// Simple logic (can upgrade to AI later)
fun generateAdvice(location: String, question: String): String {

    return when {
        question.contains("crop", ignoreCase = true) ->
            "For $location, you can grow Rice, Maize, or Vegetables depending on season."

        question.contains("water", ignoreCase = true) ->
            "Use drip irrigation to save water and improve efficiency."

        question.contains("fertilizer", ignoreCase = true) ->
            "Use a mix of organic manure and DAP for better soil health."

        else ->
            "Please provide more details. Example: 'Which crop is best now?'"
    }
}