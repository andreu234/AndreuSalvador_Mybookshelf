package com.example.andreusalvador_mybookshelf.screens

import android.app.Activity
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.andreusalvador_mybookshelf.R


@Composable
fun HomeScreen(navToDetail: (String) -> Unit){

    var nombre by rememberSaveable{
        mutableStateOf("")
    }
        Box(modifier = Modifier
            .fillMaxSize()
            .padding(top = 50.dp)) {
            LogoApp(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 90.dp)
            )
            Registro( nombre = nombre,
                alCambiar = {nombre = it},
                modifier = Modifier
                    .align(Alignment.Center),
                navToDetail = navToDetail
            )
            Text("Versión 1.0. Andreu Salvador",
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 15.dp)
            )
        }
}


@Composable
fun LogoApp(modifier: Modifier){

    Image(
        painter = painterResource(id = R.drawable.logo),
        contentDescription = "img",
        contentScale = ContentScale.Crop,
        modifier = modifier
            .size(200.dp)
    )
}

@Composable
fun Registro(modifier: Modifier, navToDetail: (String) -> Unit, nombre: String, alCambiar: (String) -> Unit){
    var user by rememberSaveable{mutableStateOf("") }
    var contrasenya by rememberSaveable{mutableStateOf("") }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        var visible by  remember{ mutableStateOf(false)}
        TextField(
            value =  user,
            onValueChange = {user = it;alCambiar(it)},
            placeholder = {Text("Usuario")},
        )
        TextField(
            value =  contrasenya,
            onValueChange = {contrasenya = it},
            placeholder = {Text("Contraseña")},
            trailingIcon = {
                IconButton(onClick = {
                    if (visible == true){
                        visible = false
                    } else{
                        visible = true
                    }
                }){
                    Image(painterResource(id = R.drawable.ojo),
                        contentDescription = "ocultar/mostrar contraseña")
                }
            },
            visualTransformation = if (visible){
                VisualTransformation.None
            }else{
                PasswordVisualTransformation()
            }
        )
        Row() {
            Button(onClick = {
                navToDetail(nombre)
            },
                Modifier.padding(end = 5.dp)) {
                Text("Iniciar Sesión")
            }
            Button(onClick = {
                navToDetail(nombre)
            }) {
                Text("Registrarse")
            }
        }
        Row() {
            val context = LocalContext.current
            IconButton(onClick = {
                Toast.makeText(
                    context,
                    "Función no implementada",
                    Toast.LENGTH_SHORT
                ).show()
            },
                Modifier.size(30.dp)
            ) {
                Image(painterResource(id = R.drawable.google),
                    contentDescription = "logo de google")
            }
            Text("Iniciar sesión con Google",
                Modifier.padding(start = 5.dp)
                    .align(Alignment.CenterVertically))
        }

    }

}

