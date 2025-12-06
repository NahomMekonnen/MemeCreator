package com.example.memecreator.meme_editor.presentation

import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

data class MemeText(
    val id: String,
    val text: String,
    val fontSize: TextUnit = 36.sp,
    val offsetRatioX: Float = 0.25f,
    val offsetRatioY: Float = 0.25f,
    val rotation: Float = 0f,
    val scale:  Float = 1f
)
