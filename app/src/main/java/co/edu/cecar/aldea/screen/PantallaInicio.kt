package co.edu.cecar.aldea.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PantallaInicio(){

    Column(modifier = Modifier
        .fillMaxSize()
        .background(Color(0xFFC9C6BF))
        .verticalScroll(rememberScrollState())
        .padding(4.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Card(
            modifier = Modifier.fillMaxWidth()
            .padding(horizontal = 90.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.LightGray
            )
        ) {
            Text(" !Hola! Jorge Mario",
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),

            )
        }
        Card(modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.LightGray
            )) {
            Icon(
                imageVector = Icons.Default.Campaign,
                contentDescription = "Avisos",
                modifier = Modifier.size(60.dp),

            )

            Spacer(modifier = Modifier.width(16.dp))
            Column() {
                Text(
                    text = "CECAR avanza hacia la acreditación institucional en Alta Calidad",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Text(
                    text = """
                 Avanzar hacia el reconocimiento de la Acreditación Institucional en Alta Calidad 
                 ante el Ministerio de Educación Nacional de Colombia.
                  """.trimIndent(),
                    fontSize = 14.sp,
                    color = Color.DarkGray
                )

            }

        }

    }
}
