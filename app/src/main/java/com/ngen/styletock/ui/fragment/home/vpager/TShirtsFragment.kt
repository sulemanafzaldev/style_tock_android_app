package com.ngen.styletock.ui.fragment.home.vpager

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.ngen.styletock.R
import com.ngen.styletock.adapter.AllTShirtsAdapter
import com.ngen.styletock.adapter.AllWatchesAdapter
import com.ngen.styletock.adapter.TopCategoryAdapter
import com.ngen.styletock.adapter.TrendingAdapter
import com.ngen.styletock.databinding.FragmentTShirtsBinding
import com.ngen.styletock.model.AllTShirts
import com.ngen.styletock.model.TrendingItem

class TShirtsFragment : Fragment() {
    private lateinit var binding: FragmentTShirtsBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentTShirtsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val trendingItems = listOf(
            TrendingItem(R.drawable.image),
            TrendingItem(R.drawable.image),
            TrendingItem(R.drawable.image),
            TrendingItem(R.drawable.image)
        )

        val adapterTrending = TrendingAdapter(trendingItems)
        binding.rvTrending.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.rvTrending.adapter = adapterTrending


        val allItemProduct = listOf(
            AllTShirts(R.drawable.image, "Product Title", "₹999", true),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
            AllTShirts(R.drawable.image, "Product Title", "₹999", true),
            AllTShirts(R.drawable.image, "Product Title", "₹999", true),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
            AllTShirts(R.drawable.image, "Product Title", "₹999", true),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
            AllTShirts(R.drawable.image, "Product Title", "₹999", false),
        )
        val adapterAllItems = AllWatchesAdapter(requireContext(), allItemProduct) { clickedItem ->
            // Handle item click
            Toast.makeText(requireContext(), "Clicked: ${clickedItem.title}", Toast.LENGTH_SHORT).show()
            findNavController().navigate(R.id.action_homeFragment_to_productDetail)

        }
        binding.rvAllItems.layoutManager = GridLayoutManager(requireContext(),2)
        binding.rvAllItems.adapter = adapterAllItems

    }
}