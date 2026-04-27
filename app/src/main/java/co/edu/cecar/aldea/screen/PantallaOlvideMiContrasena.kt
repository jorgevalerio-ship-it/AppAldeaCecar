package co.edu.cecar.aldea.screen

import android.R.attr.enabled
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.edu.cecar.aldea.validaciones.validarusuario

@Composable
fun PantallaOlvideMiContrasena(
    NavegarPantallaLogin: () -> Unit

){

    var usuarioState by remember { mutableStateOf("") }
    val botonHabilitado = usuarioState.isNotBlank()
    var  error by remember { mutableStateOf("") }

    val context = LocalContext.current


    Column(modifier = Modifier.padding(16.dp).padding(top = 30.dp)) {
        Text("Reestablecer Contraseña",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            fontStyle = FontStyle.Italic,
            color = Color.Blue
        )

        OutlinedTextField(
            value = usuarioState,
            onValueChange = { usuarioState = it },
            label = { Text("Ingrese Usuario o correo") },
            modifier = Modifier.fillMaxWidth()
        )
        if (error.isNotEmpty()) {
            Text(
                text = error,
                color = Color.Red,
                fontSize = 13.sp,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Button(
            onClick = {
                if (validarusuario(usuarioState)){
                    NavegarPantallaLogin()
                }else{
                    error = "Error: debe ser  el correo institucional"
                }
                Toast.makeText(
                    context,
                    "Correo de reestablecimiento enviado",
                    Toast.LENGTH_SHORT
                ).show()

            },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
            enabled = botonHabilitado
        ) {
            Text("Enviar")
        }
        Text(
            text = "Volver a Login",
            color = Color(0xFFC2D500),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .clickable { NavegarPantallaLogin() }
                .fillMaxWidth()
                .padding(top = 20.dp)
        )
    }

}
