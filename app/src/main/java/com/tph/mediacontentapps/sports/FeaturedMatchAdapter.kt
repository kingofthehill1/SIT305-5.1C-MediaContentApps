package com.tph.mediacontentapps.sports

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.tph.mediacontentapps.databinding.ItemFeaturedMatchBinding

class FeaturedMatchAdapter(
    private val onItemClick: (NewsItem) -> Unit
) : RecyclerView.Adapter<FeaturedMatchAdapter.FeaturedViewHolder>() {

    private val items = mutableListOf<NewsItem>()

    fun submitList(newItems: List<NewsItem>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    inner class FeaturedViewHolder(
        private val binding: ItemFeaturedMatchBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: NewsItem) {
            binding.txtFeaturedTitle.text = item.title
            binding.txtFeaturedCategory.text = item.category
            binding.imgFeatured.setBackgroundColor(Color.parseColor(item.imageColor))

            binding.root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FeaturedViewHolder {
        val binding = ItemFeaturedMatchBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FeaturedViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FeaturedViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}