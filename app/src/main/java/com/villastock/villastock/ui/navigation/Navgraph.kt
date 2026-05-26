package com.villastock.villastock.ui.navigation // Ajusta el package si el tuyo es diferente

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.villastock.villastock.ui.home.HomeScreen
import com.villastock.villastock.ui.inventory.InventoryScreen
import com.villastock.villastock.ui.login.LoginScreen
import com.villastock.villastock.ui.register.RegisterScreen
import com.villastock.villastock.ui.splash.SplashScreen
import com.villastock.villastock.ui.addproduct.AddProductScreen // IMPORTADO AQUÍ
import android.app.Application
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.villastock.villastock.data.local.db.AppDatabase
import com.villastock.villastock.data.repository.ProductRepository
import com.villastock.villastock.data.repository.UserRepository
import com.villastock.villastock.ui.settings.SettingsScreen
import com.villastock.villastock.ui.settings.TermsScreen
import com.villastock.villastock.viewmodel.AuthViewModel
import com.villastock.villastock.viewmodel.AuthViewModelFactory
import com.villastock.villastock.viewmodel.ProductViewModel
import com.villastock.villastock.viewmodel.ProductViewModelFactory

@Composable
fun NavGraph() {

    val navController = rememberNavController()
    val context = LocalContext.current

    val database = AppDatabase.getDatabase(context)
    val repository = UserRepository(database.userDao())
    val factory = AuthViewModelFactory(repository)
    val authViewModel: AuthViewModel = viewModel(factory = factory)
    val productRepository = ProductRepository(database.productDao())
    val productFactory = ProductViewModelFactory(productRepository)
    val productViewModel: ProductViewModel = viewModel(factory = productFactory)

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        composable("splash") {
            SplashScreen(
                onNavigateToHome = {
                    navController.navigate("login") {
                        popUpTo("splash") { inclusive = true }
                    }
                }
            )
        }

        composable("login") {
            LoginScreen(navController, authViewModel)
        }

        composable("register") {
            RegisterScreen(navController, authViewModel)
        }

        composable("home") {
            // MODIFICADO: Agregamos userEmail extrayéndolo de la sesión activa
            HomeScreen(
                navController,
                productViewModel,
                userName = authViewModel.user?.nombre ?: "Usuario",
                userEmail = authViewModel.user?.email ?: ""
            )
        }

        composable("addProduct") {
            // MODIFICADO: Ahora le inyectamos el authViewModel para que pueda firmar el producto
            AddProductScreen(
                navController,
                productViewModel,
                authViewModel
            )
        }

        composable("inventory") {
            // MODIFICADO: Le pasamos el email para que liste solo lo de este usuario
            InventoryScreen(
                navController,
                productViewModel,
                userEmail = authViewModel.user?.email ?: ""
            )
        }

        composable("settings") {
            SettingsScreen(
                navController,
                userName = authViewModel.user?.nombre ?: "Usuario",
                email = authViewModel.user?.email ?: ""
            )
        }

        composable("terms") {
            TermsScreen(navController)
        }
    }
}