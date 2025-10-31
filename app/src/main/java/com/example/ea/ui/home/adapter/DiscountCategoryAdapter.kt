package com.example.ea.ui.home.adapter

import android.animation.ObjectAnimator
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.ea.R
import com.example.ea.data.model.DiscountCategory

class DiscountCategoryAdapter(
    private var categories: List<DiscountCategory>,
    private val fragmentActivity: FragmentActivity,
    private val onItemClick: (DiscountCategory) -> Unit
) : RecyclerView.Adapter<DiscountCategoryAdapter.DiscountCategoryViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DiscountCategoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_discount_category, parent, false)
        return DiscountCategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: DiscountCategoryViewHolder, position: Int) {
        val category = categories[position]
        holder.bind(category)

        holder.itemView.setOnClickListener {
            val elevationAnimator = ObjectAnimator.ofFloat(holder.itemView, "elevation", 4f, 12f, 4f)
            elevationAnimator.duration = 300
            elevationAnimator.start()

            onItemClick(category)
        }
    }

    override fun getItemCount(): Int = categories.size

    fun updateCategories(newCategories: List<DiscountCategory>) {
        val diffResult = DiffUtil.calculateDiff(DiscountCategoryDiffCallback(categories, newCategories))
        categories = newCategories
        diffResult.dispatchUpdatesTo(this)
    }

    class DiscountCategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imageView: ImageView = itemView.findViewById(R.id.categoryImage)
        private val titleText: TextView = itemView.findViewById(R.id.categoryTitle)
        private val subtitleText: TextView = itemView.findViewById(R.id.categorySubtitle)
        private val discountText: TextView = itemView.findViewById(R.id.categoryDiscount)

        fun bind(category: DiscountCategory) {
            titleText.text = category.title
            subtitleText.text = category.subtitle
            discountText.text = category.discount

            Glide.with(itemView.context)
                .load(category.imageUri)
                .thumbnail(0.25f)
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_background)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .into(imageView)
        }
    }

    private class DiscountCategoryDiffCallback(
        private val oldList: List<DiscountCategory>,
        private val newList: List<DiscountCategory>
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