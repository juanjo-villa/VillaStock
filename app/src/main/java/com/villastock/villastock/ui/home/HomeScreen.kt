package com.villastock.villastock.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.villastock.villastock.viewmodel.ProductViewModel
import com.villastock.villastock.data.local.entity.ProductEntity
import com.villastock.villastock.ui.home.BottomBar

@Composable
fun HomeScreen(
    navController: NavController,
    productViewModel: ProductViewModel,
    userName: String,
    userEmail: String // 1. MODIFICADO AQUÍ: Agregamos el email como parámetro obligatorio
) {

    // 2. MODIFICADO AQUÍ: Le pasamos el email al cargar para que filtre tu inventario
    LaunchedEffect(userEmail) {
        productViewModel.loadProducts(userEmail)
    }

    val products = productViewModel.products

    // TOTAL PRENDAS
    val totalPrendas = products.sumOf { it.cantidad }

    // STOCK BAJO
    val lowStock = products.any { it.cantidad <= 5 }

    // ÚLTIMOS 5 PRODUCTOS
    val recentProducts = products.takeLast(5).reversed()

    Scaffold(
        bottomBar = { BottomBar(navController) }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color(0xFFF2F4F7))
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {

                Row(verticalAlignment = Alignment.CenterVertically) {

                    val iniciales = userName
                        .split(" ")
                        .mapNotNull { it.firstOrNull()?.toString() }
                        .take(2)
                        .joinToString("")

                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .background(Color(0xFF24476B), RoundedCornerShape(25.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(iniciales, color = Color.White)
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Text("Bienvenido,", color = Color.Gray)
                        Text(userName)
                    }
                }

                IconButton(onClick = { }) {
                    Icon(Icons.Default.Search, null)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                CardItem(
                    title = "$totalPrendas",
                    subtitle = "Total Prendas",
                    icon = Icons.Default.Inventory
                )

                CardItem(
                    title = if (lowStock) "Bajo" else "OK",
                    subtitle = "Stock",
                    icon = Icons.Default.Warning
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text("Inventario Reciente", fontSize = 18.sp)

                Text(
                    text = "Ver todo",
                    color = Color(0xFFE67E22),
                    modifier = Modifier.clickable {
                        navController.navigate("inventory")
                    }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            if (recentProducts.isEmpty()) {

                Text(
                    text = "No hay productos aún",
                    color = Color.Gray,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

            } else {

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    recentProducts.forEach { product ->
                        ProductCard(product)
                    }
                }
            }
        }
    }
}

// Las funciones CardItem y ProductCard quedan exactamente iguales...
@Composable
fun CardItem(title: String, subtitle: String, icon: ImageVector) {
    Card(
        modifier = Modifier
            .width(160.dp)
            .height(120.dp),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Icon(icon, null)
            Spacer(modifier = Modifier.height(10.dp))
            Text(title, fontSize = 20.sp)
            Text(subtitle, color = Color.Gray)
        }
    }
}

@Composable
fun ProductCard(product: ProductEntity) {
    val primaryColor = Color(0xFF243B53)
    val orange = Color(0xFFE67E22)

    val stockColor = when {
        product.cantidad <= 5 -> Color(0xFFFFCDD2)
        product.cantidad <= 15 -> Color(0xFFFFE0B2)
        else -> Color(0xFFC8E6C9)
    }

    Card(shape = RoundedCornerShape(20.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(Color(0xFFE6EEF5), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Checkroom, null, tint = primaryColor)
            }

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(product.nombre, fontSize = 16.sp, color = primaryColor)
                Text(product.categoria, color = Color.Gray, fontSize = 12.sp)
                Spacer(Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("$${product.precio}", color = orange)
                    Spacer(Modifier.width(10.dp))
                    Box(
                        modifier = Modifier
                            .background(stockColor, RoundedCornerShape(10.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text("${product.cantidad} uds.")
                    }
                }
            }
            Icon(Icons.Default.KeyboardArrowRight, null)
        }
    }
}