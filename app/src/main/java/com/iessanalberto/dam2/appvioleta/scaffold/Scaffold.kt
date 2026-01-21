package com.iessanalberto.dam2.appvioleta.scaffold

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.iessanalberto.dam2.appvioleta.navigation.AppScreens

// Variables globales para seleccionar los colores de la aplicacion
var PURPURA_OSCURO = Color(android.graphics.Color.parseColor("#7F00DB"))
var BLANCO = Color(android.graphics.Color.parseColor("#FFFFFF"))

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTitleTopAppBar(titulo: String) {
    CenterAlignedTopAppBar(
        title = { Text(text = titulo) },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = PURPURA_OSCURO,
            titleContentColor = BLANCO,
            navigationIconContentColor = BLANCO
        )
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyMainTopAppBar(titulo: String, navController: NavController) {
    CenterAlignedTopAppBar(
        title = { Text(text = titulo) },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = PURPURA_OSCURO,
            titleContentColor = BLANCO,
            navigationIconContentColor = BLANCO
        ), navigationIcon = {
            IconButton(onClick = { navController.navigate(AppScreens.ConfiguracionScreen.route) }) {
                Icon(imageVector = Icons.Filled.Menu, contentDescription = "Menu")
            }
        }
    )
}

@Composable
fun MyMainActionButton(titulo: String, navController: NavController) {
    FloatingActionButton(
        onClick = { navController.navigate(AppScreens.AyudaScreen.route) }
    ) {
        Text(text = titulo)
    }
}