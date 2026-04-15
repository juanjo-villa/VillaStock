package com.villastock.villastock.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.villastock.villastock.ui.home.BottomBar

@Composable
fun SettingsScreen(
    navController: NavController,
    userName: String,
    email: String
) {

    val primaryColor = Color(0xFF243B53)
    val lightGray = Color(0xFFF4F6F8)

    // 🔹 Iniciales
    val iniciales = userName
        .split(" ")
        .mapNotNull { it.firstOrNull()?.toString() }
        .take(2)
        .joinToString("")

    Scaffold(
        bottomBar = { BottomBar(navController) },
        containerColor = Color.White
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(lightGray)
                .padding(16.dp)
        ) {

            // 🔹 TÍTULO
            Text(
                "Ajustes",
                fontSize = 24.sp,
                color = primaryColor
            )

            Spacer(Modifier.height(20.dp))

            // 🔹 CARD USUARIO
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = primaryColor)
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {

                    Row(verticalAlignment = Alignment.CenterVertically) {

                        // 🔥 FOTO / INICIALES
                        Box(
                            modifier = Modifier
                                .size(70.dp)
                                .background(Color(0xFF3A5F84), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(iniciales, color = Color.White, fontSize = 20.sp)
                        }

                        Spacer(Modifier.width(16.dp))

                        Column {
                            Text(userName, color = Color.White, fontSize = 18.sp)
                            Text(email, color = Color.LightGray, fontSize = 13.sp)
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // 🔹 TIENDA (estático por ahora)
            Card(
                shape = RoundedCornerShape(20.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(Icons.Default.Store, null, tint = primaryColor)

                    Spacer(Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text("VillaStock Boutique")
                        Text("Colombia", color = Color.Gray, fontSize = 12.sp)
                    }

                    Icon(Icons.Default.KeyboardArrowRight, null)
                }
            }

            Spacer(Modifier.height(20.dp))

            // 🔹 SOPORTE
            Text("Soporte", color = Color.Gray, fontSize = 12.sp)

            Spacer(Modifier.height(10.dp))

            Card(shape = RoundedCornerShape(20.dp)) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            navController.navigate("terms")
                        }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(Icons.Default.Description, null, tint = primaryColor)

                    Spacer(Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text("Términos y Condiciones")
                        Text("Políticas de uso", color = Color.Gray, fontSize = 12.sp)
                    }

                    Icon(Icons.Default.KeyboardArrowRight, null)
                }
            }

            Spacer(Modifier.height(30.dp))

            // 🔴 CERRAR SESIÓN
            Button(
                onClick = {
                    navController.navigate("login") {
                        popUpTo("home") { inclusive = true }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFFEBEE),
                    contentColor = Color.Red
                ),
                shape = RoundedCornerShape(20.dp)
            ) {
                Icon(Icons.Default.Logout, null)
                Spacer(Modifier.width(8.dp))
                Text("Cerrar Sesión")
            }

            Spacer(Modifier.height(10.dp))

            Text(
                "VillaStock v1.0.0",
                modifier = Modifier.align(Alignment.CenterHorizontally),
                color = Color.Gray,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun TermsScreen(navController: NavController) {

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Términos y Condiciones", style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(16.dp))

        Text(
            "Aquí irían los términos de uso de la aplicación. " +
                    "Esto es solo un ejemplo para la navegación."
        )
    }
}