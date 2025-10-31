package com.example.ea.ui.restaurant.adapter

import android.app.Activity
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.ea.R
import com.example.ea.data.model.MenuItem
import com.example.ea.databinding.ItemMenuBinding

class MenuItemAdapter(
    private var menuItems: List<MenuItem>,
    private val activity: Activity,
    private val onItemClick: (MenuItem) -> Unit
) : RecyclerView.Adapter<MenuItemAdapter.MenuItemViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuItemViewHolder {
        val binding = ItemMenuBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MenuItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MenuItemViewHolder, position: Int) {
        holder.bind(menuItems[position])
    }

    override fun getItemCount(): Int = menuItems.size

    fun updateMenuItems(newMenuItems: List<MenuItem>) {
        menuItems = newMenuItems
        notifyDataSetChanged()
    }

    inner class MenuItemViewHolder(private val binding: ItemMenuBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(menuItem: MenuItem) {
            binding.menuItemName.text = menuItem.name
            binding.menuItemPrice.text = "TK ${menuItem.discountedPrice}"
            Glide.with(activity)
                .load(menuItem.imageUri)
                .thumbnail(0.25f)
                .placeholder(R.drawable.ic_launcher_background)
                .error(R.drawable.ic_launcher_background)
                .into(binding.menuItemImage)

            binding.root.setOnClickListener {
                onItemClick(menuItem)
            }
        }
    }
}