package com.villastock.villastock.ui.register

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.*
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.villastock.villastock.data.FakeUserManager

@Composable
fun RegisterScreen(navController: NavController) {

    // 🔹 Estados
    var nombre by remember { mutableStateOf("") }
    var tienda by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }
    var acceptedTerms by remember { mutableStateOf(false) }

    var error by remember { mutableStateOf("") } // 🔥 FALTABA ESTO

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF2F4F7))
    ) {

        // 🔹 HEADER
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

        // 🔹 CONTENIDO
        Column(
            modifier = Modifier
                .padding(24.dp)
                .verticalScroll(rememberScrollState())
        ) {

            Text(
                text = "Crear Cuenta",
                fontSize = 26.sp,
                color = Color(0xFF1B2B41)
            )

            Text(
                text = "Empieza a gestionar tu inventario",
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 🔹 NOMBRE
            Text("NOMBRE COMPLETO")
            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                leadingIcon = { Icon(Icons.Default.Person, null) },
                placeholder = { Text("Nombre completo") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            )

            Spacer(modifier = Modifier.height(15.dp))

            // 🔹 TIENDA
            Text("NOMBRE DE LA TIENDA")
            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = tienda,
                onValueChange = { tienda = it },
                leadingIcon = { Icon(Icons.Default.Store, null) },
                placeholder = { Text("Mi tienda") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            )

            Spacer(modifier = Modifier.height(15.dp))

            // 🔹 EMAIL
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

            Spacer(modifier = Modifier.height(15.dp))

            // 🔹 PASSWORD
            Text("CONTRASEÑA")
            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                leadingIcon = { Icon(Icons.Default.Lock, null) },
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            if (passwordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                            contentDescription = null
                        )
                    }
                },
                placeholder = { Text("Mínimo 8 caracteres") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation()
            )

            Spacer(modifier = Modifier.height(15.dp))

            // 🔹 CONFIRM PASSWORD
            Text("CONFIRMAR CONTRASEÑA")
            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                leadingIcon = { Icon(Icons.Default.Lock, null) },
                trailingIcon = {
                    IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                        Icon(
                            if (confirmPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                            contentDescription = null
                        )
                    }
                },
                placeholder = { Text("Repite tu contraseña") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation()
            )

            Spacer(modifier = Modifier.height(15.dp))

            // 🔹 TÉRMINOS
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Checkbox(
                    checked = acceptedTerms,
                    onCheckedChange = { acceptedTerms = it }
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = buildAnnotatedString {
                        append("Acepto los ")

                        withStyle(SpanStyle(color = Color(0xFFFF8C2A))) {
                            append("Términos y Condiciones")
                        }

                        append(" y la ")

                        withStyle(SpanStyle(color = Color(0xFFFF8C2A))) {
                            append("Política de Privacidad")
                        }
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(15.dp))

            // 🔹 BOTÓN
            Button(
                onClick = {

                    when {
                        nombre.isEmpty() || email.isEmpty() || password.isEmpty() -> {
                            error = "Todos los campos son obligatorios"
                        }

                        password != confirmPassword -> {
                            error = "Las contraseñas no coinciden"
                        }

                        !acceptedTerms -> {
                            error = "Debes aceptar los términos"
                        }

                        else -> {
                            FakeUserManager.nombre = nombre
                            FakeUserManager.email = email
                            FakeUserManager.password = password

                            error = ""

                            navController.navigate("login") {
                                popUpTo("register") { inclusive = true }
                            }
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE67E22)
                )
            ) {
                Text("Crear Cuenta")
            }

            // 🔹 ERROR
            if (error.isNotEmpty()) {
                Text(
                    text = error,
                    color = Color.Red,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 🔹 LOGIN LINK
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {

                Text("¿Ya tienes cuenta? ")

                Text(
                    text = "Inicia Sesión",
                    color = Color(0xFF24476B),
                    modifier = Modifier.clickable {
                        navController.navigate("login")
                    }
                )
            }
        }
    }
}