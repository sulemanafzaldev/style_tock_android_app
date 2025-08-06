package com.ngen.styletock.ui.fragment.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.ngen.styletock.R
import com.ngen.styletock.databinding.FragmentProductDetailBinding

class ProductDetail : Fragment() {

    private lateinit var binding: FragmentProductDetailBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentProductDetailBinding.inflate(inflater, container, false)

        setupUI()

        return binding.root
    }

    private fun setupUI() {
        // Set product image
        binding.productImage.setImageResource(R.drawable.image)

        // Set text info
        binding.productTitle.text = "Nike Air Force"
        binding.productPrice.text = "$199.00"

        // Setup Spinner (already defined in XML)
        setupSizeSpinner()

        // Buy now button click
        binding.btnBuyNow.setOnClickListener {
            val selectedSize = binding.sizeSpinner.selectedItem.toString()
            Toast.makeText(requireContext(), "Selected Size: $selectedSize", Toast.LENGTH_SHORT).show()
        }

        // Optional: set color options programmatically
        setupColorOptions()
    }

    private fun setupSizeSpinner() {
        val sizes = resources.getStringArray(R.array.size_options)
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, sizes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.sizeSpinner.adapter = adapter
    }

    private fun setupColorOptions() {
        // Clear any existing views first
        binding.colorOptions.removeAllViews()

        val colors = listOf(
            R.color.black,
            R.color.colorAccent,
            R.color.blue,
            R.color.white,
        )

        colors.forEach { colorRes ->
            val colorView = View(requireContext()).apply {
                layoutParams = LinearLayout.LayoutParams(60, 60).apply {
                    setMargins(16, 0, 16, 0)
                }
                background = ContextCompat.getDrawable(requireContext(), R.drawable.circle_background)
                backgroundTintList = ContextCompat.getColorStateList(requireContext(), colorRes)
            }

            binding.colorOptions.addView(colorView)
        }
    }
}
