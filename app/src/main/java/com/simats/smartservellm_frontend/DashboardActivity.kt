package com.simats.smartservellm_frontend

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.bottomnavigation.BottomNavigationView

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val costCalculatorCard = findViewById<CardView>(R.id.cost_calculator_card)
        val recipeStandardizerCard = findViewById<CardView>(R.id.recipe_standardizer_card)
        val marketingCaptionCard = findViewById<CardView>(R.id.marketing_caption_card)
        val purchasingListCard = findViewById<CardView>(R.id.purchasing_list_card)

        costCalculatorCard.setOnClickListener {
            startActivity(Intent(this, PortionCalculatorActivity::class.java))
        }

        recipeStandardizerCard.setOnClickListener {
            startActivity(Intent(this, RecipeGeneratorActivity::class.java))
        }

        marketingCaptionCard.setOnClickListener {
            startActivity(Intent(this, CookingAssistantActivity::class.java))
        }

        // TODO: Add navigation for purchasingListCard

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigationView.setOnNavigationItemSelectedListener {
            when (it.itemId) {
                R.id.navigation_pantry -> {
                    startActivity(Intent(this, PantryActivity::class.java))
                    true
                }
                R.id.navigation_history -> {
                    startActivity(Intent(this, ActivityHistoryActivity::class.java))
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