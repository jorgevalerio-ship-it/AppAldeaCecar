package co.edu.cecar.aldea.screen

import android.R.attr.font
import android.app.AlertDialog
import android.widget.Space
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Male
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.edu.cecar.aldea.R
import co.edu.cecar.aldea.validaciones.validarCambioPassword

@Composable
fun PantallaPerfil(){

    var  mostrarFormularioState by remember { mutableStateOf(false) }
    var  contrsenaActualState by remember { mutableStateOf("") }
    var  contrsenaNuevaState by remember { mutableStateOf("") }
    var confirmarContrsenaState by remember { mutableStateOf("") }
    var mensajeErrorState by remember { mutableStateOf("") }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        // 🔹 TARJETA FOTO DE PERFIL
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFF7F40)
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.PhotoCamera,
                    contentDescription = "Foto perfil"

                )

                Spacer(modifier = Modifier.width(16.dp))

                Text(
                    text = "Foto de perfil",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )

                Image(
                    painter = painterResource(R.drawable.perfil),
                    contentDescription = "Mi foto",
                    modifier = Modifier
                        .size(70.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            }
        }
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFF7F40)
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Nombre"

                )
                Spacer(modifier = Modifier.width(16.dp))
                Column() {
                    Text("Nombres Completos",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold

                    )
                    Text("Jorge Mario Valerio maury",
                        color = Color.LightGray
                    )

                }
            }
        }
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFF7F40))
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().
                padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "Email"
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column() {
                    Text("Correo Electronico",
                        color = Color.LightGray,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text("jorge.valerio@cecar.edu.co",
                        color = Color.LightGray)
                }
            }
        }
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFF7F40)
            )
        ) {
           Row(
               modifier = Modifier
                   .fillMaxWidth()
                   .padding(16.dp),
               verticalAlignment = Alignment.CenterVertically
           ) {
               Icon(
                   imageVector = Icons.Default.Phone,
                   contentDescription = "Telefono"
               )
               Spacer(modifier = Modifier.width(16.dp))
               Column() {
                   Text("Contacto",
                       color = Color.White,
                       fontSize = 16.sp,
                       fontWeight = FontWeight.Bold
                   )
                   Text("3028042791",
                           color = Color.LightGray
                   )

               }
           }
        }
        Card(modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFF7F40))) {


            Text(
                text = "Cambiar Contraseña",
                textAlign = TextAlign.Center,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .clickable {
                        mostrarFormularioState = true
                    }
                    .fillMaxWidth()
                    .padding(20.dp)
            )

        }
        if (mostrarFormularioState){
            AlertDialog(
                onDismissRequest = {
                    mostrarFormularioState = false
                },
                title = {
                    Text("Cambiar Contraseña")
                },
                text = {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if (mensajeErrorState.isNotEmpty()) {
                            Text(
                                text = mensajeErrorState,
                                color = Color.Red,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                        }

                        OutlinedTextField(
                            value = contrsenaActualState,
                            onValueChange = { contrsenaActualState = it },
                            label = { Text("Ingrese la contraseña actual") },
                            visualTransformation = PasswordVisualTransformation()
                        )

                        OutlinedTextField(
                            value = contrsenaNuevaState,
                            onValueChange = { contrsenaNuevaState = it },
                            label = { Text("Ingrese su nueva contraseña") },
                            visualTransformation = PasswordVisualTransformation()
                        )

                        OutlinedTextField(
                            value = confirmarContrsenaState,
                            onValueChange = { confirmarContrsenaState = it },
                            label = { Text("Confirmar contraseña nueva") },
                            visualTransformation = PasswordVisualTransformation()
                        )
                    }
                },

                confirmButton = {
                    Button(onClick = {
                        mensajeErrorState = validarCambioPassword(
                            contrsenaActualState,
                            contrsenaNuevaState,
                            confirmarContrsenaState
                        )

                        if (mensajeErrorState.isEmpty()) {
                            Toast.makeText(
                                context,
                                "Cambio de contraseña exitoso",
                                Toast.LENGTH_SHORT
                            ).show()

                            mostrarFormularioState = false
                            contrsenaActualState = ""
                            contrsenaNuevaState = ""
                            confirmarContrsenaState = ""
                            mensajeErrorState = ""
                        }
                    }) {
                        Text("Guardar")
                    }
                },

                dismissButton = {
                    OutlinedButton(onClick = {
                        contrsenaNuevaState = ""
                        contrsenaActualState = ""
                        confirmarContrsenaState = ""
                        mensajeErrorState = ""
                        mostrarFormularioState = false
                    }) {
                        Text("Cancelar")
                    }
                }
            )
        }
   }


}