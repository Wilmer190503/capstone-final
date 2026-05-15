package com.ecorutacafetera.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ecorutacafetera.data.AppDatabase
import com.ecorutacafetera.model.Usuario
import com.ecorutacafetera.ui.theme.*
import kotlinx.coroutines.launch

@Composable
fun EditarPerfilScreen(
    nombreUsuario: String,
    nombreCompleto: String,
    onPerfilActualizado: (String) -> Unit,
    onPerfilEliminado: () -> Unit,
    onVolver: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val focusManager = LocalFocusManager.current

    var nuevoNombre by remember { mutableStateOf(nombreCompleto) }
    var nuevaContrasena by remember { mutableStateOf("") }
    var confirmarContrasena by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }
    var esError by remember { mutableStateOf(false) }
    var mostrarDialogoEliminar by remember { mutableStateOf(false) }
    var cargando by remember { mutableStateOf(false) }

    if (mostrarDialogoEliminar) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoEliminar = false },
            title = {
                Text(
                    text = "Eliminar perfil",
                    fontSize = 18.sp,
                    color = CafeOscuro
                )
            },
            text = {
                Text(
                    text = "¿Estas seguro que deseas eliminar tu perfil? Esta accion no se puede deshacer.",
                    color = CafeOscuro
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        scope.launch {
                            val db = AppDatabase.getDatabase(context)
                            val usuario = db.fincaDao().buscarUsuario(nombreUsuario)
                            usuario?.let {
                                db.fincaDao().eliminarUsuario(it)
                                db.fincaDao().eliminarFincasPorUsuario(nombreUsuario)
                            }
                            mostrarDialogoEliminar = false
                            onPerfilEliminado()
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
                    onClick = { mostrarDialogoEliminar = false }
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
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "Editar Perfil",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Blanco,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            Text(
                text = "Modifica los datos de tu cuenta",
                fontSize = 14.sp,
                color = BeigeOscuro,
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
                    Text(
                        text = "Cambiar nombre",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = CafeOscuro,
                        modifier = Modifier
                            .align(Alignment.Start)
                            .padding(bottom = 12.dp)
                    )

                    OutlinedTextField(
                        value = nuevoNombre,
                        onValueChange = { nuevoNombre = it },
                        label = { Text("Nombre completo") },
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

                    Divider(
                        modifier = Modifier.padding(vertical = 16.dp),
                        color = BeigeOscuro
                    )

                    Text(
                        text = "Cambiar contraseña",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = CafeOscuro,
                        modifier = Modifier
                            .align(Alignment.Start)
                            .padding(bottom = 12.dp)
                    )

                    OutlinedTextField(
                        value = nuevaContrasena,
                        onValueChange = { nuevaContrasena = it },
                        label = { Text("Nueva contraseña") },
                        visualTransformation = PasswordVisualTransformation(),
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
                        value = confirmarContrasena,
                        onValueChange = { confirmarContrasena = it },
                        label = { Text("Confirmar nueva contraseña") },
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 24.dp),
                        shape = RoundedCornerShape(12.dp),
                        keyboardOptions = KeyboardOptions(
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = { focusManager.clearFocus() }
                        ),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = VerdeBosque,
                            focusedLabelColor = VerdeBosque
                        )
                    )

                    if (mensaje.isNotEmpty()) {
                        Text(
                            text = mensaje,
                            color = if (esError) MaterialTheme.colorScheme.error else VerdeBosque,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                    }

                    Button(
                        onClick = {
                            when {
                                nuevoNombre.isEmpty() -> {
                                    mensaje = "El nombre no puede estar vacío"
                                    esError = true
                                }
                                nuevaContrasena.isNotEmpty() && nuevaContrasena != confirmarContrasena -> {
                                    mensaje = "Las contraseñas no coinciden"
                                    esError = true
                                }
                                else -> {
                                    cargando = true
                                    scope.launch {
                                        val db = AppDatabase.getDatabase(context)
                                        val usuarioActual = db.fincaDao().buscarUsuario(nombreUsuario)
                                        usuarioActual?.let {
                                            val usuarioActualizado = Usuario(
                                                id = it.id,
                                                nombreCompleto = nuevoNombre,
                                                nombreUsuario = it.nombreUsuario,
                                                contrasena = if (nuevaContrasena.isNotEmpty()) nuevaContrasena else it.contrasena
                                            )
                                            db.fincaDao().actualizarUsuario(usuarioActualizado)
                                            mensaje = "Perfil actualizado correctamente"
                                            esError = false
                                            onPerfilActualizado(nuevoNombre)
                                        }
                                        cargando = false
                                    }
                                }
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
                                text = "Guardar cambios",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = { mostrarDialogoEliminar = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.error
                        )
                    ) {
                        Text(
                            text = "Eliminar perfil",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedButton(
                        onClick = { onVolver() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = CafeOscuro
                        )
                    ) {
                        Text(
                            text = "Volver",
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