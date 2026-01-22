package com.example.signupapp.presentation.compoenent

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class AppHeight(
    val textField: Dp = 34.dp,
    val button: Dp = 34.dp,
    val logo: Dp = 120.dp,
    val textHeight: Dp = 14.dp,
    val textHeight28: Dp = 28.dp
)

val LocalHeight = compositionLocalOf { AppHeight() }
