package com.villastock.villastock.ui.navigation



import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.villastock.villastock.ui.home.HomeScreen
import com.villastock.villastock.ui.login.LoginScreen
import com.villastock.villastock.ui.register.RegisterScreen
import com.villastock.villastock.ui.splash.SplashScreen


@Composable
fun NavGraph() {

    val navController = rememberNavController()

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
            LoginScreen(navController)
        }

        composable("register") {
            RegisterScreen(navController)
        }

        composable("home") {
            HomeScreen()
        }



    }
}