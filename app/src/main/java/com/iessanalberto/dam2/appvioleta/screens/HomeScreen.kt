package com.iessanalberto.dam2.appvioleta.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import com.iessanalberto.dam2.appvioleta.navigation.AppScreens
import com.iessanalberto.dam2.appvioleta.scaffold.MyMainActionButton
import com.iessanalberto.dam2.appvioleta.scaffold.MyMainTopAppBar

@Composable
fun HomeScreen(navController: NavHostController) {
    val SAM = LatLng(42.523114, -0.364410)
    val LAVANDA = Color(android.graphics.Color.parseColor("#AF69CD"))
    val PURPURA_OSCURO = Color(android.graphics.Color.parseColor("#4B0081"))
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(SAM, 10f)
    }

    Scaffold(
        topBar = { MyMainTopAppBar(titulo = "App Violeta", navController = navController) },
        floatingActionButton = { MyMainActionButton(titulo = "AYUDA", navController = navController) }
    ) {innerPaddin ->
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPaddin),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Surface (
                modifier = Modifier
                    .width(300.dp)
                    .height(300.dp)
                    .border(BorderStroke(2.dp, Color.Gray))
            ) {
                GoogleMap(
                    modifier = Modifier.fillMaxSize(),
                    cameraPositionState = cameraPositionState
                ) {
                    Marker(
                        state = MarkerState(position = SAM),
                        title = "San Alberto Magno",
                        snippet = "San Alberto Magno"
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = { navController.navigate(AppScreens.CuestionaarioScreen.route) },
                colors = ButtonDefaults.buttonColors(containerColor = LAVANDA, contentColor = PURPURA_OSCURO)
            ) {
                Text(text = "Comprobar relación")
            }
        }
    }
}