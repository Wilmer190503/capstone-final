package com.ecorutacafetera.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ecorutacafetera.R
import com.ecorutacafetera.ui.theme.*

@Composable
fun PantallaPrincipal(
    nombreUsuario: String,
    onRegistrarFinca: () -> Unit,
    onVerFincas: () -> Unit,
    onVerMapa: () -> Unit,
    onVerReportes: () -> Unit,
    onMisFincas: () -> Unit,
    onEditarPerfil: () -> Unit,
    onCerrarSesion: () -> Unit
) {
    var mostrarMenu by remember { mutableStateOf(false) }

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
                .padding(32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.cafe),
                contentDescription = "Grano de cafe",
                modifier = Modifier
                    .size(80.dp)
                    .padding(bottom = 8.dp)
            )

            Text(
                text = "EcoRuta Cafetera",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Blanco,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            Box {
                TextButton(
                    onClick = { mostrarMenu = true }
                ) {
                    Text(
                        text = "Bienvenido, $nombreUsuario ▾",
                        fontSize = 14.sp,
                        color = BeigeOscuro
                    )
                }

                DropdownMenu(
                    expanded = mostrarMenu,
                    onDismissRequest = { mostrarMenu = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Editar perfil", color = CafeOscuro) },
                        onClick = {
                            mostrarMenu = false
                            onEditarPerfil()
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Mis fincas", color = CafeOscuro) },
                        onClick = {
                            mostrarMenu = false
                            onMisFincas()
                        }
                    )
                    Divider()
                    DropdownMenuItem(
                        text = { Text("Cerrar sesion", color = MaterialTheme.colorScheme.error) },
                        onClick = {
                            mostrarMenu = false
                            onCerrarSesion()
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Blanco)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "¿Que deseas hacer?",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = CafeOscuro,
                        modifier = Modifier.padding(bottom = 24.dp)
                    )

                    Button(
                        onClick = { onRegistrarFinca() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = VerdeBosque
                        )
                    ) {
                        Text(
                            text = "Registrar nueva finca",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = { onVerFincas() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CafeMedio
                        )
                    ) {
                        Text(
                            text = "Ver fincas registradas",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = { onVerMapa() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = VerdeHoja
                        )
                    ) {
                        Text(
                            text = "Ver mapa de fincas",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = { onVerReportes() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CafeClaro
                        )
                    ) {
                        Text(
                            text = "Ver reportes",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}