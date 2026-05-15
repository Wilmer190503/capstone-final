package com.ecorutacafetera

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.unit.sp
import com.ecorutacafetera.ui.EditarPerfilScreen
import com.ecorutacafetera.ui.ListaFincasScreen
import com.ecorutacafetera.ui.LoginScreen
import com.ecorutacafetera.ui.MapaFincasScreen
import com.ecorutacafetera.ui.MisFincasScreen
import com.ecorutacafetera.ui.PantallaPrincipal
import com.ecorutacafetera.ui.RegistroFincaScreen
import com.ecorutacafetera.ui.RegistroUsuarioScreen
import com.ecorutacafetera.ui.ReportesScreen
import com.ecorutacafetera.ui.theme.Blanco
import com.ecorutacafetera.ui.theme.CafeOscuro
import com.ecorutacafetera.ui.theme.EcoRutaCafeteraTheme
import com.ecorutacafetera.ui.theme.VerdeBosque

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EcoRutaCafeteraTheme {
                AppNavegacion(onSalir = { finish() })
            }
        }
    }
}

@Composable
fun AppNavegacion(onSalir: () -> Unit) {
    var pantallaActual by remember { mutableStateOf("login") }
    var mostrarDialogoSalir by remember { mutableStateOf(false) }
    var nombreUsuarioActual by remember { mutableStateOf("") }
    var nombreCompletoActual by remember { mutableStateOf("") }
    var nombreUsuarioLogin by remember { mutableStateOf("") }

    BackHandler {
        when (pantallaActual) {
            "login" -> mostrarDialogoSalir = true
            "registroUsuario" -> pantallaActual = "login"
            "principal" -> mostrarDialogoSalir = true
            "registro" -> pantallaActual = "principal"
            "lista" -> pantallaActual = "principal"
            "mapa" -> pantallaActual = "principal"
            "reportes" -> pantallaActual = "principal"
            "misFincas" -> pantallaActual = "principal"
            "editarPerfil" -> pantallaActual = "principal"
        }
    }

    if (mostrarDialogoSalir) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoSalir = false },
            title = {
                Text(
                    text = "¿Deseas salir?",
                    fontSize = 18.sp,
                    color = CafeOscuro
                )
            },
            text = {
                Text(
                    text = "¿Estas seguro que deseas salir de EcoRuta Cafetera?",
                    color = CafeOscuro
                )
            },
            confirmButton = {
                Button(
                    onClick = { onSalir() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VerdeBosque
                    )
                ) {
                    Text(text = "Si, salir", color = Blanco)
                }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = { mostrarDialogoSalir = false }
                ) {
                    Text(text = "Cancelar", color = CafeOscuro)
                }
            }
        )
    }

    when (pantallaActual) {
        "login" -> LoginScreen(
            onLoginExitoso = { nombreCompleto, nombreUsuario ->
                nombreCompletoActual = nombreCompleto
                nombreUsuarioActual = nombreUsuario
                nombreUsuarioLogin = nombreUsuario
                pantallaActual = "principal"
            },
            onRegistrarse = { pantallaActual = "registroUsuario" }
        )
        "registroUsuario" -> RegistroUsuarioScreen(
            onRegistroExitoso = { pantallaActual = "login" },
            onVolver = { pantallaActual = "login" }
        )
        "principal" -> PantallaPrincipal(
            nombreUsuario = nombreCompletoActual,
            onRegistrarFinca = { pantallaActual = "registro" },
            onVerFincas = { pantallaActual = "lista" },
            onVerMapa = { pantallaActual = "mapa" },
            onVerReportes = { pantallaActual = "reportes" },
            onMisFincas = { pantallaActual = "misFincas" },
            onEditarPerfil = { pantallaActual = "editarPerfil" },
            onCerrarSesion = {
                nombreCompletoActual = ""
                nombreUsuarioActual = ""
                nombreUsuarioLogin = ""
                pantallaActual = "login"
            }
        )
        "registro" -> RegistroFincaScreen(
            nombreUsuario = nombreUsuarioLogin,
            onFincaGuardada = { pantallaActual = "principal" }
        )
        "lista" -> ListaFincasScreen(
            onVolver = { pantallaActual = "principal" }
        )
        "mapa" -> MapaFincasScreen(
            onVolver = { pantallaActual = "principal" }
        )
        "reportes" -> ReportesScreen(
            onVolver = { pantallaActual = "principal" }
        )
        "misFincas" -> MisFincasScreen(
            nombreUsuario = nombreUsuarioLogin,
            onVolver = { pantallaActual = "principal" }
        )
        "editarPerfil" -> EditarPerfilScreen(
            nombreUsuario = nombreUsuarioLogin,
            nombreCompleto = nombreCompletoActual,
            onPerfilActualizado = { nuevoNombre ->
                nombreCompletoActual = nuevoNombre
                pantallaActual = "principal"
            },
            onPerfilEliminado = {
                nombreCompletoActual = ""
                nombreUsuarioActual = ""
                nombreUsuarioLogin = ""
                pantallaActual = "login"
            },
            onVolver = { pantallaActual = "principal" }
        )
    }
}