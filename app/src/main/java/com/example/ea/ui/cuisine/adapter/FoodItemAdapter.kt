package com.example.ea.ui.cuisine.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.ea.R
import com.example.ea.data.model.DiscountItem

class FoodItemAdapter(
    private var items: List<DiscountItem>,
    private val activity: FragmentActivity,
    private val onItemClick: (DiscountItem) -> Unit
) : RecyclerView.Adapter<FoodItemAdapter.FoodItemViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodItemViewHolder {
        println("Creating view holder for FoodItemAdapter")
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_foodd, parent, false)
        return FoodItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: FoodItemViewHolder, position: Int) {
        val item = items[position]
        println("Binding item at position $position: $item")
        holder.bind(item)
    }

    override fun getItemCount(): Int {
        println("Item count: ${items.size}")
        return items.size
    }

    fun updateItems(newItems: List<DiscountItem>) {
        val diffCallback = DiscountItemDiffCallback(this.items, newItems)
        val diffResult = DiffUtil.calculateDiff(diffCallback)
        this.items = newItems
        diffResult.dispatchUpdatesTo(this)
    }

    inner class FoodItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val foodImage: ImageView = itemView.findViewById(R.id.foodImage)
        private val badgeText: TextView = itemView.findViewById(R.id.badgeText)
        private val discountTag: TextView = itemView.findViewById(R.id.discountTag)
        private val restaurantName: TextView = itemView.findViewById(R.id.restaurantName)
        private val ratingText: TextView = itemView.findViewById(R.id.ratingText)
        private val distanceText: TextView = itemView.findViewById(R.id.distanceText)
        private val categoryText: TextView = itemView.findViewById(R.id.categoryText)
        private val deliveryTime: TextView = itemView.findViewById(R.id.deliveryTime)
        private val deliveryFee: TextView = itemView.findViewById(R.id.deliveryFee)

        fun bind(item: DiscountItem) {
            println("Binding discount item: $item")

            // UI এ ডাটা সেট করা
            Glide.with(activity)
                .load(item.image_uri) // image_uri এর পরিবর্তে imageUri
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_background)
                .into(foodImage)

            badgeText.text = item.badge
            discountTag.text = "Flat 10% OFF"
            restaurantName.text = item.name
            ratingText.text = item.rating.toString()
            distanceText.text = item.distance
            categoryText.text = item.category
            deliveryTime.text = item.delivery_time
            deliveryFee.text = "৳${item.delivery_fee} Delivery Fee"

            // ক্লিক লিসেনার সেট করা
            itemView.setOnClickListener {
                println("Item clicked: $item")
                onItemClick(item)
            }
        }
    }

    private class DiscountItemDiffCallback(
        private val oldList: List<DiscountItem>,
        private val newList: List<DiscountItem>
    ) : DiffUtil.Callback() {

        override fun getOldListSize(): Int = oldList.size
        override fun getNewListSize(): Int = newList.size

        override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
            return oldList[oldItemPosition].id == newList[newItemPosition].id
        }

        override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
            return oldList[oldItemPosition] == newList[newItemPosition]
        }
    }
}