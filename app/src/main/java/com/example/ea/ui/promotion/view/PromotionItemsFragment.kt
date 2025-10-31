package com.example.ea.ui.promotion.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ea.R
import com.example.ea.data.repository.PromotionRepository
import com.example.ea.databinding.FragmentPromotionItemsBinding
import com.example.ea.ui.promotion.adapter.PromotionItemAdapter
import com.example.ea.ui.promotion.viewmodel.PromotionItemsViewModel
import com.example.ea.ui.promotion.viewmodel.PromotionItemsViewModelFactory
import com.example.ea.ui.restaurant.view.RestaurantDetailsFragment

class PromotionItemsFragment : Fragment() {

    private var _binding: FragmentPromotionItemsBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: PromotionItemsViewModel
    private lateinit var promotionItemAdapter: PromotionItemAdapter
    private var promotionId: String = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPromotionItemsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Get promotionId from arguments
        promotionId = arguments?.getString("promotionId") ?: ""
        binding.promotionTitle.text = "Promotion Items"
        println("Promotion ID set to: $promotionId")

        // Initialize ViewModel
        val repository = PromotionRepository()
        val factory = PromotionItemsViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[PromotionItemsViewModel::class.java]

        // Set up RecyclerView
        binding.promotionItemsRecycler.apply {
            layoutManager = LinearLayoutManager(requireContext())
            promotionItemAdapter = PromotionItemAdapter(
                items = emptyList(),
                activity = requireActivity(),
                onItemClick = { promotionItem ->
                    println("Promotion item clicked: $promotionItem")
                    val fragment = RestaurantDetailsFragment()
                    val bundle = Bundle().apply {
                        putString("restaurant_name", promotionItem.name)
                        putFloat("rating", promotionItem.rating)
                        putString("delivery_time", promotionItem.delivery_time)
                        putString("image_uri", promotionItem.image_url)
                        putInt("restaurant_id", promotionItem.id.toIntOrNull() ?: -1)
                    }
                    fragment.arguments = bundle
                    requireActivity().supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, fragment)
                        .addToBackStack(null)
                        .commit()
                }
            )
            adapter = promotionItemAdapter
            isNestedScrollingEnabled = false
        }

        // Fetch promotion items
        println("Fetching promotion items for promotionId: $promotionId")
        viewModel.fetchPromotionItems(promotionId)

        // Observe promotion items
        viewModel.promotionItems.observe(viewLifecycleOwner) { items ->
            if (items != null && items.isNotEmpty()) {
                println("Promotion items loaded: $items")
                promotionItemAdapter.updateItems(items)
                binding.promotionItemsRecycler.visibility = View.VISIBLE
                binding.promotionItemsEmpty.visibility = View.GONE
            } else {
                println("No promotion items available for promotionId: $promotionId")
                promotionItemAdapter.updateItems(emptyList())
                binding.promotionItemsRecycler.visibility = View.GONE
                binding.promotionItemsEmpty.visibility = View.VISIBLE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance(promotionId: String): PromotionItemsFragment {
            val fragment = PromotionItemsFragment()
            val args = Bundle().apply {
                putString("promotionId", promotionId)
            }
            fragment.arguments = args
            return fragment
        }
    }
}