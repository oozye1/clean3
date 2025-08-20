package com.example.cleanerpro.model

/**
 * Represents a running application with its CPU usage percentage.
 */
data class CpuApp(
    val appName: String,
    val packageName: String,
    val usage: Double
)