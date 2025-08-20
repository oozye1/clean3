package com.example.cleanerpro.model

import java.io.File

/**
 * Represents a duplicate media file that can be selected for deletion.
 */
data class MediaFileItem(
    val file: File,
    var selected: Boolean = false
) {
    val name: String get() = file.name
    val size: Long get() = file.length()
    val path: String get() = file.absolutePath
}