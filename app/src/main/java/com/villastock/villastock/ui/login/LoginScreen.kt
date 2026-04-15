package com.villastock.villastock.ui.login

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.villastock.villastock.viewmodel.AuthViewModel

@Composable
fun LoginScreen(
    navController: NavController,
    viewModel: AuthViewModel
) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF2F4F7))
    ) {

        // HEADER
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(
                    Color(0xFF24476B),
                    shape = RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Row {
                Text("villa", color = Color.White, fontSize = 26.sp)
                Text("stock", color = Color(0xFFFF8C2A), fontSize = 26.sp)
            }
        }

        Column(
            modifier = Modifier.padding(24.dp)
        ) {

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Iniciar Sesión",
                fontSize = 26.sp,
                color = Color(0xFF1B2B41)
            )

            Text(
                text = "Bienvenido de vuelta a tu inventario",
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(25.dp))

            // EMAIL
            Text("CORREO ELECTRÓNICO")
            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                leadingIcon = { Icon(Icons.Default.Email, null) },
                placeholder = { Text("correo@ejemplo.com") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // PASSWORD
            Text("CONTRASEÑA")
            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                leadingIcon = { Icon(Icons.Default.Lock, null) },
                trailingIcon = {
                    IconButton(onClick = {
                        passwordVisible = !passwordVisible
                    }) {
                        Icon(
                            if (passwordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                            contentDescription = null
                        )
                    }
                },
                placeholder = { Text("Tu contraseña") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation()
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "¿Olvidaste tu contraseña?",
                color = Color(0xFFFF8C2A),
                modifier = Modifier.align(Alignment.End)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 🔥 BOTÓN LOGIN REAL
            Button(
                onClick = {

                    when {
                        email.isEmpty() || password.isEmpty() -> {
                            error = "Ingresa tus credenciales"
                        }

                        else -> {
                            viewModel.login(email, password) { success ->

                                if (success) {
                                    error = ""

                                    navController.navigate("home") {
                                        popUpTo("login") { inclusive = true }
                                    }

                                } else {
                                    error = "Credenciales incorrectas"
                                }
                            }
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF24476B)
                )
            ) {
                Text("Iniciar Sesión")
            }

            // ERROR
            if (error.isNotEmpty()) {
                Text(
                    text = error,
                    color = Color.Red,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {

                HorizontalDivider(modifier = Modifier.weight(1f))

                Text(
                    " o continua con ",
                    color = Color.Gray
                )

                HorizontalDivider(modifier = Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(25.dp))

            // BOTONES
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {

                OutlinedButton(onClick = { }) {
                    Text("Google")
                }

                Spacer(modifier = Modifier.width(16.dp))

                OutlinedButton(onClick = { }) {
                    Text("Apple")
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            // REGISTER LINK
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {

                Text("No tienes cuenta? ")

                Text(
                    text = "Regístrate",
                    color = Color(0xFFFF8C2A),
                    modifier = Modifier.clickable {
                        navController.navigate("register")
                    }
                )
            }
        }
    }
}