package com.example.mybudgetbuddy

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.mybudgetbuddy.databinding.ActivityMainBinding
import com.example.mybudgetbuddy.utils.FirebaseManager
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val currentUser = FirebaseManager.getCurrentUser()
        if (currentUser == null) {
            navigateToLogin()
            return
        }

        binding.tvWelcome.text = "Welcome, ${currentUser.email}"
        loadUserData(currentUser.uid)

        setupClickListeners(currentUser.uid)
    }

    private fun loadUserData(userId: String) {
        lifecycleScope.launch {
            val result = FirebaseManager.getUserData(userId)
            result.onSuccess { user ->
                binding.tvBudget.text = "Budget: $${user.budget}"
                binding.tvExpenses.text = "Total Expenses: $${user.totalExpenses}"
                binding.tvRemaining.text = "Remaining: $${user.budget - user.totalExpenses}"
            }.onFailure {
                Toast.makeText(this@MainActivity, "Failed to load user data", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupClickListeners(userId: String) {
        binding.btnLogout.setOnClickListener {
            FirebaseManager.logoutUser()
            navigateToLogin()
        }

        binding.btnAddExpense.setOnClickListener {
            // Add your expense logic here
            Toast.makeText(this, "Add Expense feature coming soon!", Toast.LENGTH_SHORT).show()
        }

        binding.btnSetBudget.setOnClickListener {
            // Add budget setting logic
            Toast.makeText(this, "Set Budget feature coming soon!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun navigateToLogin() {
        val intent = android.content.Intent(this, LoginActivity::class.java)
        intent.flags = android.content.Intent.FLAG_ACTIVITY_NEW_TASK or android.content.Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}