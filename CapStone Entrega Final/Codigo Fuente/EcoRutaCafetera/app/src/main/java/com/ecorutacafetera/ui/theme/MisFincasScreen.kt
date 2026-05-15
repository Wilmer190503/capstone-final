package com.ecorutacafetera.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ecorutacafetera.data.AppDatabase
import com.ecorutacafetera.ui.theme.*
import kotlinx.coroutines.launch

@Composable
fun MisFincasScreen(nombreUsuario: String, onVolver: () -> Unit) {

    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)
    val todasFincas by db.fincaDao().obtenerFincas().collectAsState(initial = emptyList())
    val fincas = todasFincas.filter { it.registradoPor == nombreUsuario }
    val scope = rememberCoroutineScope()
    var mostrarDialogoEliminar by remember { mutableStateOf<com.ecorutacafetera.model.Finca?>(null) }

    if (mostrarDialogoEliminar != null) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoEliminar = null },
            title = {
                Text(
                    text = "Eliminar finca",
                    fontSize = 18.sp,
                    color = CafeOscuro
                )
            },
            text = {
                Text(
                    text = "¿Estas seguro que deseas eliminar la finca '${mostrarDialogoEliminar!!.nombreFinca}'?",
                    color = CafeOscuro
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        scope.launch {
                            db.fincaDao().eliminarFinca(mostrarDialogoEliminar!!)
                            mostrarDialogoEliminar = null
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text(text = "Eliminar", color = Blanco)
                }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = { mostrarDialogoEliminar = null }
                ) {
                    Text(text = "Cancelar", color = CafeOscuro)
                }
            }
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(VerdeBosque, CafeOscuro)
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "Mis Fincas",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Blanco,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = 4.dp)
            )

            Text(
                text = "${fincas.size} finca(s) registrada(s) por ti",
                fontSize = 14.sp,
                color = BeigeOscuro,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = 24.dp)
            )

            if (fincas.isEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Blanco)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "No has registrado ninguna finca aún",
                                fontSize = 16.sp,
                                color = CafeMedio,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Registra tu primera finca cafetera",
                                fontSize = 14.sp,
                                color = CafeClaro
                            )
                        }
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f)
                ) {
                    items(fincas) { finca ->
                        TarjetaFinca(
                            finca = finca,
                            onEditar = {},
                            onEliminar = { mostrarDialogoEliminar = finca }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = { onVolver() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Blanco
                )
            ) {
                Text(
                    text = "Volver al menu",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}