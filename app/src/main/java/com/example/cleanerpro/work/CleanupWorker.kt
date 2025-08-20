package com.example.cleanerpro.work

import android.content.Context
import android.os.Environment
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.cleanerpro.model.JunkCategory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

/**
 * Worker that performs automated cleanup by scanning for junk categories and deleting files.
 */
class CleanupWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        return try {
            val categories = scanJunk()
            var deleted = 0L
            withContext(Dispatchers.IO) {
                categories.forEach { category ->
                    category.files.forEach { file ->
                        val size = file.length()
                        if (file.delete()) {
                            deleted += size
                        }
                    }
                }
            }
            Log.d("CleanupWorker", "Automated cleanup freed ${deleted / (1024 * 1024)} MB")
            Result.success()
        } catch (e: Exception) {
            Log.e("CleanupWorker", "Error during cleanup: ${e.message}")
            Result.failure()
        }
    }

    /**
     * Performs a similar scan as the deep clean feature but returns categories for automated cleanup.
     */
    private fun scanJunk(): List<JunkCategory> {
        val results = mutableListOf<JunkCategory>()
        val root = Environment.getExternalStorageDirectory()
        // Large videos
        val videoDirs = listOf(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES),
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM)
        )
        val largeVideos = mutableListOf<File>()
        videoDirs.forEach { dir ->
            if (dir != null && dir.exists()) {
                dir.walkTopDown().forEach { file ->
                    if (file.isFile && file.length() > 100 * 1024 * 1024) {
                        largeVideos.add(file)
                    }
                }
            }
        }
        if (largeVideos.isNotEmpty()) {
            results.add(JunkCategory(2, "Large Videos", largeVideos.toMutableList()))
        }
        // Obsolete downloads older than 60 days (longer threshold for automatic)
        val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
        val obsoleteDownloads = mutableListOf<File>()
        if (downloadsDir != null && downloadsDir.exists()) {
            val threshold = System.currentTimeMillis() - 60L * 24 * 60 * 60 * 1000
            downloadsDir.listFiles()?.forEach { file ->
                if (file.isFile && file.lastModified() < threshold) {
                    obsoleteDownloads.add(file)
                }
            }
        }
        if (obsoleteDownloads.isNotEmpty()) {
            results.add(JunkCategory(3, "Obsolete Downloads", obsoleteDownloads.toMutableList()))
        }
        // APK files anywhere
        val apkFiles = mutableListOf<File>()
        root.walkTopDown().forEach { file ->
            if (file.isFile && file.name.endsWith(".apk")) {
                apkFiles.add(file)
            }
        }
        if (apkFiles.isNotEmpty()) {
            results.add(JunkCategory(4, "APK Files", apkFiles.toMutableList()))
        }
        return results
    }
}