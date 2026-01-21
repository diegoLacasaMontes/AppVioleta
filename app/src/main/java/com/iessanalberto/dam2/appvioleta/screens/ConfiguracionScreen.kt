package com.iessanalberto.dam2.appvioleta.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.iessanalberto.dam2.appvioleta.scaffold.MyTitleTopAppBar

@Composable
fun ConfiguracionScreen(navController: NavHostController) {
    Scaffold (
        topBar = { MyTitleTopAppBar(titulo = "Ajustes") }
    ) { innerPadding ->
        Box (
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            Column (
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                // Guia cambiar icono manualmente:
                // File -> New -> Image Asset -> Cambiar Path del icono y del fondo -> Next -> Finish -> Eliminar 2 archivos en drawable
                BotonConfiguracionIcono("Cambiar icono")
                Spacer(modifier = Modifier.height(20.dp))

                // Ruta de donde se guarda el nombre de la aplicación: AppVioleta/app/src/main/res/values/strings.xml
                // Los documentos dentro de la carpeta res no se pueden modificar por codigo
                // Tal vez poner varias opciones y que el usuario eliga?
                BotonConfiguracionNombre("Cambiar nombre")
                Spacer(modifier = Modifier.height(20.dp))

                // No considero que cualquier usuario pueda crear un punto violeta,
                //  este tipo de modificaciones probablemente se deberia hacer desde la pagina oficial
                BotonConfiguracionPunto("Quiero volverme un punto violeta", navController)
                Spacer(modifier = Modifier.height(20.dp))

                BotonConfiguracionPunto("PENSAR MEJORES NOMBRES", navController)
            }
        }
    }
}

@Composable
fun BotonConfiguracionIcono(title: String) {
    val context = LocalContext.current
    Row {
        Button(
            onClick = {
                Toast.makeText(context, "Funcionalidad no implementada", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Black
            ),
            border = BorderStroke(2.dp, Color.Black),
            elevation = null
        ) {
            Text(
                text = title,
                color = Color.Black
            )
        }
    }
}

@Composable
fun BotonConfiguracionNombre(title: String) {
    val context = LocalContext.current
    Row {
        Button(
            onClick = {
                    Toast.makeText(context, "Funcionalidad no implementada", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Black
            ),
            border = BorderStroke(2.dp, Color.Black),
            elevation = null
        ) {
            Text(
                text = title,
                color = Color.Black
            )
        }
    }
}

@Composable
fun BotonConfiguracionPunto(title: String, navController: NavController) {
    Row {
        Button(
            onClick = { /*TODO*/ },
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Black
            ),
            border = BorderStroke(2.dp, Color.Black),
            elevation = null
        ) {
            Text(
                text = title,
                color = Color.Black
            )
        }
    }
}