package com.nexus.android.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
)

val BackgroundColor = androidx.compose.ui.graphics.Color(0xFF090909)
val SurfaceColor = androidx.compose.ui.graphics.Color(0xFF111111)
val AccentColor = androidx.compose.ui.graphics.Color(0xFF7C6EF8)
val TextColor = androidx.compose.ui.graphics.Color(0xFFF0F0F0)
val SubtextColor = androidx.compose.ui.graphics.Color(0xFF888888)
val ErrorColor = androidx.compose.ui.graphics.Color(0xFFFF5C5C)
