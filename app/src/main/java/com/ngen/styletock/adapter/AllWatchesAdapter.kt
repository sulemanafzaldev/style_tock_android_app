package com.ngen.styletock.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ngen.styletock.databinding.LayoutAllItemsBinding
import com.ngen.styletock.model.AllTShirts

class AllWatchesAdapter(
    private val context: Context,
    private val listOfWatches: List<AllTShirts>,
    private val onItemClick: (AllTShirts) -> Unit
) : RecyclerView.Adapter<AllWatchesAdapter.WatchesViewHolder>() {

    inner class WatchesViewHolder(val binding: LayoutAllItemsBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: AllTShirts) {
            binding.imageViewProduct.setImageResource(item.image)
            binding.textViewTitle.text = item.title
            binding.textViewPrice.text = item.price

            // Set click listener here
            binding.root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WatchesViewHolder {
        val binding = LayoutAllItemsBinding.inflate(LayoutInflater.from(context), parent, false)
        return WatchesViewHolder(binding)
    }

    override fun getItemCount(): Int = listOfWatches.size

    override fun onBindViewHolder(holder: WatchesViewHolder, position: Int) {
        val item = listOfWatches[position]
        holder.bind(item)
    }
}
