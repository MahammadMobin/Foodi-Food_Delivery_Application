package com.example.ea.ui.promotion.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.ea.R
import com.example.ea.data.model.PromotionItem

class PromotionItemAdapter(
    private var items: List<PromotionItem>,
    private val activity: FragmentActivity,
    private val onItemClick: (PromotionItem) -> Unit
) : RecyclerView.Adapter<PromotionItemAdapter.PromotionItemViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PromotionItemViewHolder {
        println("Creating view holder for PromotionItemAdapter")
        val view = LayoutInflater.from(parent.context).inflate(R.layout.pro_item, parent, false)
        return PromotionItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: PromotionItemViewHolder, position: Int) {
        val item = items[position]
        println("Binding item at position $position: $item")
        holder.bind(item)
    }

    override fun getItemCount(): Int {
        println("Item count: ${items.size}")
        return items.size
    }

    fun updateItems(newItems: List<PromotionItem>) {
        println("Updating items: $newItems")
        items = newItems
        notifyDataSetChanged()
    }

    inner class PromotionItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val proImage: ImageView = itemView.findViewById(R.id.proImage)
        private val badgeText: TextView = itemView.findViewById(R.id.badgeText)
        private val discountTag: TextView = itemView.findViewById(R.id.discountTag)
        private val proName: TextView = itemView.findViewById(R.id.proName)
        private val ratingText: TextView = itemView.findViewById(R.id.ratingText)
        private val distanceText: TextView = itemView.findViewById(R.id.distanceText)
        private val categoryText: TextView = itemView.findViewById(R.id.categoryText)
        private val deliveryTime: TextView = itemView.findViewById(R.id.deliveryTime)
        private val deliveryFee: TextView = itemView.findViewById(R.id.deliveryFee)

        fun bind(item: PromotionItem) {
            println("Binding promotion item: $item")

            Glide.with(activity)
                .load(item.image_url)
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_background)
                .into(proImage)

            badgeText.text = item.badge
            discountTag.text = "Flat 15% OFF"
            proName.text = item.name
            ratingText.text = item.rating.toString()
            distanceText.text = item.distance
            categoryText.text = item.category
            deliveryTime.text = item.delivery_time
            deliveryFee.text = "৳${item.delivery_fee} Delivery Fee"

            itemView.setOnClickListener {
                println("Item clicked: $item")
                onItemClick(item)
            }
        }
    }
}