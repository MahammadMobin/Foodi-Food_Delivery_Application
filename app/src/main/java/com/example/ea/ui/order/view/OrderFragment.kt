package com.example.ea.ui.order.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ea.R
import com.example.ea.data.repository.PromotionRepository
import com.example.ea.databinding.FragmentOrderBinding
import com.example.ea.ui.home.view.HomeFragment
import com.example.ea.ui.order.adapter.CartItemAdapter
import com.example.ea.ui.restaurant.viewmodel.RestaurantDetailsViewModel
import com.example.ea.ui.restaurant.viewmodel.RestaurantDetailsViewModelFactory

class OrderFragment : Fragment() {

    private var _binding: FragmentOrderBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: RestaurantDetailsViewModel
    private lateinit var cartItemAdapter: CartItemAdapter
    private var restaurantId: Int = -1

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOrderBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val repository = PromotionRepository()
        val factory = RestaurantDetailsViewModelFactory(repository)
        viewModel = ViewModelProvider(requireActivity(), factory)[RestaurantDetailsViewModel::class.java]

        restaurantId = arguments?.getInt("restaurant_id") ?: -1
        println("OrderFragment: restaurantId = $restaurantId")

        binding.restaurantName.text = arguments?.getString("restaurant_name") ?: "Restaurant"

        binding.cartRecycler.apply {
            layoutManager = LinearLayoutManager(requireContext())
            cartItemAdapter = CartItemAdapter(
                emptyList(),
                onQuantityChanged = { cartItem, newQuantity ->
                    println("OrderFragment: Updating quantity for ${cartItem.name} to $newQuantity")
                    val updatedCartItem = cartItem.copy(quantity = newQuantity)
                    viewModel.updateCartItem(updatedCartItem, requireContext())
                },
                onDelete = { cartItem ->
                    println("OrderFragment: Deleting item ${cartItem.name}")
                    viewModel.deleteCartItem(cartItem, requireContext())
                }
            )
            adapter = cartItemAdapter
            isNestedScrollingEnabled = false
        }

        if (restaurantId != -1) {
            viewModel.fetchCartItems(restaurantId)
        }

        viewModel.cartItems.observe(viewLifecycleOwner) { cartItems ->
            println("OrderFragment: Cart items updated: $cartItems")
            if (cartItems != null && cartItems.isNotEmpty()) {
                // Filter cart items by restaurantId
                val filteredCartItems = if (restaurantId != -1) {
                    cartItems.filter { it.restaurantId == restaurantId }
                } else {
                    cartItems
                }
                cartItemAdapter.updateCartItems(filteredCartItems)
                val totalPrice = filteredCartItems.sumOf { item ->
                    val price = item.price.toDouble()
                    val quantity = item.quantity
                    price * quantity
                }
                binding.totalPrice.text = "TK $totalPrice"
            } else {
                cartItemAdapter.updateCartItems(emptyList())
                binding.totalPrice.text = "TK 0"
            }
        }

        binding.clearCart.setOnClickListener {
            println("OrderFragment: Clearing cart for restaurantId $restaurantId")
            viewModel.clearCart(restaurantId, requireContext())
        }

        binding.addMoreItems.setOnClickListener {
            // Clear back stack and navigate to HomeFragment
            val fragmentManager = requireActivity().supportFragmentManager
            for (i in 0 until fragmentManager.backStackEntryCount) {
                fragmentManager.popBackStack()
            }
            val fragment = HomeFragment()
            requireActivity().supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit()
        }

        binding.addFrequentlyBought.setOnClickListener {
            Toast.makeText(requireContext(), "Add frequently bought item", Toast.LENGTH_SHORT).show()
        }

        binding.reviewPaymentButton.setOnClickListener {
            Toast.makeText(requireContext(), "Review payment & address", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}