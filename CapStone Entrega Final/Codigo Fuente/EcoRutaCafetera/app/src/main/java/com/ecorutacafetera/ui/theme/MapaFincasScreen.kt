package com.ecorutacafetera.ui

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import com.ecorutacafetera.data.AppDatabase
import com.ecorutacafetera.ui.theme.*
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

@Composable
fun MapaFincasScreen(onVolver: () -> Unit) {

    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)
    val fincas by db.fincaDao().obtenerFincas().collectAsState(initial = emptyList())
    var ubicacionActual by remember { mutableStateOf<GeoPoint?>(null) }
    var permisoOtorgado by remember { mutableStateOf(false) }

    val lanzadorPermiso = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { otorgado ->
        permisoOtorgado = otorgado
        if (otorgado) {
            val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                location?.let {
                    ubicacionActual = GeoPoint(it.latitude, it.longitude)
                }
            }
        }
    }

    LaunchedEffect(Unit) {
        Configuration.getInstance().userAgentValue = context.packageName
        val permiso = ContextCompat.checkSelfPermission(
            context, Manifest.permission.ACCESS_FINE_LOCATION
        )
        if (permiso == PackageManager.PERMISSION_GRANTED) {
            permisoOtorgado = true
            val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                location?.let {
                    ubicacionActual = GeoPoint(it.latitude, it.longitude)
                }
            }
        } else {
            lanzadorPermiso.launch(Manifest.permission.ACCESS_FINE_LOCATION)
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
            modifier = Modifier.fillMaxSize()
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = "🗺️",
                    fontSize = 48.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                Text(
                    text = "Mapa de Fincas",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Blanco
                )
                Text(
                    text = "${fincas.size} finca(s) registrada(s)",
                    fontSize = 14.sp,
                    color = BeigeOscuro,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                AndroidView(
                    factory = { ctx ->
                        MapView(ctx).apply {
                            setTileSource(TileSourceFactory.MAPNIK)
                            setMultiTouchControls(true)
                            controller.setZoom(12.0)
                            val puntoInicial = ubicacionActual ?: GeoPoint(6.9425, -73.1227)
                            controller.setCenter(puntoInicial)
                        }
                    },
                    update = { mapView ->
                        mapView.overlays.clear()

                        ubicacionActual?.let {
                            val marcador = Marker(mapView)
                            marcador.position = it
                            marcador.title = "Mi ubicación actual"
                            mapView.overlays.add(marcador)
                        }

                        fincas.forEach { finca ->
                            if (finca.latitud != 0.0 && finca.longitud != 0.0) {
                                val marcador = Marker(mapView)
                                marcador.position = GeoPoint(finca.latitud, finca.longitud)
                                marcador.title = finca.nombreFinca
                                marcador.snippet = "Propietario: ${finca.propietario}"
                                mapView.overlays.add(marcador)
                            }
                        }
                        mapView.invalidate()
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = { onVolver() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .padding(horizontal = 16.dp),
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