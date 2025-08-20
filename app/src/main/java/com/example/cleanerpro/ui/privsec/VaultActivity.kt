package com.example.cleanerpro.ui.privsec

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.OpenableColumns
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.cleanerpro.databinding.ActivityVaultBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream

/**
 * Simple vault activity. Allows user to import files into internal storage and list them. Files
 * stored here are hidden from the gallery. NOTE: Files are not encrypted.
 */
class VaultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityVaultBinding
    private val vaultItems = mutableListOf<File>()
    private lateinit var adapter: VaultAdapter

    private val openDocumentLauncher = registerForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        uri?.let { copyToVault(it) }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVaultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = VaultAdapter(vaultItems) { file ->
            deleteFromVault(file)
        }
        binding.recyclerVault.layoutManager = LinearLayoutManager(this)
        binding.recyclerVault.adapter = adapter

        binding.btnAddToVault.setOnClickListener {
            // Launch file picker
            openDocumentLauncher.launch(arrayOf("*/*"))
        }

        loadVault()
    }

    /**
     * Loads vault directory contents.
     */
    private fun loadVault() {
        val vaultDir = getVaultDir()
        val files = vaultDir.listFiles()?.toList() ?: emptyList()
        vaultItems.clear()
        vaultItems.addAll(files)
        adapter.notifyDataSetChanged()
    }

    /**
     * Returns the vault directory, creating it if necessary.
     */
    private fun getVaultDir(): File {
        val dir = File(filesDir, "vault")
        if (!dir.exists()) dir.mkdirs()
        return dir
    }

    /**
     * Copies the selected document into the vault directory.
     */
    private fun copyToVault(uri: Uri) {
        CoroutineScope(Dispatchers.Main).launch {
            val result = withContext(Dispatchers.IO) {
                try {
                    val fileName = queryFileName(uri) ?: System.currentTimeMillis().toString()
                    val dest = File(getVaultDir(), fileName)
                    contentResolver.openInputStream(uri)?.use { input ->
                        FileOutputStream(dest).use { out ->
                            input.copyTo(out)
                        }
                    }
                    Log.d("Vault", "Copied ${dest.path}")
                    dest
                } catch (e: Exception) {
                    Log.e("Vault", "Failed to copy: ${e.message}")
                    null
                }
            }
            result?.let {
                vaultItems.add(it)
                adapter.notifyItemInserted(vaultItems.size - 1)
                Toast.makeText(this@VaultActivity, "Added to vault", Toast.LENGTH_SHORT).show()
            }
        }
    }

    /**
     * Deletes a file from the vault.
     */
    private fun deleteFromVault(file: File) {
        CoroutineScope(Dispatchers.Main).launch {
            val success = withContext(Dispatchers.IO) { file.delete() }
            if (success) {
                val index = vaultItems.indexOf(file)
                if (index >= 0) {
                    vaultItems.removeAt(index)
                    adapter.notifyItemRemoved(index)
                }
                Toast.makeText(this@VaultActivity, "Deleted", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this@VaultActivity, "Delete failed", Toast.LENGTH_SHORT).show()
            }
        }
    }

    /**
     * Queries the display name of the given Uri.
     */
    private fun queryFileName(uri: Uri): String? {
        var name: String? = null
        val cursor = contentResolver.query(uri, null, null, null, null)
        cursor?.use {
            if (it.moveToFirst()) {
                val idx = it.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                if (idx >= 0) name = it.getString(idx)
            }
        }
        return name
    }
}