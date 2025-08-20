package com.example.cleanerpro.ui.cpucooler

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.cleanerpro.R
import com.example.cleanerpro.model.CpuApp

/**
 * Adapter for displaying running apps with their CPU usage and allowing the user to stop them.
 */
class CpuAppAdapter(
    private val context: Context,
    private val items: List<CpuApp>,
    private val onStopClicked: (CpuApp) -> Unit
) : RecyclerView.Adapter<CpuAppAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cpu_app, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val app = items[position]
        holder.appName.text = app.appName
        holder.usage.text = String.format("%.1f%%", app.usage)
        holder.stopButton.setOnClickListener {
            onStopClicked(app)
        }
    }

    override fun getItemCount() = items.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val appName: TextView = itemView.findViewById(R.id.txt_cpu_app_name)
        val usage: TextView = itemView.findViewById(R.id.txt_cpu_usage)
        val stopButton: Button = itemView.findViewById(R.id.btn_cpu_kill)
    }
}