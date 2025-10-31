package com.example.ea.ui.discount.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ea.R
import com.example.ea.data.repository.PromotionRepository
import com.example.ea.databinding.FragmentDiscountItemsBinding
import com.example.ea.ui.cuisine.adapter.FoodItemAdapter
import com.example.ea.ui.discount.viewmodel.DiscountViewModel
import com.example.ea.ui.discount.viewmodel.DiscountViewModelFactory
import com.example.ea.ui.restaurant.view.RestaurantDetailsFragment

class DiscountItemsFragment : Fragment() {

    private var _binding: FragmentDiscountItemsBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: DiscountViewModel
    private lateinit var discountItemsAdapter: FoodItemAdapter
    private var categoryId: String = ""
    private var categoryTitle: String = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDiscountItemsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Get categoryId and categoryTitle from arguments
        categoryId = arguments?.getString("categoryId") ?: ""
        categoryTitle = arguments?.getString("categoryTitle") ?: "Discount Items"
        binding.categoryTitle.text = categoryTitle

        // Initialize ViewModel
        val repository = PromotionRepository()
        val factory = DiscountViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[DiscountViewModel::class.java]

        // Set up RecyclerView
        binding.discountItemsRecycler.apply {
            layoutManager = LinearLayoutManager(requireContext())
            discountItemsAdapter = FoodItemAdapter(
                items = emptyList(),
                activity = requireActivity(),
                onItemClick = { item ->
                    val fragment = RestaurantDetailsFragment()
                    val bundle = Bundle().apply {
                        putString("restaurant_name", item.name)
                        putFloat("rating", item.rating)
                        putString("delivery_time", item.delivery_time)
                        putString("image_uri", item.image_uri)
                        putInt("restaurant_id", item.id)
                    }
                    fragment.arguments = bundle
                    requireActivity().supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, fragment)
                        .addToBackStack(null)
                        .commit()
                }
            )
            adapter = discountItemsAdapter
            isNestedScrollingEnabled = false
        }

        // Fetch discount items by categoryId
        viewModel.fetchDiscountItems(categoryId)

        // Observe discount items
        viewModel.discountItems.observe(viewLifecycleOwner) { items ->
            if (items != null && items.isNotEmpty()) {
                discountItemsAdapter.updateItems(items)
                binding.discountItemsRecycler.visibility = View.VISIBLE
                binding.discountItemsEmpty.visibility = View.GONE
            } else {
                discountItemsAdapter.updateItems(emptyList())
                binding.discountItemsRecycler.visibility = View.GONE
                binding.discountItemsEmpty.visibility = View.VISIBLE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance(categoryId: String, categoryTitle: String): DiscountItemsFragment {
            val fragment = DiscountItemsFragment()
            val args = Bundle().apply {
                putString("categoryId", categoryId)
                putString("categoryTitle", categoryTitle)
            }
            fragment.arguments = args
            return fragment
        }
    }
}