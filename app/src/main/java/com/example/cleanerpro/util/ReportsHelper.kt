package com.example.cleanerpro.util

import android.content.Context

/**
 * Helper for persisting simple aggregated metrics to SharedPreferences for reporting purposes.
 */
object ReportsHelper {
    private const val PREFS_NAME = "reports"
    private const val KEY_JUNK_REMOVED = "junk_removed"
    private const val KEY_DUPLICATES_REMOVED = "duplicates_removed"

    /**
     * Adds bytes to the junk removed counter.
     */
    fun addJunkRemoved(context: Context, bytes: Long) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val current = prefs.getLong(KEY_JUNK_REMOVED, 0L)
        prefs.edit().putLong(KEY_JUNK_REMOVED, current + bytes).apply()
    }

    /**
     * Adds bytes to the duplicates removed counter.
     */
    fun addDuplicatesRemoved(context: Context, bytes: Long) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val current = prefs.getLong(KEY_DUPLICATES_REMOVED, 0L)
        prefs.edit().putLong(KEY_DUPLICATES_REMOVED, current + bytes).apply()
    }

    /**
     * Returns aggregated report data.
     */
    fun getReport(context: Context): ReportData {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val junkRemoved = prefs.getLong(KEY_JUNK_REMOVED, 0L)
        val duplicatesRemoved = prefs.getLong(KEY_DUPLICATES_REMOVED, 0L)
        return ReportData(junkRemoved, duplicatesRemoved)
    }

    data class ReportData(val junkRemovedBytes: Long, val duplicatesRemovedBytes: Long)
}