package com.example.signupapp.presentation.compoenent

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp


data class AppPadding(
    val small: Dp = 8.dp,
    val medium: Dp = 16.dp,
    val large: Dp = 24.dp,
    val custom13: Dp = 13.dp,
    val custom15: Dp = 15.dp,
    val custom9: Dp = 9.dp,
    val custom178: Dp = 178.dp,
    val custom208: Dp = 208.dp,
    val custom123: Dp = 123.dp,
    val custom61: Dp = 61.dp,
    val custom104: Dp = 104.dp,
    val custom45: Dp = 45.dp,
    val custom161: Dp = 161.dp,


    )

val LocalPadding = compositionLocalOf { AppPadding() }


