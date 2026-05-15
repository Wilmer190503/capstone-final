package com.ecorutacafetera.ui

import android.Manifest
import android.content.pm.PackageManager
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import com.ecorutacafetera.data.AppDatabase
import com.ecorutacafetera.model.Finca
import com.ecorutacafetera.ui.theme.*
import kotlinx.coroutines.launch

object FincaRepository {
    val fincas = mutableStateListOf<Finca>()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroFincaScreen(nombreUsuario: String, onFincaGuardada: () -> Unit) {

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val focusManager = LocalFocusManager.current
    var nombreFinca by remember { mutableStateOf("") }
    var propietario by remember { mutableStateOf("") }
    var municipio by remember { mutableStateOf("") }
    var area by remember { mutableStateOf("") }
    var estadoCultivo by remember { mutableStateOf("") }
    var expandirEstado by remember { mutableStateOf(false) }
    val opcionesEstado = listOf("Bueno", "Regular", "Malo")
    var mensaje by remember { mutableStateOf("") }
    var latitud by remember { mutableStateOf(0.0) }
    var longitud by remember { mutableStateOf(0.0) }
    var ubicacionObtenida by remember { mutableStateOf(false) }
    var cargando by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        val permiso = ContextCompat.checkSelfPermission(
            context, Manifest.permission.ACCESS_FINE_LOCATION
        )
        if (permiso == PackageManager.PERMISSION_GRANTED) {
            val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                location?.let {
                    latitud = it.latitude
                    longitud = it.longitude
                    ubicacionObtenida = true
                }
            }
        }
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
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "🌱",
                fontSize = 48.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = "Registrar Finca",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Blanco,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            Text(
                text = "Ingresa los datos de la finca cafetera",
                fontSize = 14.sp,
                color = BeigeOscuro,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = if (ubicacionObtenida) "📍 GPS: ${"%.4f".format(latitud)}, ${"%.4f".format(longitud)}"
                else "📍 Obteniendo ubicación GPS...",
                fontSize = 12.sp,
                color = if (ubicacionObtenida) AmarilloCalido else BeigeOscuro,
                modifier = Modifier.padding(bottom = 16.dp)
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
                        keyboardOptions = KeyboardOptions(
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { focusManager.moveFocus(FocusDirection.Down) }
                        ),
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
                        keyboardOptions = KeyboardOptions(
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { focusManager.moveFocus(FocusDirection.Down) }
                        ),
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
                        keyboardOptions = KeyboardOptions(
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { focusManager.moveFocus(FocusDirection.Down) }
                        ),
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
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = {
                                focusManager.clearFocus()
                                expandirEstado = true
                            }
                        ),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = VerdeBosque,
                            focusedLabelColor = VerdeBosque
                        )
                    )

                    ExposedDropdownMenuBox(
                        expanded = expandirEstado,
                        onExpandedChange = { expandirEstado = !expandirEstado },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 24.dp)
                    ) {
                        OutlinedTextField(
                            value = estadoCultivo,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Estado del cultivo") },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandirEstado)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = VerdeBosque,
                                focusedLabelColor = VerdeBosque
                            )
                        )
                        ExposedDropdownMenu(
                            expanded = expandirEstado,
                            onDismissRequest = { expandirEstado = false }
                        ) {
                            opcionesEstado.forEach { opcion ->
                                DropdownMenuItem(
                                    text = { Text(opcion) },
                                    onClick = {
                                        estadoCultivo = opcion
                                        expandirEstado = false
                                    }
                                )
                            }
                        }
                    }

                    if (mensaje.isNotEmpty()) {
                        Text(
                            text = mensaje,
                            color = VerdeBosque,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }

                    Button(
                        onClick = {
                            if (nombreFinca.isNotEmpty() && propietario.isNotEmpty() &&
                                municipio.isNotEmpty() && area.isNotEmpty() &&
                                estadoCultivo.isNotEmpty()
                            ) {
                                cargando = true
                                scope.launch {
                                    val db = AppDatabase.getDatabase(context)
                                    val finca = Finca(
                                        nombreFinca = nombreFinca,
                                        propietario = propietario,
                                        municipio = municipio,
                                        latitud = latitud,
                                        longitud = longitud,
                                        areaHectareas = area.toDoubleOrNull() ?: 0.0,
                                        estadoCultivo = estadoCultivo,
                                        sincronizado = true,
                                        registradoPor = nombreUsuario
                                    )
                                    db.fincaDao().insertarFinca(finca)
                                    mensaje = "¡Finca guardada correctamente!"
                                    nombreFinca = ""
                                    propietario = ""
                                    municipio = ""
                                    area = ""
                                    estadoCultivo = ""
                                    cargando = false
                                }
                            } else {
                                mensaje = "Por favor completa todos los campos"
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = VerdeBosque
                        ),
                        enabled = !cargando
                    ) {
                        if (cargando) {
                            CircularProgressIndicator(
                                color = Blanco,
                                modifier = Modifier.size(24.dp)
                            )
                        } else {
                            Text(
                                text = "Guardar Finca",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedButton(
                        onClick = { onFincaGuardada() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = CafeOscuro
                        )
                    ) {
                        Text(
                            text = "← Volver al menú",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}