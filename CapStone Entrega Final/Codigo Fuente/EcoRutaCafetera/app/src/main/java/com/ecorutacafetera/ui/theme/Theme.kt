package com.ecorutacafetera.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val CafeteroColorScheme = lightColorScheme(
    primary = VerdeBosque,
    secondary = CafeMedio,
    tertiary = VerdeClaro,
    background = Beige,
    surface = BeigeOscuro,
    onPrimary = Blanco,
    onSecondary = Blanco,
    onTertiary = Blanco,
    onBackground = Negro,
    onSurface = CafeOscuro
)

@Composable
fun EcoRutaCafeteraTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = CafeteroColorScheme,
        typography = Typography,
        content = content
    )
}