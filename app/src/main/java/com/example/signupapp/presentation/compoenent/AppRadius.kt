package com.example.signupapp.presentation.compoenent

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.dp

data class AppRadius(
    val roundedSmall: RoundedCornerShape = RoundedCornerShape(8.dp),
    val roundedMedium: RoundedCornerShape = RoundedCornerShape(12.dp),
    val roundedLarge: RoundedCornerShape = RoundedCornerShape(28.dp)
)

val LocalRadius = compositionLocalOf { AppRadius() }
