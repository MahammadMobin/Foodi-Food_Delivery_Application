package com.example.ea.ui.restaurant.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.ea.R
import com.example.ea.data.model.CartItem
import com.example.ea.data.model.MenuItem
import com.example.ea.data.repository.PromotionRepository
import com.example.ea.databinding.DialogMenuItemBinding
import com.example.ea.databinding.FragmentRestaurantDetailsBinding
import com.example.ea.ui.home.view.MainActivity
import com.example.ea.ui.restaurant.adapter.MenuItemAdapter
import com.example.ea.ui.restaurant.viewmodel.RestaurantDetailsViewModel
import com.example.ea.ui.restaurant.viewmodel.RestaurantDetailsViewModelFactory

class RestaurantDetailsFragment : Fragment() {

    private var _binding: FragmentRestaurantDetailsBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: RestaurantDetailsViewModel
    private lateinit var menuItemAdapter: MenuItemAdapter
    private var restaurantId: Int = -1

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRestaurantDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val repository = PromotionRepository()
        val factory = RestaurantDetailsViewModelFactory(repository)
        viewModel = ViewModelProvider(requireActivity(), factory)[RestaurantDetailsViewModel::class.java]

        val name = arguments?.getString("restaurant_name") ?: "Unknown Restaurant"
        val deliveryTime = arguments?.getString("delivery_time") ?: "N/A"
        val rating = arguments?.getFloat("rating") ?: 0.0f
        val imageUri = arguments?.getString("image_uri") ?: ""
        restaurantId = arguments?.getInt("restaurant_id") ?: -1

        // Set the current restaurant ID in MainActivity
        (requireActivity() as MainActivity).setCurrentRestaurantId(restaurantId)

        binding.restaurantName.text = "$name"
        //binding.restaurantDeliveryTime.text = "$deliveryTime min"
        binding.restaurantDistance.text = "755 m away"
        binding.restaurantRating.text = rating.toString()
        binding.restaurantReview.text = "Review"
        binding.minOrderValue.text = "Min Order Value TK 100"

        Glide.with(this)
            .load(imageUri)
            .thumbnail(0.25f)
            .placeholder(R.drawable.ic_launcher_background)
            .error(R.drawable.ic_launcher_background)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .into(binding.restaurantImage)

        binding.menuRecycler.apply {
            layoutManager = LinearLayoutManager(requireContext())
            menuItemAdapter = MenuItemAdapter(emptyList(), requireActivity()) { menuItem ->
                showMenuItemDialog(menuItem)
            }
            adapter = menuItemAdapter
            isNestedScrollingEnabled = false
        }

        if (restaurantId != -1) {
            viewModel.fetchMenuItems(restaurantId)
            viewModel.fetchCartItems(restaurantId)
        }

        viewModel.menuItems.observe(viewLifecycleOwner) { menuItems ->
            if (menuItems != null && menuItems.isNotEmpty()) {
                menuItemAdapter.updateMenuItems(menuItems)
            } else {
                menuItemAdapter.updateMenuItems(emptyList())
            }
        }

        viewModel.cartItems.observe(viewLifecycleOwner) { cartItems ->
            if (cartItems != null && cartItems.isNotEmpty()) {
                binding.viewCartButton.text = "View Cart (${cartItems.size})"
            } else {
                binding.viewCartButton.text = "View Cart"
            }
        }

        viewModel.cartResult.observe(viewLifecycleOwner) { success ->
            if (success) {
                Toast.makeText(requireContext(), "Item added to cart", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Failed to add to cart", Toast.LENGTH_SHORT).show()
            }
        }

        binding.viewCartButton.setOnClickListener {
            // Use MainActivity's method to load OrderFragment
            val mainActivity = requireActivity() as MainActivity
            mainActivity.loadOrderFragment(restaurantId, name)
        }
    }

    private fun showMenuItemDialog(menuItem: MenuItem) {
        val dialog = MenuItemDialog(menuItem) { selectedMenuItem, quantity ->
            val cartItem = CartItem(
                id = 0,
                restaurantId = restaurantId,
                menuItemId = selectedMenuItem.id,
                name = selectedMenuItem.name,
                price = selectedMenuItem.discountedPrice.toFloat(),
                quantity = quantity,
                imageUri = selectedMenuItem.imageUri
            )
            viewModel.addToCart(cartItem)
        }
        dialog.show(childFragmentManager, "MenuItemDialog")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

class MenuItemDialog(
    private val menuItem: MenuItem,
    private val onAddToCart: (MenuItem, Int) -> Unit
) : DialogFragment() {

    private var _binding: DialogMenuItemBinding? = null
    private val binding get() = _binding!!
    private var quantity = 1

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = DialogMenuItemBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        dialog?.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog?.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        dialog?.window?.setGravity(android.view.Gravity.BOTTOM)

        binding.dialogMenuItemName.text = menuItem.name
        binding.dialogMenuItemPrice.text = "TK ${menuItem.discountedPrice}"
        binding.quantity.text = quantity.toString()

        Glide.with(this)
            .load(menuItem.imageUri)
            .thumbnail(0.25f)
            .placeholder(R.drawable.ic_launcher_background)
            .error(R.drawable.ic_launcher_background)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .into(binding.dialogMenuItemImage)

        binding.increaseQuantity.setOnClickListener {
            quantity++
            binding.quantity.text = quantity.toString()
        }

        binding.decreaseQuantity.setOnClickListener {
            if (quantity > 1) {
                quantity--
                binding.quantity.text = quantity.toString()
            }
        }

        binding.addToCartButton.setOnClickListener {
            onAddToCart(menuItem, quantity)
            dismiss()
        }

        binding.closeDialog.setOnClickListener {
            dismiss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}