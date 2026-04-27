package co.edu.cecar.aldea.screen

import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ModeEdit
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import co.edu.cecar.aldea.ui.theme.DarkGreen

data class BottomItem(
    val title: String,
    val icon: ImageVector
)

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaMenuPrincial(
    cerrarSesion: () -> Unit

) {


    var selectedItem by remember { mutableIntStateOf(0) }
    var  seleccionarMenuState by remember { mutableStateOf(false) }



    BackHandler(enabled = true) {}



    val items = listOf(
        BottomItem("Inicio", Icons.Default.Home),
        BottomItem("Notas", Icons.Default.ModeEdit),
        BottomItem("Horarios", Icons.Default.DateRange),
        BottomItem("Certificados", Icons.Default.PictureAsPdf),
        BottomItem("Perfil", Icons.Default.Person)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = items[selectedItem].title)
                },
                actions = {
                    Box {
                        IconButton(onClick = {
                            seleccionarMenuState = true
                        }) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = "Opciones",
                                tint = Color.White
                            )
                        }

                        DropdownMenu(
                            expanded = seleccionarMenuState,
                            onDismissRequest = {
                                seleccionarMenuState= false
                            }
                        ) {
                            DropdownMenuItem(
                                text = {
                                    Text("Cerrar sesión")
                                },
                                onClick = {
                                    seleccionarMenuState = false

                                    cerrarSesion()

                                }
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DarkGreen,
                    titleContentColor = Color.White
                )
            )
        },

        bottomBar = {
            NavigationBar {
                items.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedItem == index,
                        onClick = { selectedItem = index },
                        icon = {
                            Icon(item.icon, contentDescription = item.title)
                        },
                        label = {
                            Text(item.title)
                        }
                    )
                }
            }
        }

    ) { padding ->

        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {


            /*
            * Cambia dinámicamente el contenido de la pantalla sin salir de la misma vista.
            * NOTA: No se navega
            * */

            when (selectedItem) {
                0 -> PantallaInicio()
                1 -> PantallaNotas()
                2 -> PantallaHorarios()
                3 -> PantallaCertificados()
                4 -> PantallaPerfil()
            }
        }
    }
}
