package com.villastock.villastock.ui.inventory

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import com.villastock.villastock.viewmodel.ProductViewModel
import com.villastock.villastock.data.local.entity.ProductEntity

@Composable
fun InventoryScreen(
    navController: NavController,
    viewModel: ProductViewModel,
    userEmail: String // 1. MODIFICADO AQUÍ: Agregamos el email como parámetro obligatorio
) {

    val primaryColor = Color(0xFF243B53)
    val lightGray = Color(0xFFF4F6F8)

    var search by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("Todos") }

    val filters = listOf("Todos", "Hombre", "Mujer", "Infantil", "Accesorios")

    // 2. MODIFICADO AQUÍ: Escuchamos los cambios de userEmail y filtramos por el usuario activo
    LaunchedEffect(userEmail) {
        viewModel.loadProducts(userEmail)
    }

    val filteredProducts = viewModel.products
        .sortedByDescending { it.id }
        .filter {
            (selectedFilter == "Todos" || it.categoria == selectedFilter) &&
                    it.nombre.contains(search, ignoreCase = true)
        }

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

            Row(verticalAlignment = Alignment.CenterVertically) {

                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
                }

                Text("Inventario", fontSize = 22.sp, color = primaryColor)
            }

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                placeholder = { Text("Buscar prenda...") },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp)
            )

            Spacer(Modifier.height(16.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.horizontalScroll(rememberScrollState())
            ) {
                filters.forEach { filter ->

                    val selected = filter == selectedFilter

                    Box(
                        modifier = Modifier
                            .background(
                                if (selected) primaryColor else Color.White,
                                RoundedCornerShape(20.dp)
                            )
                            .clickable { selectedFilter = filter }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            filter,
                            color = if (selected) Color.White else primaryColor
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {

                items(filteredProducts) { product ->
                    ProductCard(product)
                }
            }
        }
    }
}

// La función ProductCard queda idéntica...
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