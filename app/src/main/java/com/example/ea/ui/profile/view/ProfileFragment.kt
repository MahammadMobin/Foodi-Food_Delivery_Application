package com.example.ea.ui.profile.view

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.example.ea.R
import com.example.ea.databinding.FragmentProfileBinding
import com.example.ea.ui.login.view.LoginActivity
import com.google.firebase.auth.FirebaseAuth

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private lateinit var auth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize Firebase Auth
        auth = FirebaseAuth.getInstance()

        // Display user info
        val user = auth.currentUser
        if (user != null) {
            binding.tvUserName.text = user.displayName ?: "User"
            binding.tvUserEmail.text = user.email ?: "No email"
        } else {
            binding.tvUserName.text = "Guest"
            binding.tvUserEmail.text = "Not logged in"
        }

        // Become a Super Foodi click listener
        binding.root.findViewById<View>(R.id.I).setOnClickListener {
            Toast.makeText(requireContext(), "Super Foodi subscription coming soon!", Toast.LENGTH_SHORT).show()
        }

        // Vouchers click listener
        binding.llVouchers.setOnClickListener {
            Toast.makeText(requireContext(), "Vouchers section coming soon!", Toast.LENGTH_SHORT).show()
        }

        // Addresses click listener
        binding.llAddresses.setOnClickListener {
            Toast.makeText(requireContext(), "Addresses section coming soon!", Toast.LENGTH_SHORT).show()
        }

        // Help Center click listener
        binding.llHelpCenter.setOnClickListener {
            Toast.makeText(requireContext(), "Help Center section coming soon!", Toast.LENGTH_SHORT).show()
        }

        // Contact Us click listener
        binding.llContactUs.setOnClickListener {
            Toast.makeText(requireContext(), "Contact Us section coming soon!", Toast.LENGTH_SHORT).show()
        }

        // Refund Policy click listener
        binding.llRefundPolicy.setOnClickListener {
            Toast.makeText(requireContext(), "Refund Policy section coming soon!", Toast.LENGTH_SHORT).show()
        }

        // Privacy Policy click listener
        binding.llPrivacyPolicy.setOnClickListener {
            Toast.makeText(requireContext(), "Privacy Policy section coming soon!", Toast.LENGTH_SHORT).show()
        }

        // Logout click listener with confirmation dialog
        binding.llLogout.setOnClickListener {
            showLogoutConfirmationDialog()
        }

        // Social Media click listeners
        binding.ivFacebook.setOnClickListener {
            openUrl("https://www.facebook.com")
        }

        binding.ivInstagram.setOnClickListener {
            openUrl("https://www.instagram.com")
        }

        binding.ivYouTube.setOnClickListener {
            openUrl("https://www.youtube.com")
        }
    }

    private fun showLogoutConfirmationDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle("Logout Confirmation")
            .setMessage("Are you sure you want to logout?")
            .setPositiveButton("Yes") { _, _ ->
                // User confirmed logout
                auth.signOut() // Sign out the user
                startActivity(Intent(requireContext(), LoginActivity::class.java)) // Navigate to LoginActivity
                requireActivity().finish() // Close the current activity
            }
            .setNegativeButton("No") { dialog, _ ->
                // User canceled logout
                dialog.dismiss()
            }
            .setCancelable(true)
            .show()
    }

    private fun openUrl(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}