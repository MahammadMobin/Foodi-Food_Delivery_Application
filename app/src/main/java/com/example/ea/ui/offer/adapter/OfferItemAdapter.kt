package com.example.ea.ui.offer.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.ea.R
import com.example.ea.data.model.OfferItem

class OfferItemAdapter(
    private var items: List<OfferItem>,
    private val activity: FragmentActivity,
    private val onItemClick: (OfferItem) -> Unit
) : RecyclerView.Adapter<OfferItemAdapter.OfferItemViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OfferItemViewHolder {
        println("Creating view holder for OfferItemAdapter")
        val view = LayoutInflater.from(parent.context).inflate(R.layout.offer_item, parent, false)
        return OfferItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: OfferItemViewHolder, position: Int) {
        val item = items[position]
        println("Binding item at position $position: $item")
        holder.bind(item)
    }

    override fun getItemCount(): Int {
        println("Item count: ${items.size}")
        return items.size
    }

    fun updateItems(newItems: List<OfferItem>) {
        println("Updating items: $newItems")
        items = newItems
        notifyDataSetChanged()
    }

    inner class OfferItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val discountTag: TextView = itemView.findViewById(R.id.discountTag)
        private val offerImage: ImageView = itemView.findViewById(R.id.offerImage)
        private val offerName: TextView = itemView.findViewById(R.id.offerName)
        private val categoryText: TextView = itemView.findViewById(R.id.categoryText)
        private val ratingText: TextView = itemView.findViewById(R.id.ratingText)
       // private val freeDeliveryTag: TextView = itemView.findViewById(R.id.freeDeliveryTag)
        //private val newTag: TextView = itemView.findViewById(R.id.newTag)
        private val deliveryFeeTag: TextView = itemView.findViewById(R.id.deliveryFeeTag)

        fun bind(item: OfferItem) {
            println("Binding offer item: $item")

            discountTag.text = "${item.discount_percentage}% OFF"
            Glide.with(activity)
                .load(item.image_url)
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_background)
                .into(offerImage)
            offerName.text = item.name
            categoryText.text = item.category
            ratingText.text = item.rating.toString()

            // Handle tags
            //freeDeliveryTag.visibility = if (item.free_delivery) View.VISIBLE else View.GONE
            //newTag.visibility = if (item.is_new) View.VISIBLE else View.GONE
            if (item.delivery_fee > 0) {
                deliveryFeeTag.text = "৳${item.delivery_fee}"
                deliveryFeeTag.visibility = View.VISIBLE
            } else {
                deliveryFeeTag.visibility = View.GONE
            }

            itemView.setOnClickListener {
                println("Item clicked: $item")
                onItemClick(item)
            }
        }
    }
}