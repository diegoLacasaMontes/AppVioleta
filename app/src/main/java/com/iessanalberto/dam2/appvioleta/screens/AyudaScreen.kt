package com.iessanalberto.dam2.appvioleta.screens

import android.content.Intent
import android.net.Uri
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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat.startActivity
import androidx.navigation.NavController
import com.iessanalberto.dam2.appvioleta.scaffold.MyTitleTopAppBar

@Composable
fun AyudaScreen(navController: NavController) {
    Scaffold (
        topBar = { MyTitleTopAppBar(titulo = "Ayudas") }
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
                BotonAyuda("Visitar página oficial", "https://violenciagenero.igualdad.gob.es/informacionUtil/PuntoVioleta/home.htm")
                Spacer(modifier = Modifier.height(20.dp))

                BotonAyuda("Descargar guía Puntos Violeta", "https://violenciagenero.igualdad.gob.es/informacionUtil/PuntoVioleta/GuiaViolenciaPuntoVioleta.pdf")
                Spacer(modifier = Modifier.height(20.dp))

                BotonAyuda("¿Qué hacer si sufro violencia de género?", "https://violenciagenero.igualdad.gob.es/informacionUtil/queHacer/home.htm")
                Spacer(modifier = Modifier.height(20.dp))

                BotonAyuda("Consejos de autoprotección", "https://violenciagenero.igualdad.gob.es/informacionUtil/autoproteccion/home.htm")
                Spacer(modifier = Modifier.height(20.dp))

                BotonAyuda("Estadísticas de femicidios", "https://violenciagenero.igualdad.gob.es/violenciaEnCifras/victimasMortales/fichaMujeres/home.htm")
            }
        }
    }
}

@Composable
fun BotonAyuda(title: String, enlace: String) {
    val context = LocalContext.current

    Row(
        modifier = Modifier.padding(8.dp)
    ) {
        Button(
            onClick = {
                val intent = Intent(Intent.ACTION_VIEW)
                intent.data = Uri.parse(enlace)
                startActivity(context, intent, null)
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
