package com.example.cirekafinaluri

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.cirekafinaluri.databinding.ItemMovieBinding

class MovieAdapter(
    private val list: List<Movie>,
    private val activity: FragmentActivity
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    class MovieViewHolder(
        val binding: ItemMovieBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MovieViewHolder {
        val binding = ItemMovieBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MovieViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: MovieViewHolder,
        position: Int
    ) {
        val movie = list[position]

        holder.binding.name.text = movie.name
        holder.binding.description.text = movie.description
        holder.binding.image.load(movie.imageResId)

        holder.binding.root.setOnClickListener {
            val fragment = DetailsFragment().apply {
                arguments = Bundle().apply {
                    putString("name", movie.name)
                    putString("description", movie.description)
                    putInt("imageResId", movie.imageResId)
                }
            }

            activity.supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .addToBackStack(null)
                .commit()
        }
    }

    override fun getItemCount(): Int = list.size
}
