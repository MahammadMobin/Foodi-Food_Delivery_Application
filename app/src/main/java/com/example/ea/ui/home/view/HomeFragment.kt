package com.example.ea.ui.home.view

import android.content.Context
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.ea.R
import com.example.ea.data.repository.PromotionRepository
import com.example.ea.databinding.FragmentHomeBinding
import com.example.ea.ui.cuisine.view.CuisineItemsFragment
import com.example.ea.ui.discount.view.DiscountItemsFragment
import com.example.ea.ui.home.adapter.DiscountCategoryAdapter
import com.example.ea.ui.home.adapter.HomeFlavorAdapter
import com.example.ea.ui.home.adapter.PopularCuisineAdapter
import com.example.ea.ui.home.adapter.PromotionAdapter
import com.example.ea.ui.home.viewmodel.HomeViewModel
import com.example.ea.ui.home.viewmodel.HomeViewModelFactory
import com.example.ea.ui.promotion.view.PromotionItemsFragment
import com.example.ea.ui.restaurant.view.RestaurantDetailsFragment

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: HomeViewModel
    private lateinit var promotionAdapter: PromotionAdapter
    private lateinit var discountCategoryAdapter: DiscountCategoryAdapter
    private lateinit var popularCuisineAdapter: PopularCuisineAdapter
    private lateinit var homeFlavorAdapter: HomeFlavorAdapter

    private val promotionHandler = Handler(Looper.getMainLooper())
    private var promotionPosition = 0
    private val promotionAutoScrollRunnable = object : Runnable {
        override fun run() {
            if (!isAdded || _binding == null) return

            if (promotionAdapter.itemCount > 0) {
                promotionPosition++
                if (promotionPosition >= promotionAdapter.itemCount) {
                    promotionPosition = 0
                }
                binding.promotionRecycler.smoothScrollToPosition(promotionPosition)
                savePromotionPosition(promotionPosition)
            }
            promotionHandler.postDelayed(this, 3000)
        }
    }

    private val homeFlavorHandler = Handler(Looper.getMainLooper())
    private var homeFlavorPosition = 0
    private val homeFlavorAutoScrollRunnable = object : Runnable {
        override fun run() {
            if (!isAdded || _binding == null) return

            if (homeFlavorAdapter.itemCount > 0) {
                homeFlavorPosition++
                if (homeFlavorPosition >= homeFlavorAdapter.itemCount) {
                    homeFlavorPosition = 0
                }
                binding.homeFlavorRecycler.smoothScrollToPosition(homeFlavorPosition)
                saveHomeFlavorPosition(homeFlavorPosition)
            }
            homeFlavorHandler.postDelayed(this, 3000)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val scrollY = getScrollPosition()
        binding.root.post {
            if (_binding != null) {
                binding.root.scrollTo(0, scrollY)
            }
        }

        promotionPosition = getPromotionPosition()
        homeFlavorPosition = getHomeFlavorPosition()

        try {
            // Initialize the PromotionRepository (you should replace this with your actual implementation)
            val repository = PromotionRepository()
            val factory = HomeViewModelFactory(repository)
            viewModel = ViewModelProvider(this, factory)[HomeViewModel::class.java]
        } catch (e: Exception) {
            e.printStackTrace()
            return
        }

        binding.promotionRecycler.apply {
            layoutManager = LinearLayoutManager(
                requireContext(), LinearLayoutManager.HORIZONTAL, false
            )
            promotionAdapter = PromotionAdapter(
                emptyList(),
                requireActivity()
            ) { promotion ->
                saveScrollPosition(binding.root.scrollY)
                val fragment = PromotionItemsFragment.newInstance(promotion.id)
                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.fragmentContainer, fragment)
                    .addToBackStack(null)
                    .commit()
            }
            adapter = promotionAdapter
            isNestedScrollingEnabled = false
            smoothScrollToPosition(promotionPosition)
        }

        viewModel.promotions.observe(viewLifecycleOwner) { promotions ->
            if (!promotions.isNullOrEmpty()) {
                println("Promotions loaded: $promotions")
                promotionAdapter.updatePromotions(promotions)
                startPromotionAutoScroll()
            } else {
                println("No promotions available")
                promotionAdapter.updatePromotions(emptyList())
            }
        }

        binding.discountCategoryRecycler.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            discountCategoryAdapter = DiscountCategoryAdapter(
                emptyList(),
                requireActivity()
            ) { category ->
                saveScrollPosition(binding.root.scrollY)
                val fragment = DiscountItemsFragment.newInstance(category.id, "ALL ${category.title}")
                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.fragmentContainer, fragment)
                    .addToBackStack(null)
                    .commit()
            }
            adapter = discountCategoryAdapter
            isNestedScrollingEnabled = false
        }

        viewModel.discountCategories.observe(viewLifecycleOwner) { categories ->
            if (!categories.isNullOrEmpty()) {
                println("Discount categories loaded: $categories")
                discountCategoryAdapter.updateCategories(categories)
                binding.discountCategoryRecycler.visibility = View.VISIBLE
                binding.discountCategoriesEmpty.visibility = View.GONE
            } else {
                println("No discount categories available")
                discountCategoryAdapter.updateCategories(emptyList())
                binding.discountCategoryRecycler.visibility = View.GONE
                binding.discountCategoriesEmpty.visibility = View.VISIBLE
            }
        }

        binding.popularCuisineRecycler.apply {
            layoutManager = GridLayoutManager(requireContext(), 4)
            popularCuisineAdapter = PopularCuisineAdapter(emptyList(), requireActivity()) { category ->
                val fragment = CuisineItemsFragment()
                val bundle = Bundle().apply {
                    putString("category", category)
                }
                fragment.arguments = bundle
                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.fragmentContainer, fragment)
                    .addToBackStack(null)
                    .commit()
            }
            adapter = popularCuisineAdapter
            isNestedScrollingEnabled = false
        }

        val popularCuisines = listOf(
            "Biriyani", "Burger", "Pizza", "Chicken",
            "Japanese", "Bangali", "Cake & Pastry", "Pakistani"
        )
        popularCuisineAdapter.updateCuisines(popularCuisines)

        viewModel.newOnFoodi.observe(viewLifecycleOwner) { newOnFoodi ->
            if (newOnFoodi != null) {
                println("New on Foodi loaded: $newOnFoodi")
                binding.newOnFoodiName.text = newOnFoodi.name
                binding.newOnFoodiCategory.text = newOnFoodi.category
                binding.newOnFoodiRating.text = newOnFoodi.rating.toString()
                binding.newOnFoodiDeliveryFee.text = "${newOnFoodi.delivery_fee} Delivery Fee"
                binding.newOnFoodiDeliveryTime.text = newOnFoodi.delivery_time

                Glide.with(this)
                    .load(newOnFoodi.imageUri)
                    .thumbnail(0.25f)
                    .placeholder(R.drawable.ic_launcher_background)
                    .error(R.drawable.ic_launcher_background)
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .into(binding.newOnFoodiImage)

                binding.newOnFoodiCard.setOnClickListener {
                    saveScrollPosition(binding.root.scrollY)
                    val fragment = RestaurantDetailsFragment()
                    val bundle = Bundle().apply {
                        putString("restaurant_name", newOnFoodi.name)
                        putFloat("rating", newOnFoodi.rating)
                        putString("delivery_time", newOnFoodi.delivery_time)
                        putString("image_uri", newOnFoodi.imageUri)
                        putInt("restaurant_id", newOnFoodi.id)
                    }
                    fragment.arguments = bundle

                    requireActivity().supportFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, fragment)
                        .addToBackStack(null)
                        .commit()
                }
            } else {
                println("No new on Foodi available")
            }
        }

        binding.homeFlavorRecycler.apply {
            layoutManager = LinearLayoutManager(
                requireContext(), LinearLayoutManager.HORIZONTAL, false
            )
            homeFlavorAdapter = HomeFlavorAdapter(emptyList(), requireActivity()) { homeFlavor ->
                saveScrollPosition(binding.root.scrollY)
                val fragment = RestaurantDetailsFragment()
                val bundle = Bundle().apply {
                    putString("restaurant_name", homeFlavor.name)
                    putFloat("rating", homeFlavor.rating)
                    putString("delivery_time", homeFlavor.delivery_time)
                    putString("image_uri", homeFlavor.imageUri)
                    putInt("restaurant_id", homeFlavor.id)
                }
                fragment.arguments = bundle

                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.fragmentContainer, fragment)
                    .addToBackStack(null)
                    .commit()
            }
            adapter = homeFlavorAdapter
            isNestedScrollingEnabled = false
            smoothScrollToPosition(homeFlavorPosition)
        }

        viewModel.homeFlavors.observe(viewLifecycleOwner) { homeFlavors ->
            if (!homeFlavors.isNullOrEmpty()) {
                println("Home flavors loaded: $homeFlavors")
                homeFlavorAdapter.updateHomeFlavors(homeFlavors)
                startHomeFlavorAutoScroll()
            } else {
                println("No home flavors available")
                homeFlavorAdapter.updateHomeFlavors(emptyList())
            }
        }

        if (!viewModel.isDataFetched) {
            println("Fetching all data...")
            viewModel.fetchPromotions()
            viewModel.fetchDiscountCategories()
            viewModel.fetchPopularCuisines()
            viewModel.fetchNewOnFoodi()
            viewModel.fetchHomeFlavors()
            viewModel.isDataFetched = true
        }
    }

    private fun startPromotionAutoScroll() {
        promotionHandler.removeCallbacks(promotionAutoScrollRunnable)
        promotionHandler.postDelayed(promotionAutoScrollRunnable, 3000)
    }

    private fun startHomeFlavorAutoScroll() {
        homeFlavorHandler.removeCallbacks(homeFlavorAutoScrollRunnable)
        homeFlavorHandler.postDelayed(homeFlavorAutoScrollRunnable, 3000)
    }

    private fun saveScrollPosition(scrollY: Int) {
        val sharedPref = requireActivity().getSharedPreferences("HomeFragmentPrefs", Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            putInt("scroll_position", scrollY)
            apply()
        }
    }

    private fun getScrollPosition(): Int {
        val sharedPref = requireActivity().getSharedPreferences("HomeFragmentPrefs", Context.MODE_PRIVATE)
        return sharedPref.getInt("scroll_position", 0)
    }

    private fun savePromotionPosition(position: Int) {
        val sharedPref = requireActivity().getSharedPreferences("HomeFragmentPrefs", Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            putInt("promotion_position", position)
            apply()
        }
    }

    private fun getPromotionPosition(): Int {
        val sharedPref = requireActivity().getSharedPreferences("HomeFragmentPrefs", Context.MODE_PRIVATE)
        return sharedPref.getInt("promotion_position", 0)
    }

    private fun saveHomeFlavorPosition(position: Int) {
        val sharedPref = requireActivity().getSharedPreferences("HomeFragmentPrefs", Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            putInt("home_flavor_position", position)
            apply()
        }
    }

    private fun getHomeFlavorPosition(): Int {
        val sharedPref = requireActivity().getSharedPreferences("HomeFragmentPrefs", Context.MODE_PRIVATE)
        return sharedPref.getInt("home_flavor_position", 0)
    }

    override fun onPause() {
        super.onPause()
        promotionHandler.removeCallbacks(promotionAutoScrollRunnable)
        homeFlavorHandler.removeCallbacks(homeFlavorAutoScrollRunnable)
    }

    override fun onResume() {
        super.onResume()
        startPromotionAutoScroll()
        startHomeFlavorAutoScroll()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        promotionHandler.removeCallbacks(promotionAutoScrollRunnable)
        homeFlavorHandler.removeCallbacks(homeFlavorAutoScrollRunnable)
        _binding = null
    }


}


