package com.example.cirekafinaluri

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.cirekafinaluri.databinding.ItemMovieBinding

class WatchlistAdapter(
    private val list: List<WatchlistEntity>
) : RecyclerView.Adapter<WatchlistAdapter.WatchlistViewHolder>() {

    class WatchlistViewHolder(
        val binding: ItemMovieBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): WatchlistViewHolder {
        val binding = ItemMovieBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return WatchlistViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: WatchlistViewHolder,
        position: Int
    ) {
        val item = list[position]

        holder.binding.name.text = item.name
        holder.binding.description.text = item.description
        holder.binding.image.load(item.imageResId)
    }

    override fun getItemCount(): Int = list.size
}
