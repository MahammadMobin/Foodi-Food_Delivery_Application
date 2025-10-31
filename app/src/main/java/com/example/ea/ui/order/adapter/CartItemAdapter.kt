package com.example.ea.ui.order.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.ea.R
import com.example.ea.data.model.CartItem

class CartItemAdapter(
    private var cartItems: List<CartItem>,
    private val onQuantityChanged: (CartItem, Int) -> Unit,
    private val onDelete: (CartItem) -> Unit
) : RecyclerView.Adapter<CartItemAdapter.CartViewHolder>() {

    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val itemImage: ImageView = itemView.findViewById(R.id.cartItemImage)
        val itemName: TextView = itemView.findViewById(R.id.cartItemName)
        val itemPrice: TextView = itemView.findViewById(R.id.cartItemPrice)
        val quantity: TextView = itemView.findViewById(R.id.quantity)
        val decreaseQuantity: ImageView = itemView.findViewById(R.id.decreaseQuantity)
        val increaseQuantity: ImageView = itemView.findViewById(R.id.increaseQuantity)
        val deleteItem: ImageView = itemView.findViewById(R.id.deleteItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val cartItem = cartItems[position]

        Glide.with(holder.itemView.context)
            .load(cartItem.imageUri ?: R.drawable.ic_launcher_background)
            .placeholder(R.drawable.ic_launcher_background)
            .error(R.drawable.ic_launcher_background)
            .into(holder.itemImage)

        holder.itemName.text = cartItem.name
        val price = cartItem.price
        val quantity = cartItem.quantity
        holder.itemPrice.text = "TK ${price * quantity}"
        holder.quantity.text = quantity.toString()

        holder.decreaseQuantity.setOnClickListener {
            if (quantity > 1) {
                println("Decreasing quantity for ${cartItem.name} from $quantity to ${quantity - 1}")
                onQuantityChanged(cartItem, quantity - 1)
            } else {
                println("Quantity is 1, deleting item: ${cartItem.name}")
                onDelete(cartItem)
            }
        }

        holder.increaseQuantity.setOnClickListener {
            println("Increasing quantity for ${cartItem.name} from $quantity to ${quantity + 1}")
            onQuantityChanged(cartItem, quantity + 1)
        }

        holder.deleteItem.setOnClickListener {
            println("Deleting item: ${cartItem.name}")
            onDelete(cartItem)
        }
    }

    override fun getItemCount(): Int = cartItems.size

    fun updateCartItems(newCartItems: List<CartItem>) {
        cartItems = newCartItems
        notifyDataSetChanged()
    }
}