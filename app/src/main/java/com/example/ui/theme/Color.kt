package com.example.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Instagram Colors
val InstaPurple = Color(0xFF833AB4)
val InstaPink = Color(0xFFE1306C)
val InstaOrange = Color(0xFFF77737)
val InstaYellow = Color(0xFFFCAF45)

// Light Theme Colors (Vibrant Palette Theme)
val LightPrimary = Color(0xFF6750A4) // Vibrant deep purple
val LightSecondary = Color(0xFFE52E71) // Instagram Pink accent
val LightBackground = Color(0xFFFCF8FC) // Ultra clean soft lilac/white background
val LightSurface = Color(0xFFFFFFFE) // Premium white panels
val LightOnBackground = Color(0xFF1D1B20) // Deep modern charcoal
val LightOnSurface = Color(0xFF1D1B20)
val LightSurfaceVariant = Color(0xFFEADDEF) // Pastel lilac highlight container

// Premium Theme Pastel Accents
val VibrantPastelPurple = Color(0xFFEADDFF)
val VibrantDeepVioletText = Color(0xFF21005D)
val VibrantBorderColor = Color(0xFFCAC4D0)
val VibrantMutedText = Color(0xFF49454F)

// Dark Theme Colors (Premium Slate)
val DarkPrimary = Color(0xFFD0BCFF)
val DarkSecondary = Color(0xFFEFB8C8)
val DarkBackground = Color(0xFF0F0E13)
val DarkSurface = Color(0xFF1C1B22)
val DarkOnBackground = Color(0xFFE6E1E5)
val DarkOnSurface = Color(0xFFE6E1E5)
val DarkSurfaceVariant = Color(0xFF2E2C36)

// Beautiful Grad Brush definition
object InstaGradients {
    val PrimaryGradient = Brush.linearGradient(
        colors = listOf(
            Color(0xFFF9CE34), // IG Yellow
            Color(0xFFEE2A7B), // IG Pink
            Color(0xFF6228D7)  // IG Violet
        )
    )

    val PremiumDarkGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF13131A),
            Color(0xFF08080C)
        )
    )

    val CardMeshDark = Brush.horizontalGradient(
        colors = listOf(
            Color(0xFF22212E),
            Color(0xFF181720)
        )
    )
}
