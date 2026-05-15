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
import com.ecorutacafetera.model.Finca
import com.ecorutacafetera.ui.theme.*
import kotlinx.coroutines.launch

@Composable
fun ListaFincasScreen(onVolver: () -> Unit) {

    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)
    val fincas by db.fincaDao().obtenerFincas().collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()
    var fincaAEditar by remember { mutableStateOf<Finca?>(null) }
    var mostrarDialogoEliminar by remember { mutableStateOf<Finca?>(null) }

    if (fincaAEditar != null) {
        EditarFincaScreen(
            finca = fincaAEditar!!,
            onGuardar = { fincaEditada ->
                scope.launch {
                    db.fincaDao().actualizarFinca(fincaEditada)
                    fincaAEditar = null
                }
            },
            onCancelar = { fincaAEditar = null }
        )
        return
    }

    if (mostrarDialogoEliminar != null) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoEliminar = null },
            title = {
                Text(
                    text = "¿Eliminar finca?",
                    fontSize = 18.sp,
                    color = CafeOscuro
                )
            },
            text = {
                Text(
                    text = "¿Estás seguro que deseas eliminar la finca '${mostrarDialogoEliminar!!.nombreFinca}'?",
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
                text = "📋",
                fontSize = 48.sp,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = 8.dp)
            )

            Text(
                text = "Fincas Registradas",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Blanco,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = 4.dp)
            )

            Text(
                text = "${fincas.size} finca(s) encontrada(s)",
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
                                text = "🌿",
                                fontSize = 48.sp,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            Text(
                                text = "No hay fincas registradas",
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
                            onEditar = { fincaAEditar = finca },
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
                    text = "← Volver al menú",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun TarjetaFinca(finca: Finca, onEditar: () -> Unit, onEliminar: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Blanco)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "☕ ${finca.nombreFinca}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = CafeOscuro
                )
                Text(
                    text = if (finca.sincronizado) "✅" else "⏳",
                    fontSize = 18.sp
                )
            }

            Divider(
                modifier = Modifier.padding(vertical = 8.dp),
                color = BeigeOscuro
            )

            Row(modifier = Modifier.padding(bottom = 4.dp)) {
                Text(text = "👤 ", fontSize = 14.sp)
                Text(text = finca.propietario, fontSize = 14.sp, color = CafeMedio)
            }

            Row(modifier = Modifier.padding(bottom = 4.dp)) {
                Text(text = "📍 ", fontSize = 14.sp)
                Text(text = finca.municipio, fontSize = 14.sp, color = CafeMedio)
            }

            Row(modifier = Modifier.padding(bottom = 4.dp)) {
                Text(text = "🌿 ", fontSize = 14.sp)
                Text(text = "${finca.areaHectareas} hectáreas", fontSize = 14.sp, color = CafeMedio)
            }

            Row(modifier = Modifier.padding(bottom = 4.dp)) {
                Text(text = "🌱 ", fontSize = 14.sp)
                Text(text = finca.estadoCultivo, fontSize = 14.sp, color = CafeMedio)
            }

            Row {
                Text(text = "👤 ", fontSize = 14.sp)
                Text(text = "Registrado por: ${finca.registradoPor}", fontSize = 14.sp, color = CafeMedio)
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = { onEditar() },
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp)
                        .padding(end = 8.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CafeMedio
                    )
                ) {
                    Text(text = "Editar", fontSize = 13.sp)
                }

                Button(
                    onClick = { onEliminar() },
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp)
                        .padding(start = 8.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text(text = "Eliminar", fontSize = 13.sp)
                }
            }
        }
    }
}

@Composable
fun EditarFincaScreen(
    finca: Finca,
    onGuardar: (Finca) -> Unit,
    onCancelar: () -> Unit
) {
    var nombreFinca by remember { mutableStateOf(finca.nombreFinca) }
    var propietario by remember { mutableStateOf(finca.propietario) }
    var municipio by remember { mutableStateOf(finca.municipio) }
    var area by remember { mutableStateOf(finca.areaHectareas.toString()) }
    var estadoCultivo by remember { mutableStateOf(finca.estadoCultivo) }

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
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "✏️",
                fontSize = 48.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = "Editar Finca",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Blanco,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Blanco)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    OutlinedTextField(
                        value = nombreFinca,
                        onValueChange = { nombreFinca = it },
                        label = { Text("Nombre de la finca") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = VerdeBosque,
                            focusedLabelColor = VerdeBosque
                        )
                    )

                    OutlinedTextField(
                        value = propietario,
                        onValueChange = { propietario = it },
                        label = { Text("Nombre del propietario") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = VerdeBosque,
                            focusedLabelColor = VerdeBosque
                        )
                    )

                    OutlinedTextField(
                        value = municipio,
                        onValueChange = { municipio = it },
                        label = { Text("Municipio") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = VerdeBosque,
                            focusedLabelColor = VerdeBosque
                        )
                    )

                    OutlinedTextField(
                        value = area,
                        onValueChange = { area = it },
                        label = { Text("Área en hectáreas") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = VerdeBosque,
                            focusedLabelColor = VerdeBosque
                        )
                    )

                    OutlinedTextField(
                        value = estadoCultivo,
                        onValueChange = { estadoCultivo = it },
                        label = { Text("Estado del cultivo") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 24.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = VerdeBosque,
                            focusedLabelColor = VerdeBosque
                        )
                    )

                    Button(
                        onClick = {
                            onGuardar(
                                finca.copy(
                                    nombreFinca = nombreFinca,
                                    propietario = propietario,
                                    municipio = municipio,
                                    areaHectareas = area.toDoubleOrNull() ?: finca.areaHectareas,
                                    estadoCultivo = estadoCultivo
                                )
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = VerdeBosque
                        )
                    ) {
                        Text(
                            text = "Guardar cambios",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedButton(
                        onClick = { onCancelar() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = CafeOscuro
                        )
                    ) {
                        Text(
                            text = "← Cancelar",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
