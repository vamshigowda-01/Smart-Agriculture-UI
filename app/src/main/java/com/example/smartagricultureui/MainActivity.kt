package com.example.smartagricultureui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.smartagricultureui.components.Sidebar
import com.example.smartagricultureui.screens.*
import com.example.smartagricultureui.ui.theme.SmartAgricultureUITheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SmartAgricultureUITheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {

    var selected by remember { mutableStateOf("Dashboard") }

    Row(modifier = Modifier.fillMaxSize()) {

        // Sidebar (Left)
        Sidebar(selected) {
            selected = it
        }

        // Content Area (Right)
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .weight(1f)   // IMPORTANT (fixes layout issue)
        ) {

            when (selected) {

                "Dashboard" -> DashboardScreen()
                "Advisor" -> AdvisorScreen()
                "Modern Tech" -> ModernTechScreen()
                "Govt Schemes" -> GovtSchemesScreen()
            }
        }
    }
}