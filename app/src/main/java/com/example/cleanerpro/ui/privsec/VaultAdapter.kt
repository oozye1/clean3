package com.example.cleanerpro.ui.privsec

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.cleanerpro.R
import java.io.File

/**
 * Adapter for displaying files stored in the vault. Allows deletion.
 */
class VaultAdapter(
    private val items: MutableList<File>,
    private val onDeleteClicked: (File) -> Unit
) : RecyclerView.Adapter<VaultAdapter.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_vault, parent, false)
        return ViewHolder(view)
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val file = items[position]
        holder.fileName.text = file.name
        holder.deleteButton.setOnClickListener {
            onDeleteClicked(file)
        }
    }
    override fun getItemCount() = items.size
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val fileName: TextView = itemView.findViewById(R.id.txt_vault_file)
        val deleteButton: Button = itemView.findViewById(R.id.btn_delete_vault)
    }
}