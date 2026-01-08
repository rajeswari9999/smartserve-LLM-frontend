package com.simats.smartservellm_frontend

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class RecipeGeneratorActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recipe_generator)

        val generateRecipesButton = findViewById<Button>(R.id.generate_recipes_button)

        generateRecipesButton.setOnClickListener {
            startActivity(Intent(this, SuggestedRecipesActivity::class.java))
        }
    }
}