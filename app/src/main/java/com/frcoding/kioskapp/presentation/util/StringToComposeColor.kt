package com.frcoding.kioskapp.presentation.util

import androidx.compose.ui.graphics.Color

fun String.toComposeColorOrNull(): Color? =
    runCatching {
        Color(android.graphics.Color.parseColor(this))
    }.getOrNull()