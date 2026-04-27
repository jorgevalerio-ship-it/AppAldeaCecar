package co.edu.cecar.aldea.funcionesadicionales

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun filaTabla(
    codigo: String,
    asignatura: String,
    grupo: String,
    nota1: String,
    nota2: String,
    def: String,
    encabezado: Boolean = false
){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color.Gray)
            .background(if (encabezado) Color(0xFFEFEFEF) else Color.White)
            .padding(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(codigo, modifier = Modifier.weight(1f), fontSize = 11.sp)
        Text(asignatura, modifier = Modifier.weight(3f), fontSize = 11.sp)
        Text(grupo, modifier = Modifier.weight(1f), fontSize = 11.sp, textAlign = TextAlign.Center)
        Text(nota1, modifier = Modifier.weight(1f), fontSize = 11.sp, textAlign = TextAlign.Center)
        Text(nota2, modifier = Modifier.weight(1f), fontSize = 11.sp, textAlign = TextAlign.Center)
        Text(def, modifier = Modifier.weight(1f), fontSize = 11.sp, textAlign = TextAlign.Center)
    }

}