package com.iessanalberto.dam2.appvioleta.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.iessanalberto.dam2.appvioleta.R
import com.iessanalberto.dam2.appvioleta.navigation.AppScreens
import com.iessanalberto.dam2.appvioleta.scaffold.MyTitleTopAppBar

@Composable
fun RegisterScreen(navController: NavHostController) {
    var user by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var password2 by rememberSaveable { mutableStateOf("") }
    var ocultarPassword by rememberSaveable { mutableStateOf(true) }
    var ocultarPassword2 by rememberSaveable { mutableStateOf(true) }
    var context = LocalContext.current
    val auth : FirebaseAuth = Firebase.auth


    Scaffold(
        topBar = { MyTitleTopAppBar(titulo = "Registrarse") }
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

            // Entrada de usuario
            OutlinedTextField(
                value = user,
                onValueChange = {user = it},
                label = { Text(text = "E-Mail") },
                singleLine = true
            )
            Spacer(modifier = Modifier.height(20.dp))

            // Entrada de contraseña
            OutlinedTextField(
                value = password,
                onValueChange = {password = it},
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

            // Entrada de contraseña 2
            OutlinedTextField(
                value = password2,
                onValueChange = {password2 = it},
                label = { Text(text = "Confirmar Contraseña") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                singleLine = true,
                visualTransformation =
                if (ocultarPassword2) {
                    PasswordVisualTransformation()
                } else {
                    VisualTransformation.None
                },
                trailingIcon = {
                    IconButton(onClick = { ocultarPassword2 = !ocultarPassword2 }) {
                        val vector = painterResource(id = R.drawable.ojoocultar)
                        Icon(painter = vector, contentDescription = "Ocultar contraseña")
                    }
                }
            )
            Spacer(modifier = Modifier.height(20.dp))

            // Boton de inicio de registrarse
            Button(onClick = {
                when {
                    user.isBlank() || password.isBlank() || password2.isBlank() -> { // Hay al menos un campo vacío
                        Toast.makeText(context, "Por favor, complete todos los campos.", Toast.LENGTH_SHORT).show()
                    }
                    !user.contains("@") -> { // Correo electrónico no válido
                        Toast.makeText(context, "Por favor, introduzca una dirección de correo electrónico válida.", Toast.LENGTH_SHORT).show()
                    }
                    password.length < 6 -> { // Contraseña no segura
                        Toast.makeText(context, "La contraseña debe tener al menos 6 caracteres.", Toast.LENGTH_SHORT).show()
                    }
                    password != password2 -> { // Password2 no coincide con Password
                        Toast.makeText(context, "Las contraseñas no coinciden.", Toast.LENGTH_SHORT).show()
                    }
                    else -> { // Todas las condiciones son correctas, intenta registrar al usuario
                        auth.createUserWithEmailAndPassword(user, password).addOnCompleteListener { task ->
                            if (task.isSuccessful) { // Cuenta creada con éxito
                                Toast.makeText(context, "¡Registro exitoso! Bienvenido.", Toast.LENGTH_SHORT).show()
                                navController.navigate(AppScreens.HomeScreen.route)
                            } else { // La cuenta introducida ya existe
                                Toast.makeText(context, "Esta cuenta ya está registrada. Por favor, inicie sesión.", Toast.LENGTH_SHORT).show()
                            }
                        }
                    }
                }
            }) {
                Text(text = "Registrarse")
            }
        }
    }
}