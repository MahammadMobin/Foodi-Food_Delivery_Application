package com.example.ea.ui.cuisine.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ea.R
import com.example.ea.data.repository.PromotionRepository
import com.example.ea.databinding.FragmentCuisineItemsBinding
import com.example.ea.ui.cuisine.adapter.FoodItemAdapter
import com.example.ea.ui.cuisine.viewmodel.CuisineViewModel
import com.example.ea.ui.cuisine.viewmodel.CuisineViewModelFactory
import com.example.ea.ui.restaurant.view.RestaurantDetailsFragment

class CuisineItemsFragment : Fragment() {

    private var _binding: FragmentCuisineItemsBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: CuisineViewModel
    private lateinit var foodItemAdapter: FoodItemAdapter
    private var category: String = "Unknown"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCuisineItemsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Get category from arguments
        category = arguments?.getString("category") ?: "Unknown"
        binding.categoryTitle.text = category
        println("Category set to: $category")

        // Initialize ViewModel
        val repository = PromotionRepository()
        val factory = CuisineViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[CuisineViewModel::class.java]

        // Set up RecyclerView
        binding.foodRecycler.apply {
            layoutManager = LinearLayoutManager(requireContext())
            foodItemAdapter = FoodItemAdapter(
                items = emptyList(),
                activity = requireActivity(),
                onItemClick = { foodItem ->
                    println("Food item clicked: $foodItem")
                    val fragment = RestaurantDetailsFragment()
                    val bundle = Bundle().apply {
                        putString("restaurant_name", foodItem.name)
                        putFloat("rating", foodItem.rating)
                        putString("delivery_time", foodItem.delivery_time)
                        putString("image_uri", foodItem.image_uri)
                        putInt("restaurant_id", foodItem.id)
                    }
                    fragment.arguments = bundle
                    requireActivity().supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, fragment)
                        .addToBackStack(null)
                        .commit()
                }
            )
            adapter = foodItemAdapter
            isNestedScrollingEnabled = false
        }

        // Fetch foods by category
        println("Fetching foods for category: $category")
        viewModel.fetchFoodsByCategory(category)

        // Observe foods
        viewModel.foods.observe(viewLifecycleOwner) { foods ->
            if (foods != null && foods.isNotEmpty()) {
                println("Foods loaded: $foods")
                val discountItems = foods.map { foodItem ->
                    com.example.ea.data.model.DiscountItem(
                        id = foodItem.id,
                        categoryId = "",
                        name = foodItem.name,
                        category = foodItem.category,
                        rating = foodItem.rating,
                        delivery_time = foodItem.delivery_time,
                        delivery_fee = foodItem.delivery_fee.toInt(),
                        distance = "N/A",
                        image_uri = foodItem.image_uri,
                        badge = "FOODI"
                    )
                }
                foodItemAdapter.updateItems(discountItems)
            } else {
                println("No foods available for category: $category")
                foodItemAdapter.updateItems(emptyList())
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}