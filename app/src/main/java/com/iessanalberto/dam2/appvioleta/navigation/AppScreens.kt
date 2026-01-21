package com.iessanalberto.dam2.appvioleta.navigation

sealed class AppScreens(val route: String) {
    data object LoginScreen: AppScreens(route = "login_screen")
    data object RegisterScreen: AppScreens(route = "register_screen")
    data object HomeScreen: AppScreens(route = "home_screen")
    data object CuestionaarioScreen: AppScreens(route = "cuestionario_screen")
    data object HexagonoScreen: AppScreens(route = "hexagono_screen")
    data object ConfiguracionScreen: AppScreens(route = "configuracion_screen")
    data object AyudaScreen: AppScreens(route = "ayuda_screen")
}
