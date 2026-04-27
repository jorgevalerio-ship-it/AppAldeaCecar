package co.edu.cecar.aldea.screen

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.edu.cecar.aldea.funcionesadicionales.filaTabla
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun PantallaNotas(){
    val fecha = LocalDate.now().format(DateTimeFormatter.ofPattern("dd 'de' MMMM 'de' yyyy")

    )

    val hora = LocalTime.now().format(
        DateTimeFormatter.ofPattern("HH:mm:ss")
    )


    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(3.dp),
        verticalArrangement = Arrangement.spacedBy(-4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = fecha,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(text = hora,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold)
        }
        Text("CORPORACION UNIVERSITARIA DEL CARIBE- CECAR",
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.padding(vertical = 0.dp))
        Text("Notas Registradas",
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))


        Text("Programa: 181 INGENIERIA DE SISTEMAS",
            fontSize = 12.sp
        )
        Text("Pensum: A272",fontSize = 12.sp)
        Text("Periodo: 20261 - 2026 - PRIMER PERIODO",fontSize = 12.sp)
        Text("Estudiante: 1102229950 VALERIO MAURY JORGE MARIO",fontSize = 12.sp)

        Spacer(modifier = Modifier.height(12.dp))

        filaTabla(
            "COD.", "ASIGNATURA", "GRUPO", "Nota 1", "Nota 2", "DEF.",
            encabezado = true
        )

        filaTabla("00063", "ARQUITECTURA DE LOS COMPUTADORES", "2", "5.00", "0.00", "2")
        filaTabla("03268", "ESTADISTICA INFERENCIAL", "2", "4.30", "0.00", "1.3")
        filaTabla("04618", "INGENIERIA ECONOMICA", "3", "4.40", "0.00", "1.4")
        filaTabla("04619", "PROGRAMACIÓN Y TECNOLOGÍA MÓVIL", "3", "4.20", "0.00", "1.7")
        filaTabla("04620", "ESTRUCTURA DE DATOS Y ANÁLISIS DE ALGORITMOS", "1", "3.40", "0.00", "1.3")
        filaTabla("04621", "ANÁLISIS DE TÉCNICAS NUMÉRICAS", "2", "4.00", "0.00", "1.6")

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "NOTA: LA INFORMACIÓN PRESENTADA EN ESTA PÁGINA SOLO ES DE CONSULTA Y NO SE CONSIDERA UN DOCUMENTO OFICIAL",
            color = Color.Red,
            fontSize = 10.sp
        )

    }

}

