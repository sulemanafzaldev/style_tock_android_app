package com.ngen.styletock.ui.fragment.home.vpager

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.ngen.styletock.R
import com.ngen.styletock.adapter.AllWatchesAdapter
import com.ngen.styletock.databinding.FragmentWatchesBinding
import com.ngen.styletock.model.AllTShirts

class WatchesFragment : Fragment() {
    private lateinit var binding: FragmentWatchesBinding
    private lateinit var allWatchesAdapter: AllWatchesAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentWatchesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val allWatches = listOf(
            AllTShirts(R.drawable.smartwatch, "Product Title", "₹999", true),
            AllTShirts(R.drawable.smartwatch, "Product Title", "₹999", false),
            AllTShirts(R.drawable.smartwatch, "Product Title", "₹999", false),
            AllTShirts(R.drawable.smartwatch, "Product Title", "₹999", false),
            AllTShirts(R.drawable.smartwatch, "Product Title", "₹999", false),
            AllTShirts(R.drawable.smartwatch, "Product Title", "₹999", false),
            AllTShirts(R.drawable.smartwatch, "Product Title", "₹999", false),
            AllTShirts(R.drawable.smartwatch, "Product Title", "₹999", false),
            AllTShirts(R.drawable.smartwatch, "Product Title", "₹999", false),
            AllTShirts(R.drawable.smartwatch, "Product Title", "₹999", false),
            AllTShirts(R.drawable.smartwatch, "Product Title", "₹999", false),
            AllTShirts(R.drawable.smartwatch, "Product Title", "₹999", false),
            AllTShirts(R.drawable.smartwatch, "Product Title", "₹999", false),
            AllTShirts(R.drawable.smartwatch, "Product Title", "₹999", false),
            )

        val adapterAllWatches = AllWatchesAdapter(requireContext(), allWatches){ clickedItem ->
            // Handle item click
            findNavController().navigate(R.id.action_homeFragment_to_productDetail)
            Toast.makeText(requireContext(), "Clicked: ${clickedItem.title}", Toast.LENGTH_SHORT).show()
        }
        binding.rvAllWatchesItems.layoutManager = GridLayoutManager(requireContext(),2)
        binding.rvAllWatchesItems.adapter = adapterAllWatches

    }
}