package com.example.cleanerpro.model

import android.graphics.drawable.Drawable

/**
 * Represents an installed game application.
 */
data class GameApp(
    val name: String,
    val packageName: String,
    val icon: Drawable?
)