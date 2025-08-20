package com.example.cleanerpro.ui.more

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.cleanerpro.R
import com.example.cleanerpro.databinding.FragmentMoreBinding
import com.example.cleanerpro.model.MoreOption

/**
 * Displays a list of additional features not shown in the bottom navigation. Selecting an item
 * navigates to the corresponding fragment.
 */
class MoreFragment : Fragment() {
    private var _binding: FragmentMoreBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMoreBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val navController = findNavController()
        val options = listOf(
            MoreOption("Game Booster", R.id.gameBoosterFragment, android.R.drawable.ic_media_play),
            MoreOption("App Manager", R.id.appManagerFragment, android.R.drawable.ic_menu_manage),
            MoreOption("Media Cleaner", R.id.mediaCleanerFragment, android.R.drawable.ic_menu_gallery),
            MoreOption("Privacy & Security", R.id.privacySecurityFragment, android.R.drawable.ic_menu_info_details),
            MoreOption("Automation", R.id.automationFragment, android.R.drawable.ic_menu_recent_history),
            MoreOption("Reports", R.id.reportsFragment, android.R.drawable.ic_menu_agenda),
            MoreOption("Settings", R.id.settingsFragment, android.R.drawable.ic_menu_preferences)
        )
        val adapter = MoreOptionsAdapter(options) { option ->
            try {
                navController.navigate(option.destinationId)
            } catch (e: Exception) {
                // navigation error
            }
        }
        binding.recyclerMoreOptions.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerMoreOptions.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}