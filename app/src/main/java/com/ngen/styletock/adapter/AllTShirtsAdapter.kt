package com.ngen.styletock.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ngen.styletock.databinding.LayoutAllItemsBinding
import com.ngen.styletock.model.AllTShirts

class AllTShirtsAdapter(val context: Context, val productList: List<AllTShirts>, val onItemClicked: (AllTShirts) -> Unit) :
    RecyclerView.Adapter<AllTShirtsAdapter.AllTShirtsViewHolder>() {
    class AllTShirtsViewHolder(val binding: LayoutAllItemsBinding) :
        RecyclerView.ViewHolder(binding.root) {
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AllTShirtsViewHolder {
        val binding = LayoutAllItemsBinding.inflate(LayoutInflater.from(context), parent, false)
        return AllTShirtsViewHolder(binding)
    }

    override fun getItemCount(): Int = productList.size

    override fun onBindViewHolder(holder: AllTShirtsViewHolder, position: Int) {
        val currentItem = productList[position]
        holder.binding.imageViewProduct.setImageResource(currentItem.image)
        holder.binding.textViewTitle.text = currentItem.title
        holder.binding.textViewPrice.text = currentItem.price

    }
}