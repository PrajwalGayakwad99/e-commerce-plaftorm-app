package com.example.labsheet10.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

object AppColors {
    val Background = Color(0xFF0A0A0F)
    val Surface = Color(0xFF1E1E2E)
    val SurfaceVariant = Color(0xFF2A2A3E)
    val Accent = Color(0xFF7C3AED)
    val AccentSecondary = Color(0xFF2563EB)
    val TextPrimary = Color(0xFFFFFFFF)
    val TextSecondary = Color(0xFFA0A0B0)
    val Success = Color(0xFF10B981)
    val Error = Color(0xFFEF4444)
    val CardBorder = Color.White.copy(alpha = 0.12f)

    val PrimaryGradient = Brush.linearGradient(
        listOf(Color(0xFF7C3AED), Color(0xFF2563EB))
    )
    
    val SplashGradient = Brush.verticalGradient(
        listOf(Color(0xFF0A0A0F), Color(0xFF1A1A2E), Color(0xFF16213E))
    )
}

object AppTypography {
    val Display = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        color = AppColors.TextPrimary
    )
    val Heading = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        color = AppColors.TextPrimary
    )
    val Title = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        color = AppColors.TextPrimary
    )
    val Body = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        color = AppColors.TextPrimary
    )
    val Caption = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        color = AppColors.TextSecondary
    )
}
