package com.example.cirekafinaluri

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import coil.load
import com.example.cirekafinaluri.databinding.FragmentDetailsBinding
import kotlinx.coroutines.launch

class DetailsFragment : Fragment() {

    private var _binding: FragmentDetailsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentDetailsBinding.inflate(inflater, container, false)

        val name = arguments?.getString("name") ?: ""
        val description = arguments?.getString("description") ?: ""
        val imageResId = arguments?.getInt("imageResId") ?: 0

        binding.name.text = name
        binding.description.text = description
        binding.image.load(imageResId)

        binding.btnFavorite.setOnClickListener {
            showAddDialog(name, description, imageResId)
        }

        binding.btnBack.setOnClickListener {
            requireActivity()
                .supportFragmentManager
                .beginTransaction()
                .replace(R.id.fragmentContainer, HomeFragment())
                .commit()
        }

        return binding.root
    }

    private fun showAddDialog(
        name: String,
        description: String,
        imageResId: Int
    ) {
        AlertDialog.Builder(requireContext())
            .setTitle("Add to Watchlist")
            .setMessage("Do you want to add this movie to your watchlist?")
            .setPositiveButton("Yes") { _, _ ->
                addToWatchlist(name, description, imageResId)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun addToWatchlist(
        name: String,
        description: String,
        imageResId: Int
    ) {
        lifecycleScope.launch {
            val db = AppDatabase.getInstance(requireContext().applicationContext)
            db.watchlistDao().insert(
                WatchlistEntity(name, description, imageResId)
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
