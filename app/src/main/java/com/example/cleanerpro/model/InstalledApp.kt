package com.example.cleanerpro.model

import android.graphics.drawable.Drawable

/**
 * Represents an installed application with its size on disk.
 */
data class InstalledApp(
    val name: String,
    val packageName: String,
    val size: Long,
    val icon: Drawable?
)