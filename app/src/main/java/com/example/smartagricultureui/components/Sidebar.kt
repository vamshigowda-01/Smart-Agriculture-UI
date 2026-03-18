package com.example.smartagricultureui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Sidebar(
    selected: String,
    onSelect: (String) -> Unit
) {

    Column(
        modifier = Modifier
            .width(200.dp)
            .fillMaxHeight()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp)
    ) {

        // App Title
        Text(
            text = "KisanDost",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2E7D32)
        )

        Text(
            text = "Smart Advisor",
            fontSize = 12.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(30.dp))

        Divider()

        Spacer(modifier = Modifier.height(20.dp))

        // Menu Items
        SidebarItem("Dashboard", selected, onSelect)
        SidebarItem("Advisor", selected, onSelect)
        SidebarItem("Modern Tech", selected, onSelect)
        SidebarItem("Govt Schemes", selected, onSelect)

        Spacer(modifier = Modifier.weight(1f))

        // Bottom Alert
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Color(0xFFFFF3E0),
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(12.dp)
        ) {

            Text(
                text = "Season Alert",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "Zaid season is starting soon. Prepare your fields.",
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun SidebarItem(
    name: String,
    selected: String,
    onSelect: (String) -> Unit
) {

    val isSelected = name == selected

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .background(
                if (isSelected) Color(0xFF2E7D32) else Color.Transparent,
                shape = RoundedCornerShape(10.dp)
            )
            .clickable { onSelect(name) }
            .padding(12.dp)
    ) {

        Text(
            text = name,
            color = if (isSelected) Color.White else Color.Black,
            fontSize = 16.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}