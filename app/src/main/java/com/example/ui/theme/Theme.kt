package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

@Immutable
data class ExtendedColors(
    val dealGreen: Color,
    val dealGreenContainer: Color,
    val onDealGreenContainer: Color,
    val amberAccent: Color,
    val amberContainer: Color,
    val onAmberContainer: Color,
    val subtleDivider: Color,
    val heroOverlayStart: Color,
    val heroOverlayEnd: Color
)

val LocalExtendedColors = staticCompositionLocalOf {
    ExtendedColors(
        dealGreen = EmeraldDeal,
        dealGreenContainer = EmeraldDealContainer,
        onDealGreenContainer = OnEmeraldDealContainer,
        amberAccent = CairoAmber,
        amberContainer = CairoAmberContainer,
        onAmberContainer = OnCairoAmberContainer,
        subtleDivider = LightOutlineVariant,
        heroOverlayStart = Color(0xF00B3B3C),
        heroOverlayEnd = Color(0x330B3B3C)
    )
}

private val LightColorScheme = lightColorScheme(
    primary = NileTealPrimary,
    onPrimary = Color.White,
    primaryContainer = NileTealContainer,
    onPrimaryContainer = OnNileTealContainer,
    secondary = EmeraldDeal,
    onSecondary = Color.White,
    secondaryContainer = EmeraldDealContainer,
    onSecondaryContainer = OnEmeraldDealContainer,
    tertiary = CairoAmber,
    onTertiary = Color.White,
    tertiaryContainer = CairoAmberContainer,
    onTertiaryContainer = OnCairoAmberContainer,
    background = LightBackground,
    onBackground = LightOnBackground,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    outline = LightOutline,
    outlineVariant = LightOutlineVariant,
    error = ErrorRed,
    errorContainer = ErrorContainerLight
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkOnPrimaryContainer,
    secondary = EmeraldDealDark,
    onSecondary = Color(0xFF042F1E),
    secondaryContainer = EmeraldDealContainerDark,
    onSecondaryContainer = Color(0xFFA7F3D0),
    tertiary = CairoAmberDark,
    onTertiary = Color(0xFF3A1A03),
    tertiaryContainer = CairoAmberContainerDark,
    onTertiaryContainer = Color(0xFFFDE68A),
    background = DarkBackground,
    onBackground = DarkOnBackground,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
    error = ErrorDark
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

private val LightExtendedColors = ExtendedColors(
    dealGreen = EmeraldDeal,
    dealGreenContainer = EmeraldDealContainer,
    onDealGreenContainer = OnEmeraldDealContainer,
    amberAccent = CairoAmber,
    amberContainer = CairoAmberContainer,
    onAmberContainer = OnCairoAmberContainer,
    subtleDivider = LightOutlineVariant,
    heroOverlayStart = Color(0xEB07292A),
    heroOverlayEnd = Color(0x3807292A)
)

private val DarkExtendedColors = ExtendedColors(
    dealGreen = EmeraldDealDark,
    dealGreenContainer = EmeraldDealContainerDark,
    onDealGreenContainer = Color(0xFFA7F3D0),
    amberAccent = CairoAmberDark,
    amberContainer = CairoAmberContainerDark,
    onAmberContainer = Color(0xFFFDE68A),
    subtleDivider = DarkOutlineVariant,
    heroOverlayStart = Color(0xF2061E20),
    heroOverlayEnd = Color(0x45061E20)
)

object SearakThemeExtras {
    val colors: ExtendedColors
        @Composable get() = LocalExtendedColors.current
}

@Composable
fun SearakTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Rtl,
        LocalExtendedColors provides extendedColors
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}
