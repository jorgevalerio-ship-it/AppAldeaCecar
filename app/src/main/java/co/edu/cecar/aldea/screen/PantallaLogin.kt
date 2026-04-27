package co.edu.cecar.aldea.screen



import android.R.attr.enabled
import android.content.Context
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.Image

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.edit
import co.edu.cecar.aldea.R
import co.edu.cecar.aldea.validaciones.validarusuario


@Composable
fun PantallaLogin(

    navegarAPantallaInicio: () -> Unit,
    navegarAPatallaRestablecerContrasena: () -> Unit
) {
    var usuarioState by remember { mutableStateOf("") }
    var contrasenaState by remember { mutableStateOf("") }

    val context = LocalContext.current
    var  error by remember { mutableStateOf("") }

    

    val BotonHabilitado = usuarioState.isNotBlank() && contrasenaState.isNotBlank()

    Column(modifier = Modifier.size(400.dp),verticalArrangement = Arrangement.Center) {
    Image(
        painter = painterResource(R.drawable.logo_acreditacion

        ),
        contentDescription = " logo acreditacion CECAR",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .fillMaxSize()
            .alpha(0.2f).padding()


    )
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 80.dp, start = 20.dp, end = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = usuarioState,
            onValueChange = { usuarioState = it},
            label = { Text("Usuario") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(10.dp))


        if (error.isNotEmpty()) {
            Text(
                text = error,
                color = Color.Red,
                fontSize = 13.sp,
                modifier = Modifier.fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = contrasenaState,
            onValueChange = { contrasenaState = it},
            label = { Text("Contraseña") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            )
        )


        Spacer(modifier = Modifier.height(10.dp))



        Button(

            onClick = {
                if (validarusuario(usuarioState)){
                    val  prefs  = context.getSharedPreferences("Aldea", Context.MODE_PRIVATE)
                    prefs.edit() {
                        putBoolean("Logeado",true)
                    }




                    navegarAPantallaInicio()
                }else{
                    error = "el usurio debe ser el correo institucional"
                }

             },
            modifier = Modifier.fillMaxWidth(),
            enabled = BotonHabilitado

        ) {
            Text("Iniciar")
        }


        val activity = LocalActivity.current

        Spacer(modifier = Modifier.height(80.dp))

        OutlinedButton(
            onClick = {
                activity?.finish()

            },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Salir")
        }


        Text(
            text = "Olvidé mi contraseña",
            textAlign = TextAlign.Center,
            modifier = Modifier.clickable{ navegarAPatallaRestablecerContrasena()}
                .fillMaxWidth()
                .padding(top = 20.dp)
        )

    }
}

