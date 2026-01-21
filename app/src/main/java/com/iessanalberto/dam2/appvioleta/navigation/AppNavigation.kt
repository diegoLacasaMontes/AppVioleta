package com.iessanalberto.dam2.appvioleta.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.iessanalberto.dam2.appvioleta.screens.AyudaScreen
import com.iessanalberto.dam2.appvioleta.screens.ConfiguracionScreen
import com.iessanalberto.dam2.appvioleta.screens.CuestionarioScreen
import com.iessanalberto.dam2.appvioleta.screens.HexagonoScreen
import com.iessanalberto.dam2.appvioleta.screens.HomeScreen
import com.iessanalberto.dam2.appvioleta.screens.LoginScreen
import com.iessanalberto.dam2.appvioleta.screens.RegisterScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = AppScreens.LoginScreen.route) {
        composable(route = AppScreens.LoginScreen.route) { LoginScreen(navController) }
        composable(route = AppScreens.RegisterScreen.route) { RegisterScreen(navController) }
        composable(route = AppScreens.HomeScreen.route) { HomeScreen(navController) }
        composable(route = AppScreens.CuestionaarioScreen.route) { CuestionarioScreen(navController) }
        composable(route = AppScreens.HexagonoScreen.route) { HexagonoScreen(navController) }
        composable(route = AppScreens.ConfiguracionScreen.route) { ConfiguracionScreen(navController) }
        composable(route = AppScreens.AyudaScreen.route) { AyudaScreen(navController) }
    }
}