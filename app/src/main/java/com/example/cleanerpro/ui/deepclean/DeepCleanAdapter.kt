package com.example.cleanerpro.ui.deepclean

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.cleanerpro.R
import com.example.cleanerpro.model.JunkCategory

/**
 * Adapter for the deep clean RecyclerView. It lists categories of junk along with their sizes and
 * allows the user to select which categories to clean.
 */
class DeepCleanAdapter(
    private val items: List<JunkCategory>,
    private val onItemChecked: (JunkCategory) -> Unit
) : RecyclerView.Adapter<DeepCleanAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_deep_clean, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val category = items[position]
        holder.name.text = category.name
        val sizeMb = category.size / (1024.0 * 1024)
        holder.size.text = String.format("%.2f MB", sizeMb)
        holder.checkBox.isChecked = category.isSelected
        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            category.isSelected = isChecked
            onItemChecked(category)
        }
    }

    override fun getItemCount() = items.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val checkBox: CheckBox = itemView.findViewById(R.id.chk_deep_item)
        val name: TextView = itemView.findViewById(R.id.txt_deep_name)
        val size: TextView = itemView.findViewById(R.id.txt_deep_size)
    }
}