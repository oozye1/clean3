package com.example.cleanerpro.model

/**
 * Represents a selectable item in the More screen with a label, destination ID, and an icon.
 */
data class MoreOption(
    val label: String,
    val destinationId: Int,
    val iconRes: Int
)