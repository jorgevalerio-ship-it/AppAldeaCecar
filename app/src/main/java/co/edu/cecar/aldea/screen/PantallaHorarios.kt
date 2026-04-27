package co.edu.cecar.aldea.screen

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key.Companion.Ro
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun PantallaHorarios() {
    val fecha = LocalDate.now().format(
        DateTimeFormatter.ofPattern("dd 'de' MMMM 'de' yyyy")
    )

    val hora = LocalTime.now().format(
        DateTimeFormatter.ofPattern("HH:mm:ss")
    )
    val scrollHorizontal = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = fecha,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = hora,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Text(
            text = "CORPORACION UNIVERSITARIA DEL CARIBE- CECAR",
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = "Horarios",
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row {
            Text("Periodo: ", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Text("20261", fontSize = 12.sp)

            Spacer(modifier = Modifier.weight(1f))

            Text("Nivel Actual:", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Text(" 5", fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }

        Row {
            Text("Estudiante: ", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Text("1102229950-VALERIO MAURY JORGE MARIO", fontSize = 12.sp)
        }

        Spacer(modifier = Modifier.height(12.dp))
        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp, horizontal = 0.dp)) {
            Row(
                modifier = Modifier.horizontalScroll(scrollHorizontal)
            ) {

                Text(
                    text = "Lunes",
                    modifier = Modifier.width(160.dp),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Martes",
                    modifier = Modifier.width(160.dp),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Miércoles",
                    modifier = Modifier.width(160.dp),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Jueves",
                    modifier = Modifier.width(160.dp),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Viernes",
                    modifier = Modifier.width(160.dp),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
        }



        Row(
            modifier = Modifier.horizontalScroll(scrollHorizontal)
        ) {
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp, horizontal = 2.dp)) {
                Column(modifier = Modifier
                    .width(160.dp)
                    .padding(6.dp)) {
                    Text(
                        """
                            PROGRAMACION Y TECNOLOGIA MOVIL
                             GRUPO: 3
                             Aula. Laboratorio de Analítica de 
                             Datos - Aula G3-206
                            6:00 am - 9:00 am
                        """.trimIndent(),
                        modifier = Modifier
                            .width(160.dp)
                            .padding(6.dp),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    HorizontalDivider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp),
                        thickness = 1.dp,
                        color = Color.Black
                    )
                    Column(modifier = Modifier
                        .width(160.dp)
                        .padding(6.dp)) {

                        Text("""
                            ESTADISTICA INFERENCIAL
                            Grupo. 2
                             Aula. Sala C Blq A
                            2:00 pm - 4:00 pm
                        """.trimIndent(),
                         modifier = Modifier
                            .width(160.dp)
                           .padding(6.dp),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                        HorizontalDivider(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp),
                            thickness = 1.dp,
                            color = Color.Black
                        )
                    }
                    Column(modifier = Modifier
                        .width(160.dp)
                        .padding(6.dp)) {

                        Text("""
                            ANÁLISIS DE TÉCNICAS NUMÉRICAS
                            Grupo. 2
                            4:00 pm - 6:00 pm
                        """.trimIndent(),
                            modifier = Modifier
                                .width(160.dp)
                                .padding(6.dp),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp, horizontal = 2.dp)) {
                Text(
                    text = "dia libre",
                    modifier = Modifier.width(160.dp),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center


                )
            }

            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp, horizontal = 2.dp)) {
                Column(modifier = Modifier
                    .width(160.dp)
                    .padding(6.dp)) {
                    Text(
                        """
                           ESTRUCTURA DE DATOS Y ANÁLISIS DE ALGORITMOS
                           Grupo. 1
                            Aula. Laboratorio de Simulación (G3-302)
                            8:00 am - 10:00 am 
                        """.trimIndent(),
                        modifier = Modifier
                        .width(160.dp)
                        .padding(6.dp),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    HorizontalDivider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp),
                        thickness = 1.dp,
                        color = Color.Black
                    )
                }
                Column(modifier = Modifier
                    .width(160.dp)
                    .padding(6.dp)) {
                    Text(
                        """
                           INGENIERIA ECONOMICA
                            Grupo. 3
                            Aula. Laboratorio de Redes (G2-203)
                            10:00 am - 1:00 pm
                            8:00 am - 10:00 am 
                        """.trimIndent(),
                        modifier = Modifier
                        .width(160.dp)
                        .padding(6.dp),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    HorizontalDivider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp),
                        thickness = 1.dp,
                        color = Color.Black
                    )
                }
                Column(modifier = Modifier
                    .width(160.dp)
                    .padding(6.dp)) {
                    Text(
                        """
                           ESTADISTICA INFERENCIAL
                           Grupo. 2
                            Aula. Laboratorio de Analítica de Datos - Aula G3-206
                             2:00 pm - 5:00 pm
                        """.trimIndent(),
                        modifier = Modifier
                            .width(160.dp)
                            .padding(6.dp),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

            }
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp, horizontal = 2.dp)) {
                Column(modifier = Modifier
                    .width(160.dp)
                    .padding(6.dp)) {
                    Text(
                        """
                        PROGRAMACION Y TECNOLOGIA MOVIL
                        Grupo. 3
                        Aula. Sala D Blq A
                        6:00 am - 8:00 am
                        """.trimIndent(),
                        modifier = Modifier
                            .width(160.dp)
                            .padding(6.dp),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    HorizontalDivider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp),
                        thickness = 1.dp,
                        color = Color.Black
                    )
                }
                Column(modifier = Modifier
                    .width(160.dp)
                    .padding(6.dp)) {
                    Text("""
                        ANÁLISIS DE TÉCNICAS NUMÉRICAS
                        Grupo. 2
                        Aula. Aula A215
                        8:00 am - 10:00 am
                    """.trimIndent(),
                        modifier = Modifier
                            .width(160.dp)
                            .padding(6.dp),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }


            }
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp, horizontal = 2.dp)) {
                Column(modifier = Modifier
                    .width(160.dp)
                    .padding(6.dp)) {
                    Text("""
                        ARQUITECTURA DE LOS COMPUTADORES
                         Grupo. 2
                         Aula. Sala A Blq A
                          6:00 am - 8:00 am
                    """.trimIndent(),
                        modifier = Modifier
                            .width(160.dp)
                            .padding(6.dp),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    HorizontalDivider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp),
                        thickness = 1.dp,
                        color = Color.Black
                    )


                }
                Column(modifier = Modifier
                    .width(160.dp)
                    .padding(6.dp)) {
                    Text("""
                        ESTRUCTURA DE DATOS Y ANÁLISIS DE ALGORITMOS
                         Grupo. 1
                         Aula. Aula F205
                         10:00 am - 12:00 pm
                    """.trimIndent(),
                        modifier = Modifier
                            .width(160.dp)
                            .padding(6.dp),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                    HorizontalDivider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp),
                        thickness = 1.dp,
                        color = Color.Black
                    )

                }
                Column(modifier = Modifier
                    .width(160.dp)
                    .padding(6.dp)) {
                    Text("""
                        ARQUITECTURA DE LOS COMPUTADORES
                        Grupo. 2
                        Aula. Sala A Blq A
                        1:00 pm - 2:00 pm
                    """.trimIndent(),
                        modifier = Modifier
                            .width(160.dp)
                            .padding(6.dp),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )


                }

            }


        }
    }
}

