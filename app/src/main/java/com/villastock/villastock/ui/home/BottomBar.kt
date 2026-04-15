package com.villastock.villastock.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun BottomBar(navController: NavController) {

    NavigationBar(containerColor = Color.White) {

        NavigationBarItem(
            selected = true,
            onClick = {
                navController.navigate("home") {
                    popUpTo("home") { inclusive = true }
                }
            },
            icon = { Icon(Icons.Default.Home, null) },
            label = { Text("Inicio") }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("addProduct")
            },
            icon = {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .background(Color(0xFFE67E22), RoundedCornerShape(25.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Add, null, tint = Color.White)
                }
            },
            label = {}
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("inventory")
            },
            icon = { Icon(Icons.Default.Inventory, null) },
            label = { Text("Inventario") }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("settings")
            },
            icon = { Icon(Icons.Default.Settings, null) },
            label = { Text("Ajustes") }
        )
    }
}