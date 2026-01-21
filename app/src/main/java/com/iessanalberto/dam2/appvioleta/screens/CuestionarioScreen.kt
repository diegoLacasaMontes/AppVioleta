package com.iessanalberto.dam2.appvioleta.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.iessanalberto.dam2.appvioleta.data.Pregunta
import com.iessanalberto.dam2.appvioleta.data.listaPreguntas
import com.iessanalberto.dam2.appvioleta.navigation.AppScreens
import com.iessanalberto.dam2.appvioleta.scaffold.MyMainTopAppBar

@Composable
fun CuestionarioScreen(navController: NavController) {
    var context = LocalContext.current
    var LAVANDA = Color(android.graphics.Color.parseColor("#AF69CD"))
    var PURPURA_OSCURO = Color(android.graphics.Color.parseColor("#4B0081"))
    Scaffold(
        topBar = { MyMainTopAppBar(titulo = "App Violeta", navController = navController) }
    ) {innerPadding ->
        LazyColumn (
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            for (pregunta in listaPreguntas) {
                item {
                    ListarPreguntas(pregunta)
                }
            }
            item {
                Button(
                    onClick = { navController.navigate(AppScreens.HexagonoScreen.route) },
                    colors = ButtonDefaults.buttonColors(containerColor = LAVANDA, contentColor = PURPURA_OSCURO)
                ) {
                    //todo crear hexagono, comprobar que haya respondido todas
                    Text(text = "Comprobar")
                }
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
fun ListarPreguntas(pregunta: Pregunta) {
    var multiplesRespuestas by remember { mutableStateOf(mapOf<String, Boolean>()) } // Para CheckBox
    var unicaRespuesta by remember { mutableStateOf("") }    // Para RadioButton

    Column (
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.Start
    ) {
        Text(text = pregunta.pregunta)
        for (respuesta in pregunta.respuestas) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(start = 16.dp)
            ) {
                // Se decide que tipo de respuesta tiene esta pregunta
                if (pregunta.respuestaUnica)
                {   // Seleccionar una unica respuesta
                    RadioButton(
                        selected = respuesta == unicaRespuesta,
                        onClick = {
                            unicaRespuesta = respuesta
                        }
                    )
                } else
                {   // Seleccionar una o más respuestas
                    Checkbox(
                        checked = multiplesRespuestas[respuesta] ?: false,
                        onCheckedChange = {
                            multiplesRespuestas = multiplesRespuestas.toMutableMap().apply {
                                put(respuesta, it)
                            }
                        }
                    )
                }

                // Se imprime la respuesta
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = respuesta)
            }
        }
        Spacer(modifier = Modifier.height(30.dp))
    }
}
