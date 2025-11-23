package com.android.containedlistdemo.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.containedlistdemo.databinding.ItemCategoryBinding
import com.android.containedlistdemo.models.CategorySection

class CategoryAdapter(private val categories: List<CategorySection>) :
    RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    inner class CategoryViewHolder(private val binding: ItemCategoryBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(category: CategorySection) {
            binding.apply {
                categoryTitle.text = category.title
                categorySubtitle.text = category.subtitle

                // Set up horizontal RecyclerView for apps
                appsRecyclerView.layoutManager = LinearLayoutManager(
                    binding.root.context,
                    LinearLayoutManager.HORIZONTAL,
                    false
                )
                appsRecyclerView.adapter = AppAdapter(category.apps)
                
                // Improve performance
                appsRecyclerView.setHasFixedSize(true)
                appsRecyclerView.setItemViewCacheSize(20)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind(categories[position])
    }

    override fun getItemCount(): Int = categories.size
}
