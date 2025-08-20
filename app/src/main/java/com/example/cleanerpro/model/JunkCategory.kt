package com.example.cleanerpro.model

import java.io.File

/**
 * Represents a group of junk files under a category (e.g. social media cache, large videos, etc.).
 */
data class JunkCategory(
    val id: Int,
    val name: String,
    val files: MutableList<File>,
    var isSelected: Boolean = false
) {
    val size: Long
        get() = files.sumOf { it.length() }
}