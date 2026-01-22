package com.example.signupapp.presentation.compoenent

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

data class AppTextSize(
    val body: TextUnit = 10.sp,
    val button: TextUnit = 16.sp,
    val small: TextUnit = 12.sp,
    val heading: TextUnit = 28.sp,
    val text26: TextUnit = 26.sp,
    val text14: TextUnit = 14.sp
)

val localTextSize = compositionLocalOf { AppTextSize() }
