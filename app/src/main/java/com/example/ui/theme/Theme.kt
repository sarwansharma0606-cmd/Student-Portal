package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme =
  darkColorScheme(
      primary = PrimaryBrand,
      secondary = SecondaryBrand,
      background = BackgroundDark,
      surface = BackgroundDark,
      onPrimary = TextPrimaryDark,
      onSecondary = TextPrimaryDark,
      onBackground = TextPrimaryDark,
      onSurface = TextPrimaryDark,
      surfaceVariant = GlassCardDark,
      onSurfaceVariant = TextPrimaryDark,
      outline = GlassBorderDark
  )

private val LightColorScheme =
  lightColorScheme(
      primary = PrimaryBrand,
      secondary = SecondaryBrand,
      background = BackgroundLight,
      surface = BackgroundLight,
      onPrimary = TextPrimaryDark,
      onSecondary = TextPrimaryDark,
      onBackground = TextPrimaryLight,
      onSurface = TextPrimaryLight,
      surfaceVariant = GlassCardLight,
      onSurfaceVariant = TextPrimaryLight,
      outline = GlassBorderLight
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // Disabling dynamic color to enforce our premium glassmorphism theme
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }

      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
