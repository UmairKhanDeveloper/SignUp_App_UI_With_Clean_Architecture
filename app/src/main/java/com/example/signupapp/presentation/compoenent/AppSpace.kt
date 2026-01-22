package com.example.signupapp.presentation.component


import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class AppSpace(
    val small: Dp = 8.dp,
    val medium: Dp = 16.dp,
    val space13: Dp = 13.dp,
    val space15: Dp = 15.dp,
    val space66: Dp = 66.dp,
    val space9: Dp = 9.dp,
    val large: Dp = 24.dp,
    val extraLarge: Dp = 186.dp  ,
    val extraLarge261: Dp = 261.dp  ,
    val extraLarge30: Dp = 30.dp,
    val extraLarge304: Dp = 304.dp,
)

val LocalSpace = compositionLocalOf { AppSpace() }
