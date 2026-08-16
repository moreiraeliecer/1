package com.cotidiana.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val EsquemaOscuro = darkColorScheme(
    primary = AcentoPrincipal,
    secondary = AcentoSecundario,
    background = FondoOscuro,
    surface = SuperficieOscura,
    surfaceVariant = SuperficieElevada,
    onPrimary = FondoOscuro,
    onBackground = TextoPrimario,
    onSurface = TextoPrimario,
    error = Error
)

@Composable
fun CotidianaTheme(
    contenido: @Composable () -> Unit
) {
    // La app usa siempre tema oscuro por diseño (elegido por el usuario),
    // independiente del modo del sistema.
    MaterialTheme(
        colorScheme = EsquemaOscuro,
        typography = Typography,
        content = contenido
    )
}
