package com.simats.smartservellm_frontend

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class ActivityHistoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val historyRecyclerView = findViewById<RecyclerView>(R.id.history_recycler_view)
        historyRecyclerView.layoutManager = LinearLayoutManager(this)

        val historyItems = listOf(
            HistoryItem(R.drawable.ic_chef_hat_orange, R.drawable.icon_purchasing_background, "Generated 3 pasta recipes", "2 hours ago"),
            HistoryItem(R.drawable.ic_pulse_green, R.drawable.icon_marketing_background, "Analyzed Avocado", "Yesterday"),
            HistoryItem(R.drawable.ic_chef_hat_orange, R.drawable.icon_purchasing_background, "Viewed Mushroom Risotto", "Yesterday")
        )

        historyRecyclerView.adapter = HistoryAdapter(historyItems)

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigationView.selectedItemId = R.id.navigation_history
        bottomNavigationView.setOnNavigationItemSelectedListener {
            when (it.itemId) {
                R.id.navigation_home -> {
                    startActivity(Intent(this, DashboardActivity::class.java))
                    true
                }
                R.id.navigation_pantry -> {
                    startActivity(Intent(this, PantryActivity::class.java))
                    true
                }
                R.id.navigation_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}