package com.example.ea.ui.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView
import com.example.ea.databinding.ItemPopularCuisineBinding

class PopularCuisineAdapter(
    private var cuisines: List<String>,
    private val activity: FragmentActivity,
    private val onItemClick: (String) -> Unit
) : RecyclerView.Adapter<PopularCuisineAdapter.PopularCuisineViewHolder>() {

    inner class PopularCuisineViewHolder(private val binding: ItemPopularCuisineBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(cuisine: String) {
            binding.cuisineName.text = cuisine
            // You can set an image for each cuisine if you want
            binding.root.setOnClickListener {
                onItemClick(cuisine)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PopularCuisineViewHolder {
        val binding = ItemPopularCuisineBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PopularCuisineViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PopularCuisineViewHolder, position: Int) {
        holder.bind(cuisines[position])
    }

    override fun getItemCount(): Int = cuisines.size

    fun updateCuisines(newCuisines: List<String>) {
        cuisines = newCuisines
        notifyDataSetChanged()
    }
}