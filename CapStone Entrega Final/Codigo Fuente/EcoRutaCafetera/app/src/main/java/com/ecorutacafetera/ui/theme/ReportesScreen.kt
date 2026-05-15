package com.ecorutacafetera.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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

@Composable
fun ReportesScreen(onVolver: () -> Unit) {

    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)
    val fincas by db.fincaDao().obtenerFincas().collectAsState(initial = emptyList())

    val totalFincas = fincas.size
    val totalHectareas = fincas.sumOf { it.areaHectareas }
    val fincasSincronizadas = fincas.count { it.sincronizado }
    val fincasPendientes = totalFincas - fincasSincronizadas
    val municipios = fincas.map { it.municipio }.distinct()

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
                text = "📊",
                fontSize = 48.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = "Reportes del Censo",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Blanco,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            Text(
                text = "Resumen del avance del proyecto",
                fontSize = 14.sp,
                color = BeigeOscuro,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Blanco)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = "Resumen General",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = CafeOscuro,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    FilaReporte(emoji = "🏡", titulo = "Total de fincas", valor = "$totalFincas")
                    FilaReporte(emoji = "🌿", titulo = "Total de hectáreas", valor = "$totalHectareas ha")
                    FilaReporte(emoji = "✅", titulo = "Fincas sincronizadas", valor = "$fincasSincronizadas")
                    FilaReporte(emoji = "⏳", titulo = "Fincas pendientes", valor = "$fincasPendientes")
                    FilaReporte(emoji = "📍", titulo = "Municipios cubiertos", valor = "${municipios.size}")
                }
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Blanco)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = "Municipios Registrados",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = CafeOscuro,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    if (municipios.isEmpty()) {
                        Text(
                            text = "No hay municipios registrados aún",
                            color = CafeClaro,
                            fontSize = 14.sp
                        )
                    } else {
                        municipios.forEach { municipio ->
                            val fincasMunicipio = fincas.count { it.municipio == municipio }
                            FilaReporte(
                                emoji = "📍",
                                titulo = municipio,
                                valor = "$fincasMunicipio finca(s)"
                            )
                        }
                    }
                }
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Blanco)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = "Estado de Cultivos",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = CafeOscuro,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    if (fincas.isEmpty()) {
                        Text(
                            text = "No hay cultivos registrados aún",
                            color = CafeClaro,
                            fontSize = 14.sp
                        )
                    } else {
                        val estados = fincas.map { it.estadoCultivo }.distinct()
                        estados.forEach { estado ->
                            val cantidadEstado = fincas.count { it.estadoCultivo == estado }
                            FilaReporte(
                                emoji = "🌱",
                                titulo = estado,
                                valor = "$cantidadEstado finca(s)"
                            )
                        }
                    }
                }
            }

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
fun FilaReporte(emoji: String, titulo: String, valor: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = emoji, fontSize = 16.sp, modifier = Modifier.padding(end = 8.dp))
            Text(text = titulo, fontSize = 14.sp, color = CafeMedio)
        }
        Text(
            text = valor,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = CafeOscuro
        )
    }
}