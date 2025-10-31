package com.example.ea.ui.home.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.ea.R
import com.example.ea.data.model.Promotion

class PromotionAdapter(
    private var promotions: List<Promotion>,
    private val activity: FragmentActivity,
    private val onItemClick: (Promotion) -> Unit
) : RecyclerView.Adapter<PromotionAdapter.PromotionViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PromotionViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_promotion, parent, false)
        return PromotionViewHolder(view)
    }

    override fun onBindViewHolder(holder: PromotionViewHolder, position: Int) {
        val promotion = promotions[position]
        holder.bind(promotion)
    }

    override fun getItemCount(): Int = promotions.size

    fun updatePromotions(newPromotions: List<Promotion>) {
        promotions = newPromotions
        notifyDataSetChanged()
    }

    inner class PromotionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val promotionImage: ImageView = itemView.findViewById(R.id.promotionBanner)

        fun bind(promotion: Promotion) {
            Glide.with(activity)
                .load(promotion.url)
                .thumbnail(0.25f)
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_background)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .into(promotionImage)

            itemView.setOnClickListener {
                onItemClick(promotion)
            }
        }
    }
}