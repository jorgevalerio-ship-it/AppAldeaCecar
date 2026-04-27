package co.edu.cecar.aldea.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay

import co.edu.cecar.aldea.screen.PantallaLogin
import co.edu.cecar.aldea.screen.PantallaMenuPrincial
import co.edu.cecar.aldea.screen.PantallaOlvideMiContrasena

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(LoginRoute)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {

            entry<LoginRoute> {
                PantallaLogin(
                    navegarAPantallaInicio = {backStack.add(PrinciplalRoute) },
                    navegarAPatallaRestablecerContrasena ={ backStack.add(OlvideMiContrasenaRouter) },

                )
            }
            entry<PrinciplalRoute> {
                PantallaMenuPrincial(
                    cerrarSesion = {
                        backStack.clear()
                        backStack.add(LoginRoute)
                    }
                )
            }

            entry<OlvideMiContrasenaRouter> { 
                PantallaOlvideMiContrasena(
                    NavegarPantallaLogin = { backStack.removeLastOrNull() }
                ) 
            }

        })
}

