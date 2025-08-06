package com.ngen.styletock.ui.fragment.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.ngen.styletock.R
import com.ngen.styletock.adapter.TopCategoryAdapter
import com.ngen.styletock.adapter.ViewPagerAdapter
import com.ngen.styletock.databinding.FragmentHomeBinding
import com.ngen.styletock.model.TopCategory

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var pagerAdapter: ViewPagerAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        pagerAdapter = ViewPagerAdapter(this)
        binding.viewPager.adapter = pagerAdapter
        binding.viewPager.isUserInputEnabled = false

        // Default selection: T-Shirts
        binding.setTabSelected(0)

        binding.cardTShirts.setOnClickListener {
            binding.viewPager.currentItem = 0
            binding.setTabSelected(0)
        }

        binding.cardWatches.setOnClickListener {
            binding.viewPager.currentItem = 1
            binding.setTabSelected(1)
        }

        binding.cardKids.setOnClickListener {
            binding.viewPager.currentItem = 2
            binding.setTabSelected(2)
        }

        binding.cardGifts.setOnClickListener {
            binding.viewPager.currentItem = 3
            binding.setTabSelected(3)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    // Set selected tab/card UI
    private fun FragmentHomeBinding.setTabSelected(selectedIndex: Int) {
        // Reset all cards to white
        cardTShirts.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.white))
        cardWatches.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.white))
        cardKids.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.white))
        cardGifts.setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.white))

        // Reset all text colors to black
        tvTShirt.setTextColor(ContextCompat.getColor(requireContext(), R.color.black))
        tvWatches.setTextColor(ContextCompat.getColor(requireContext(), R.color.black))
        tvKids.setTextColor(ContextCompat.getColor(requireContext(), R.color.black))
        tvGifts.setTextColor(ContextCompat.getColor(requireContext(), R.color.black))

        // Apply selected color only to clicked one
        when (selectedIndex) {
            0 -> {
                cardTShirts.setCardBackgroundColor(
                    ContextCompat.getColor(
                        requireContext(),
                        R.color.card_selected
                    )
                )
                tvTShirt.setTextColor(ContextCompat.getColor(requireContext(), R.color.black))
            }

            1 -> {
                cardWatches.setCardBackgroundColor(
                    ContextCompat.getColor(
                        requireContext(),
                        R.color.card_selected
                    )
                )
                tvWatches.setTextColor(ContextCompat.getColor(requireContext(), R.color.black))
            }

            2 -> {
                cardKids.setCardBackgroundColor(
                    ContextCompat.getColor(
                        requireContext(),
                        R.color.card_selected
                    )
                )
                tvKids.setTextColor(ContextCompat.getColor(requireContext(), R.color.black))
            }

            3 -> {
                cardGifts.setCardBackgroundColor(
                    ContextCompat.getColor(
                        requireContext(),
                        R.color.card_selected
                    )
                )
                tvGifts.setTextColor(ContextCompat.getColor(requireContext(), R.color.black))
            }
        }
    }

}
