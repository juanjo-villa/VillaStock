package com.villastock.villastock.ui.addproduct

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.villastock.villastock.ui.home.BottomBar
import com.villastock.villastock.viewmodel.ProductViewModel
import com.villastock.villastock.viewmodel.AuthViewModel // MODIFICADO AQUÍ: Añadimos el import
import com.villastock.villastock.data.local.entity.ProductEntity

@Composable
fun AddProductScreen(
    navController: NavController,
    viewModel: ProductViewModel,
    authViewModel: AuthViewModel // MODIFICADO AQUÍ: Recibimos el AuthViewModel como parámetro
) {

    var nombre by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("Hombre") }
    var precio by remember { mutableStateOf("") }
    var cantidad by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }

    var isSaving by remember { mutableStateOf(false) }

    val primaryColor = Color(0xFF243B53)
    val lightGray = Color(0xFFF4F6F8)
    val orange = Color(0xFFE67E22)

    Scaffold(
        bottomBar = { BottomBar(navController) },
        containerColor = Color.White
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {

                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(lightGray, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
                    }
                }

                Spacer(Modifier.width(12.dp))

                Text("Agregar Producto", fontSize = 22.sp, color = primaryColor)
            }

            Spacer(Modifier.height(20.dp))

            Text("Nombre del Producto")
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            Text("Precio")
            OutlinedTextField(
                value = precio,
                onValueChange = { precio = it },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(10.dp))

            Text("Cantidad")
            OutlinedTextField(
                value = cantidad,
                onValueChange = { cantidad = it },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            Text("Descripción")
            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
            )

            Spacer(Modifier.height(30.dp))

            Button(
                onClick = {

                    if (isSaving) return@Button

                    if (nombre.isEmpty()) return@Button

                    isSaving = true

                    // MODIFICADO AQUÍ: Obtenemos el correo activo. Si por alguna razón es nulo, le ponemos un texto por defecto.
                    val emailActivo = authViewModel.user?.email ?: "sin_usuario"

                    val producto = ProductEntity(
                        nombre = nombre,
                        categoria = categoria,
                        precio = precio.toDoubleOrNull() ?: 0.0,
                        cantidad = cantidad.toIntOrNull() ?: 0,
                        descripcion = descripcion,
                        usuarioEmail = emailActivo // MODIFICADO AQUÍ: Le pasamos el parámetro que faltaba
                    )

                    viewModel.addProduct(producto)

                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = orange)
            ) {
                Text("Publicar", color = Color.White)
            }
        }
    }
}