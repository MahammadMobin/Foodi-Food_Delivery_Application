package com.example.ea.ui.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.ea.R
import com.example.ea.data.model.HomeFlavor
import com.example.ea.databinding.ItemHomeFlavorBinding

class HomeFlavorAdapter(
    private var homeFlavors: List<HomeFlavor>,
    private val activity: FragmentActivity,
    private val onItemClick: (HomeFlavor) -> Unit
) : RecyclerView.Adapter<HomeFlavorAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHomeFlavorBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val homeFlavor = homeFlavors[position]
        holder.bind(homeFlavor)
    }

    override fun getItemCount(): Int = homeFlavors.size

    fun updateHomeFlavors(newHomeFlavors: List<HomeFlavor>) {
        this.homeFlavors = newHomeFlavors
        notifyDataSetChanged()
    }

    inner class ViewHolder(private val binding: ItemHomeFlavorBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(homeFlavor: HomeFlavor) {
            binding.homeFlavorName.text = homeFlavor.name
            binding.homeFlavorCategory.text = homeFlavor.category
            binding.homeFlavorRating.text = homeFlavor.rating.toString()
            binding.homeFlavorDeliveryFee.text = "${homeFlavor.delivery_fee} Delivery Fee"
            binding.homeFlavorDeliveryTime.text = homeFlavor.delivery_time
            binding.homeFlavorDiscount.text = homeFlavor.discount

            Glide.with(activity)
                .load(homeFlavor.imageUri)
                .thumbnail(0.25f)
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_background)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .into(binding.homeFlavorImage)

            binding.root.setOnClickListener {
                onItemClick(homeFlavor)
            }
        }
    }
}