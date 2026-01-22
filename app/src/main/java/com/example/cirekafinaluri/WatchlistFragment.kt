package com.example.cirekafinaluri

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.cirekafinaluri.databinding.FragmentWatchlistBinding
import kotlinx.coroutines.launch

class WatchlistFragment : Fragment() {

    private var _binding: FragmentWatchlistBinding? = null
    private val binding get() = _binding!!

    private lateinit var db: AppDatabase
    private val items = mutableListOf<WatchlistEntity>()
    private lateinit var adapter: WatchlistAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentWatchlistBinding.inflate(inflater, container, false)

        db = AppDatabase.getInstance(requireContext().applicationContext)
        adapter = WatchlistAdapter(items)

        binding.recyclerView.layoutManager =
            LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        binding.btnBack.setOnClickListener {
            requireActivity()
                .supportFragmentManager
                .beginTransaction()
                .replace(R.id.fragmentContainer, HomeFragment())
                .commit()
        }

        loadData()
        setupSwipe()

        return binding.root
    }

    private fun loadData() {
        lifecycleScope.launch {
            items.clear()
            items.addAll(db.watchlistDao().getAll())
            adapter.notifyDataSetChanged()

            binding.emptyState.visibility =
                if (items.isEmpty()) View.VISIBLE else View.GONE
            binding.recyclerView.visibility =
                if (items.isEmpty()) View.GONE else View.VISIBLE
        }
    }

    private fun setupSwipe() {
        val callback = object : ItemTouchHelper.SimpleCallback(
            0,
            ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ) = false

            override fun onSwiped(
                viewHolder: RecyclerView.ViewHolder,
                direction: Int
            ) {
                val item = items[viewHolder.adapterPosition]
                confirmDelete(item)
            }
        }

        ItemTouchHelper(callback).attachToRecyclerView(binding.recyclerView)
    }

    private fun confirmDelete(item: WatchlistEntity) {
        AlertDialog.Builder(requireContext())
            .setTitle("Remove from Watchlist")
            .setMessage("Remove this movie?")
            .setPositiveButton("Yes") { _, _ ->
                lifecycleScope.launch {
                    db.watchlistDao().delete(item)
                    loadData()
                }
            }
            .setNegativeButton("Cancel") { _, _ ->
                loadData()
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
