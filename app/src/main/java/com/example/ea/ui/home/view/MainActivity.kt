package com.example.ea.ui.home.view

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.ea.R
import com.example.ea.ui.offer.view.OfferFragment
import com.example.ea.ui.order.view.OrderFragment
import com.example.ea.ui.profile.view.ProfileFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var homeFragment: HomeFragment
    private lateinit var OfferFragment: OfferFragment
    private lateinit var orderFragment: OrderFragment
    private lateinit var profileFragment: ProfileFragment
    private var currentRestaurantId: Int = -1 // Track the current restaurant ID

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Initialize fragments
        homeFragment = HomeFragment()
        OfferFragment = OfferFragment()
        orderFragment = OrderFragment()
        profileFragment = ProfileFragment()

        // BottomNavigationView সেটআপ
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigationView)

        // ডিফল্ট ফ্র্যাগমেন্ট লোড
        if (savedInstanceState == null) {
            loadFragment(homeFragment)
            bottomNavigationView.selectedItemId = R.id.nav_home
        }

        // BottomNavigationView আইটেম সিলেকশন হ্যান্ডল
        bottomNavigationView.setOnItemSelectedListener { item ->
            clearBackStack() // Clear back stack to avoid fragment overlap

            when (item.itemId) {
                R.id.nav_home -> {
                    loadFragment(homeFragment)
                    true
                }
                R.id.nav_search -> {
                    loadFragment(OfferFragment)
                    true
                }
                R.id.nav_cart -> {
                    val bundle = Bundle().apply {
                        putInt("restaurant_id", currentRestaurantId)
                    }
                    orderFragment = OrderFragment() // Create a new instance
                    orderFragment.arguments = bundle
                    loadFragment(orderFragment)
                    true
                }
                R.id.nav_profile -> {
                    loadFragment(profileFragment)
                    true
                }
                else -> false
            }
        }

        // Edge-to-edge সেটআপ
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                val currentFragment = supportFragmentManager.findFragmentById(R.id.fragmentContainer)
                if (currentFragment !is HomeFragment) {
                    loadFragment(homeFragment)
                    findViewById<BottomNavigationView>(R.id.bottomNavigationView).selectedItemId = R.id.nav_home
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }

    fun setCurrentRestaurantId(restaurantId: Int) {
        currentRestaurantId = restaurantId
    }

    // Public method to load OrderFragment with restaurantId and name
    fun loadOrderFragment(restaurantId: Int, restaurantName: String) {
        val bundle = Bundle().apply {
            putInt("restaurant_id", restaurantId)
            putString("restaurant_name", restaurantName)
        }
        orderFragment = OrderFragment() // Create a new instance
        orderFragment.arguments = bundle
        clearBackStack() // Clear back stack to avoid fragment overlap
        loadFragment(orderFragment)
        findViewById<BottomNavigationView>(R.id.bottomNavigationView).selectedItemId = R.id.nav_cart
    }

    private fun loadFragment(fragment: Fragment) {
        val transaction = supportFragmentManager.beginTransaction()
        // Replace the current fragment with the new one
        transaction.replace(R.id.fragmentContainer, fragment, fragment.javaClass.simpleName)
        transaction.commit()
    }

    private fun clearBackStack() {
        val fragmentManager = supportFragmentManager
        for (i in 0 until fragmentManager.backStackEntryCount) {
            fragmentManager.popBackStack()
        }
    }
}
