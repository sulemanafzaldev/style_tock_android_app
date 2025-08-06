package com.ngen.styletock.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ngen.styletock.databinding.LayoutTreandingBinding
import com.ngen.styletock.model.TrendingItem

class TrendingAdapter(
    private val items: List<TrendingItem>
) : RecyclerView.Adapter<TrendingAdapter.TrendingViewHolder>() {

    inner class TrendingViewHolder(val binding: LayoutTreandingBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: TrendingItem) {
            binding.imgTrending.setImageResource(item.imageResId) // If using drawable
            // If using imageUrl and Picasso/Glide:
            // Glide.with(binding.root.context).load(item.imageUrl).into(binding.tabIcon)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TrendingViewHolder {
        val binding = LayoutTreandingBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TrendingViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TrendingViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
