package com.example.cirekafinaluri

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.cirekafinaluri.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentHomeBinding.inflate(inflater, container, false)

        binding.recyclerView.layoutManager =
            LinearLayoutManager(requireContext())

        val movies = listOf(
            Movie(
                name = "ცისფერი მთები",
                description = "Movie about finding Givi (შვებულებაშია მგონი)",
                imageResId = R.drawable.cisferi_mtebi
            ),
            Movie(
                name = "შერეკილები",
                description = "Rick and Morty before they became famous",
                imageResId = R.drawable.sherekilebi
            ),
            Movie(
                name = "ღორი",
                description = "ღორი ერთ წინადადებაში არ ხასიათდება ძმაო",
                imageResId = R.drawable.gori
            ),
            Movie(
                name = "Whiplash",
                description = "Male equivalent of Black Swan ",
                imageResId = R.drawable.whiplash
            ),
            Movie(
                name = "Atonement",
                description = "ამაზე ფილმზე ვერ დავწერ სასაცილო აღწერას, ღმერთი გამიწყრება",
                imageResId = R.drawable.atonement
            )
        )


        binding.recyclerView.adapter =
            MovieAdapter(movies, requireActivity())

        binding.btnFavorites.setOnClickListener {
            requireActivity()
                .supportFragmentManager
                .beginTransaction()
                .replace(R.id.fragmentContainer, WatchlistFragment())
                .addToBackStack(null)
                .commit()
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
