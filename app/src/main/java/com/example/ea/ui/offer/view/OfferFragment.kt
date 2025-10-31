package com.example.ea.ui.offer.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ea.R
import com.example.ea.data.repository.PromotionRepository
import com.example.ea.databinding.FragmentOfferBinding
import com.example.ea.ui.offer.adapter.OfferItemAdapter
import com.example.ea.ui.offer.viewmodel.OfferViewModel
import com.example.ea.ui.offer.viewmodel.OfferViewModelFactory
import com.example.ea.ui.restaurant.view.RestaurantDetailsFragment

class OfferFragment : Fragment() {

    private var _binding: FragmentOfferBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: OfferViewModel
    private lateinit var offerItemAdapter: OfferItemAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOfferBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize ViewModel
        val repository = PromotionRepository()
        val factory = OfferViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[OfferViewModel::class.java]

        // Set up RecyclerView
        binding.offerItemsRecycler.apply {
            layoutManager = LinearLayoutManager(requireContext())
            offerItemAdapter = OfferItemAdapter(
                items = emptyList(),
                activity = requireActivity(),
                onItemClick = { offerItem ->
                    println("Offer item clicked: $offerItem")
                    val fragment = RestaurantDetailsFragment()
                    val bundle = Bundle().apply {
                        putString("restaurant_name", offerItem.name)
                        putFloat("rating", offerItem.rating)
                        putString("delivery_time", "30-40 mins") // Assuming a default delivery time
                        putString("image_uri", offerItem.image_url)
                        putInt("restaurant_id", offerItem.id.toIntOrNull() ?: -1)
                    }
                    fragment.arguments = bundle
                    requireActivity().supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, fragment)
                        .addToBackStack(null)
                        .commit()
                }
            )
            adapter = offerItemAdapter
            isNestedScrollingEnabled = false
        }

        // Fetch offer items
        println("Fetching offer items...")
        viewModel.fetchOfferItems()

        // Observe offer items
        viewModel.offerItems.observe(viewLifecycleOwner) { items ->
            if (items != null && items.isNotEmpty()) {
                println("Offer items loaded: $items")
                offerItemAdapter.updateItems(items)
                binding.offerItemsRecycler.visibility = View.VISIBLE
                binding.offerItemsEmpty.visibility = View.GONE
            } else {
                println("No offer items available")
                offerItemAdapter.updateItems(emptyList())
                binding.offerItemsRecycler.visibility = View.GONE
                binding.offerItemsEmpty.visibility = View.VISIBLE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}