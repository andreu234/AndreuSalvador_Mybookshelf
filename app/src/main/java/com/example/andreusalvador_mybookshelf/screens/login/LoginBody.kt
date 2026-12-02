package com.example.andreusalvador_mybookshelf.screens.login

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.andreusalvador_mybookshelf.R

@Composable
fun Body(
    goToHome: (String) -> Unit,
    loginViewModel: LoginViewModel
){
    val userName by loginViewModel.userName.observeAsState("")
    val password by loginViewModel.password.observeAsState("")


    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        UserName(userName) { loginViewModel.onLoginChange(userName =  it, password = password) }
        Password(password) { loginViewModel.onLoginChange(userName = userName, password = it) }
        var visible by  remember{ mutableStateOf(false)}
        TextField(
            value =  userName,
            onValueChange = {},
            placeholder = {Text("Usuario")},
        )
        TextField(
            value =  password,
            onValueChange = {},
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
                goToHome(userName)
            },
                Modifier.padding(end = 5.dp)) {
                Text("Iniciar Sesión")
            }
            Button(onClick = {
                goToHome(userName)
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

@Composable
fun UserName(userName: String, updateUserName: (String) -> Unit) {
    TextField(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 48.dp,
                vertical = 12.dp
            ),
        value = userName,
        onValueChange = { updateUserName(it) },
        placeholder = {
            Text(
                text = "User name",
                color = Color.Gray,
                fontStyle = FontStyle.Italic
            )
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
    )
}

@Composable
fun Password(password: String, updatePassword: (String) -> Unit) {
    var passVisibility by rememberSaveable { mutableStateOf(false) }
    TextField(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 48.dp,
                vertical = 12.dp
            ),
        value = password,
        onValueChange = { updatePassword(it) },
        placeholder = {
            Text(
                text = "Password",
                color = Color.Gray,
                fontStyle = FontStyle.Italic
            )
        },
        trailingIcon = {
            val eyeIcon = if (passVisibility) R.drawable.ojo
            else R.drawable.ojo_blanco
            Icon(
                painter = painterResource(eyeIcon),
                contentDescription = if (passVisibility) "Password is visible"
                else "Passowrd is hidden",
                modifier = Modifier.clickable { passVisibility = !passVisibility })
        },
        visualTransformation = if (passVisibility) PasswordVisualTransformation()
        else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
    )
}