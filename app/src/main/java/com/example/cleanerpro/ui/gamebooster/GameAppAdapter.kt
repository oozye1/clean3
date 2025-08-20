package com.example.cleanerpro.ui.gamebooster

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.cleanerpro.R
import com.example.cleanerpro.model.GameApp

/**
 * Adapter for listing games with a play button. Clicking play will trigger the provided callback.
 */
class GameAppAdapter(
    private val items: List<GameApp>,
    private val onPlayClicked: (GameApp) -> Unit
) : RecyclerView.Adapter<GameAppAdapter.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_game, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val game = items[position]
        holder.name.text = game.name
        holder.icon.setImageDrawable(game.icon)
        holder.playButton.setOnClickListener {
            onPlayClicked(game)
        }
    }

    override fun getItemCount() = items.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val icon: ImageView = itemView.findViewById(R.id.img_game_icon)
        val name: TextView = itemView.findViewById(R.id.txt_game_name)
        val playButton: Button = itemView.findViewById(R.id.btn_boost_play)
    }
}