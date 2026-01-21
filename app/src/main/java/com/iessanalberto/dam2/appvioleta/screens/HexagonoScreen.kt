package com.iessanalberto.dam2.appvioleta.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.center
import androidx.compose.ui.graphics.Color
import android.graphics.Paint
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.iessanalberto.dam2.appvioleta.scaffold.MyMainTopAppBar

@Composable
fun HexagonoScreen(navController: NavController) {
    var LAVANDA = Color(android.graphics.Color.parseColor("#AF69CD"))
    var PURPURA_OSCURO = Color(android.graphics.Color.parseColor("#4B0081"))

    Scaffold(
        topBar = { MyMainTopAppBar(titulo = "App Violeta", navController = navController) }
    ) { innerPaddin ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPaddin),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            DrawHexagon(Modifier.size(300.dp), Color.Black, 3.dp)
        }
    }
}

@Composable
fun DrawHexagon(modifier: Modifier, color: Color, strokeWidth: Dp) {
    Canvas(modifier = modifier) {
        // Define el camino del hexágono
        val hexagonPath = Path().apply {
            moveTo(size.width / 2, 0f)
            lineTo(size.width, size.height / 4)
            lineTo(size.width, size.height * 3 / 4)
            lineTo(size.width / 2, size.height)
            lineTo(0f, size.height * 3 / 4)
            lineTo(0f, size.height / 4)
            close()
        }

        rotate(degrees = -90f, pivot = size.center) {
            // Dibuja el hexágono en el canvas con un grosor de línea de 5dp
            drawPath(hexagonPath, color = color, style = Stroke(width = strokeWidth.toPx()))

//            // Define las palabras para cada esquina del hexágono
//            val words = listOf("Esta", "Puta", "Mierda", "No", "Funciona", "Nunca")
//
//            // Define la distancia desde el centro del hexágono para colocar las palabras
//            val distance = size.width / 2
//
//            words.forEachIndexed { index, word ->
//                val angle = Math.PI / 3 * index // Calcula el ángulo para cada esquina
//                val x = (size.width / 2 + distance * Math.cos(angle)).toFloat() // Calcula la posición x
//                val y = (size.height / 2 + distance * Math.sin(angle)).toFloat() // Calcula la posición y
//
//                // Dibuja la palabra en la posición calculada
//                drawContext.canvas.nativeCanvas.drawText(word, x, y, Paint())
//            }
        }
    }
}