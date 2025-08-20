package com.example.cleanerpro.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.cleanerpro.R

class HomeFragment : Fragment() {

    private lateinit var quickActionsContainer: ViewGroup

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(R.layout.fragment_home, container, false)
        quickActionsContainer = root.findViewById(R.id.quickActionsContainer)

        setupQuickActions()

        return root
    }

    private fun setupQuickActions() {
        addQuickAction("CPU Cooler") {
            findNavController().navigate(R.id.cpuCoolerFragment)
        }
        addQuickAction("Battery Saver") {
            findNavController().navigate(R.id.batterySaverFragment)
        }
        addQuickAction("Deep Clean") {
            findNavController().navigate(R.id.deepCleanFragment)
        }
        addQuickAction("Game Booster") {
            findNavController().navigate(R.id.gameBoosterFragment)
        }
    }

    private fun addQuickAction(title: String, action: () -> Unit) {
        val card = layoutInflater.inflate(R.layout.item_quick_action, quickActionsContainer, false)
        val txt = card.findViewById<TextView>(R.id.txt_action_title)
        txt.text = title
        card.setOnClickListener { action() }
        quickActionsContainer.addView(card)
    }
}
