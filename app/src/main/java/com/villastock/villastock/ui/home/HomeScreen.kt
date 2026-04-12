package com.villastock.villastock.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.villastock.villastock.data.FakeUserManager

@Composable
fun HomeScreen() {

    Scaffold(
        bottomBar = {
            BottomBar()
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color(0xFFF2F4F7))
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            // HEADER
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {

                Row(verticalAlignment = Alignment.CenterVertically) {

                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .background(Color(0xFF24476B), shape = RoundedCornerShape(25.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        val iniciales = FakeUserManager.nombre
                            .split(" ")
                            .mapNotNull { it.firstOrNull()?.toString() }
                            .take(2)
                            .joinToString("")

                        Text(iniciales)
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Text("Bienvenido,", color = Color.Gray)
                        Text(FakeUserManager.nombre)
                    }
                }

                IconButton(onClick = { }) {
                    Icon(Icons.Default.Search, contentDescription = null)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))


            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                CardItem("2,847", "Total Prendas", Icons.Default.Inventory)

                CardItem("12", "Stock Bajo", Icons.Default.Warning)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // INVENTARIO
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text("Inventario Reciente", fontSize = 18.sp)

                Text(
                    text = "Ver todo",
                    color = Color(0xFFE67E22)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // VACÍO (sin productos aún)
            Text(
                text = "No hay productos aún",
                color = Color.Gray,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}
@Composable
fun CardItem(title: String, subtitle: String, icon: ImageVector) {

    Card(
        modifier = Modifier
            .width(160.dp)
            .height(120.dp),
        shape = RoundedCornerShape(20.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Icon(icon, contentDescription = null)

            Spacer(modifier = Modifier.height(10.dp))

            Text(title, fontSize = 20.sp)

            Text(subtitle, color = Color.Gray)
        }
    }
}

@Composable
fun BottomBar() {

    NavigationBar(
        containerColor = Color.White
    ) {

        NavigationBarItem(
            selected = true,
            onClick = { },
            icon = { Icon(Icons.Default.Home, null) },
            label = { Text("Inicio") }
        )


        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .background(Color(0xFFE67E22), shape = RoundedCornerShape(25.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Add, null, tint = Color.White)
                }
            },
            label = {}
        )

        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.Default.Inventory, null) },
            label = { Text("Inventario") }
        )

        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.Default.Settings, null) },
            label = { Text("Ajustes") }
        )
    }
}