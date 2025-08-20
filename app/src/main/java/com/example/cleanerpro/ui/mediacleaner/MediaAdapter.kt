package com.example.cleanerpro.ui.mediacleaner

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.cleanerpro.R
import com.example.cleanerpro.model.MediaFileItem

/**
 * Adapter for displaying duplicate media files and allowing selection for deletion.
 */
class MediaAdapter(
    private val items: List<MediaFileItem>,
    private val onItemChecked: (MediaFileItem) -> Unit
) : RecyclerView.Adapter<MediaAdapter.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_media_file, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val media = items[position]
        holder.checkBox.setOnCheckedChangeListener(null)
        holder.checkBox.isChecked = media.selected
        holder.name.text = media.name
        val sizeMb = media.size / (1024.0 * 1024)
        holder.size.text = String.format("%.2f MB", sizeMb)
        holder.path.text = media.path
        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            media.selected = isChecked
            onItemChecked(media)
        }
    }

    override fun getItemCount() = items.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val checkBox: CheckBox = itemView.findViewById(R.id.chk_media_item)
        val name: TextView = itemView.findViewById(R.id.txt_media_name)
        val size: TextView = itemView.findViewById(R.id.txt_media_size)
        val path: TextView = itemView.findViewById(R.id.txt_media_path)
    }
}