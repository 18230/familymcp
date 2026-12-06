@file:Suppress("MagicNumber")

package com.danielealbano.androidremotecontrolmcp.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Light palette — crisp neutral canvas, pure white cards, cobalt tech blue
val PrimaryLight = Color(0xFF165DFF)
val OnPrimaryLight = Color(0xFFFFFFFF)
val PrimaryContainerLight = Color(0xFFE8F0FF)
val OnPrimaryContainerLight = Color(0xFF001B5E)

val SecondaryLight = Color(0xFF4E5969)
val OnSecondaryLight = Color(0xFFFFFFFF)
val SecondaryContainerLight = Color(0xFFEEF2F6)
val OnSecondaryContainerLight = Color(0xFF1D2129)

val TertiaryLight = Color(0xFF0F766E)
val OnTertiaryLight = Color(0xFFFFFFFF)
val TertiaryContainerLight = Color(0xFFCCFBF1)
val OnTertiaryContainerLight = Color(0xFF042F2E)

val ErrorLight = Color(0xFFDC2626)
val OnErrorLight = Color(0xFFFFFFFF)
val ErrorContainerLight = Color(0xFFFEE2E2)
val OnErrorContainerLight = Color(0xFF7F1D1D)

val SurfaceLight = Color(0xFFF6F7F9)
val OnSurfaceLight = Color(0xFF111827)
val SurfaceVariantLight = Color(0xFFFFFFFF)
val OnSurfaceVariantLight = Color(0xFF6B7280)
val OutlineLight = Color(0xFF9CA3AF)
val OutlineVariantLight = Color(0xFFE5E7EB)

// Dark palette — deep obsidian canvas, elevated slate cards, bright cobalt blue
val PrimaryDark = Color(0xFF4C84FF)
val OnPrimaryDark = Color(0xFF001A4D)
val PrimaryContainerDark = Color(0xFF162C5C)
val OnPrimaryContainerDark = Color(0xFFD6E4FF)

val SecondaryDark = Color(0xFF9CA3AF)
val OnSecondaryDark = Color(0xFF1F2937)
val SecondaryContainerDark = Color(0xFF1F2430)
val OnSecondaryContainerDark = Color(0xFFE5E7EB)

val TertiaryDark = Color(0xFF2DD4BF)
val OnTertiaryDark = Color(0xFF042F2E)
val TertiaryContainerDark = Color(0xFF134E4A)
val OnTertiaryContainerDark = Color(0xFFCCFBF1)

val ErrorDark = Color(0xFFF87171)
val OnErrorDark = Color(0xFF450A0A)
val ErrorContainerDark = Color(0xFF7F1D1D)
val OnErrorContainerDark = Color(0xFFFEE2E2)

val SurfaceDark = Color(0xFF0B0E14)
val OnSurfaceDark = Color(0xFFF3F4F6)
val SurfaceVariantDark = Color(0xFF151923)
val OnSurfaceVariantDark = Color(0xFF9CA3AF)
val OutlineDark = Color(0xFF4B5563)
val OutlineVariantDark = Color(0xFF232936)

/** Amber used for advisory warnings. */
val WarningAmber = Color(0xFFF59E0B)

/** Emerald green used for running/connected status indicators. */
val StatusGreenLight = Color(0xFF10B981)
val StatusGreenDark = Color(0xFF34D399)

/** Gradient colors for the app launcher logo. */
val LogoGradientStart = Color(0xFF3B82F6)
val LogoGradientEnd = Color(0xFF165DFF)

val LightColorScheme =
    lightColorScheme(
        primary = PrimaryLight,
        onPrimary = OnPrimaryLight,
        primaryContainer = PrimaryContainerLight,
        onPrimaryContainer = OnPrimaryContainerLight,
        secondary = SecondaryLight,
        onSecondary = OnSecondaryLight,
        secondaryContainer = SecondaryContainerLight,
        onSecondaryContainer = OnSecondaryContainerLight,
        tertiary = TertiaryLight,
        onTertiary = OnTertiaryLight,
        tertiaryContainer = TertiaryContainerLight,
        onTertiaryContainer = OnTertiaryContainerLight,
        error = ErrorLight,
        onError = OnErrorLight,
        errorContainer = ErrorContainerLight,
        onErrorContainer = OnErrorContainerLight,
        background = SurfaceLight,
        onBackground = OnSurfaceLight,
        surface = SurfaceLight,
        onSurface = OnSurfaceLight,
        surfaceVariant = SurfaceVariantLight,
        onSurfaceVariant = OnSurfaceVariantLight,
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFFFFFFF),
        surfaceContainer = Color(0xFFFFFFFF),
        surfaceContainerHigh = Color(0xFFF1F3F6),
        surfaceContainerHighest = Color(0xFFE8EBF0),
        outline = OutlineLight,
        outlineVariant = OutlineVariantLight,
    )

val DarkColorScheme =
    darkColorScheme(
        primary = PrimaryDark,
        onPrimary = OnPrimaryDark,
        primaryContainer = PrimaryContainerDark,
        onPrimaryContainer = OnPrimaryContainerDark,
        secondary = SecondaryDark,
        onSecondary = OnSecondaryDark,
        secondaryContainer = SecondaryContainerDark,
        onSecondaryContainer = OnSecondaryContainerDark,
        tertiary = TertiaryDark,
        onTertiary = OnTertiaryDark,
        tertiaryContainer = TertiaryContainerDark,
        onTertiaryContainer = OnTertiaryContainerDark,
        error = ErrorDark,
        onError = OnErrorDark,
        errorContainer = ErrorContainerDark,
        onErrorContainer = OnErrorContainerDark,
        background = SurfaceDark,
        onBackground = OnSurfaceDark,
        surface = SurfaceDark,
        onSurface = OnSurfaceDark,
        surfaceVariant = SurfaceVariantDark,
        onSurfaceVariant = OnSurfaceVariantDark,
        surfaceContainerLowest = Color(0xFF11151E),
        surfaceContainerLow = Color(0xFF151923),
        surfaceContainer = Color(0xFF181D29),
        surfaceContainerHigh = Color(0xFF1E2433),
        surfaceContainerHighest = Color(0xFF262D3F),
        outline = OutlineDark,
        outlineVariant = OutlineVariantDark,
    )
