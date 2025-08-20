package com.example.cleanerpro.ui.more

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.cleanerpro.R
import com.example.cleanerpro.model.MoreOption

/**
 * Adapter for the More screen listing additional features.
 */
class MoreOptionsAdapter(
    private val items: List<MoreOption>,
    private val onClick: (MoreOption) -> Unit
) : RecyclerView.Adapter<MoreOptionsAdapter.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_more_option, parent, false)
        return ViewHolder(view)
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.icon.setImageResource(item.iconRes)
        holder.label.text = item.label
        holder.itemView.setOnClickListener {
            onClick(item)
        }
    }
    override fun getItemCount() = items.size
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val icon: ImageView = itemView.findViewById(R.id.img_option_icon)
        val label: TextView = itemView.findViewById(R.id.txt_option_name)
    }
}