package com.ngen.styletock.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ngen.styletock.databinding.LayoutTopCategoryBinding
import com.ngen.styletock.model.TopCategory

class TopCategoryAdapter(
    private val categoryList: List<TopCategory>,
    private val onItemClick: (TopCategory) -> Unit
) : RecyclerView.Adapter<TopCategoryAdapter.TopCategoryViewHolder>() {

    inner class TopCategoryViewHolder(val binding: LayoutTopCategoryBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(category: TopCategory) {
            binding.tabText.text = category.title
            binding.tabIcon.setImageResource(category.iconResId)

            // Optional: Change color on selection (if required)
            binding.root.setOnClickListener {
                onItemClick(category)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TopCategoryViewHolder {
        val binding = LayoutTopCategoryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TopCategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TopCategoryViewHolder, position: Int) {
        holder.bind(categoryList[position])
    }

    override fun getItemCount(): Int = categoryList.size
}
