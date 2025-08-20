package com.example.cleanerpro.ui.appmanager

import android.content.pm.ApplicationInfo
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.cleanerpro.R

class AppAdapter(
    private val items: List<ApplicationInfo>,
    private val onLaunch: (ApplicationInfo) -> Unit,
    private val onUninstall: (ApplicationInfo) -> Unit
) : RecyclerView.Adapter<AppAdapter.VH>() {

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val icon: ImageView = v.findViewById(R.id.item_icon)
        val title: TextView = v.findViewById(R.id.item_title)
        val btnLaunch: View = v.findViewById(R.id.btn_launch)
        val btnUninstall: View = v.findViewById(R.id.btn_uninstall)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_app, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val pm = holder.itemView.context.packageManager
        val ai = items[position]
        holder.icon.setImageDrawable(ai.loadIcon(pm))
        holder.title.text = pm.getApplicationLabel(ai)
        holder.btnLaunch.setOnClickListener { onLaunch(ai) }
        holder.btnUninstall.setOnClickListener { onUninstall(ai) }
    }

    override fun getItemCount(): Int = items.size
}
