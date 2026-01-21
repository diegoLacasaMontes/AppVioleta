package com.iessanalberto.dam2.appvioleta.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.iessanalberto.dam2.appvioleta.R
import com.iessanalberto.dam2.appvioleta.navigation.AppScreens
import com.iessanalberto.dam2.appvioleta.scaffold.MyTitleTopAppBar

@Composable
fun LoginScreen(navController: NavHostController) {
    var user by rememberSaveable { mutableStateOf("") }
    var passwd by rememberSaveable { mutableStateOf("") }
    var context = LocalContext.current
    var ocultarPassword by rememberSaveable { mutableStateOf(true) }
    var LAVANDA = Color(android.graphics.Color.parseColor("#AF69CD"))
    var PURPURA_OSCURO = Color(android.graphics.Color.parseColor("#4B0081"))
    val auth : FirebaseAuth = Firebase.auth
    val CT_Registrarse = buildAnnotatedString {
        withStyle(
            style = SpanStyle(
                color = Color.Blue,
                textDecoration = TextDecoration.Underline
            )
        ) {
            append("Registrarse")
        }
    }
    val CT_Invitado = buildAnnotatedString {
        withStyle(
            style = SpanStyle(
                color = Color.Blue,
                textDecoration = TextDecoration.Underline
            )
        ) {
            append("Invitado")
        }
    }

    Scaffold(
        topBar = { MyTitleTopAppBar(titulo = "Iniciar Sesion") }
    ){innerPadding ->
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            // Logo
            Image(
                painter = painterResource(id = R.drawable.fp_factoria_de_proyectos),
                contentDescription = "Logo factoria de proyectos"
            )
            Spacer(modifier = Modifier.height(100.dp))

            // Entrada de E-Mail
            OutlinedTextField(
                value = user,
                onValueChange = {user = it},
                label = { Text(text = "E-Mail") },
                singleLine = true
            )
            Spacer(modifier = Modifier.height(20.dp))

            // Entrada de contraseña
            OutlinedTextField(
                value = passwd,
                onValueChange = {passwd = it},
                label = { Text(text = "Contraseña") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                singleLine = true,
                visualTransformation =
                if (ocultarPassword) {
                    PasswordVisualTransformation()
                } else {
                    VisualTransformation.None
                },
                trailingIcon = {
                    IconButton(onClick = { ocultarPassword = !ocultarPassword }) {
                        val vector = painterResource(id = R.drawable.ojoocultar)
                        Icon(painter = vector, contentDescription = "Ocultar contraseña")
                    }
                }
            )
            Spacer(modifier = Modifier.height(20.dp))

            // Boton de iniciar sesion
            Button(
                onClick = {
                // Autenticación mediante correo electrónico y contraseña (previamente registrado en Firebase)
                auth.signInWithEmailAndPassword(user,passwd).addOnCompleteListener{
                        task ->
                    if (task.isSuccessful) {
                        Toast.makeText(context, "Conectado", Toast.LENGTH_SHORT).show()
                        navController.navigate(AppScreens.HomeScreen.route)
                    } else {
                        Toast.makeText(context, "Usuario y/o contraseña incorrectos", Toast.LENGTH_SHORT).show()
                    }
                }
            },
                colors = ButtonDefaults.buttonColors(containerColor = LAVANDA, contentColor = PURPURA_OSCURO)
            ) {
                Text(text = "Iniciar Sesion")
            }
            Spacer(modifier = Modifier.height(20.dp))

            Row {
                // Texto registrarse
                ClickableText(text = CT_Registrarse, onClick = { navController.navigate(AppScreens.RegisterScreen.route) })

                Spacer(modifier = Modifier.width(20.dp))
                // Texto invitado
                ClickableText(text = CT_Invitado, onClick = {
                    auth.signInAnonymously()
                    navController.navigate(AppScreens.HomeScreen.route)
                })
            }
        }
    }
}