package com.simats.smartservellm_frontend

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CookingAssistantActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cooking_assistant)

        val recipesRecyclerView = findViewById<RecyclerView>(R.id.recipes_recycler_view)
        recipesRecyclerView.layoutManager = LinearLayoutManager(this)
        recipesRecyclerView.adapter = RecipesAdapter()
    }

    inner class RecipesAdapter : RecyclerView.Adapter<RecipesAdapter.RecipeViewHolder>() {

        inner class RecipeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val tagsLayout: View = itemView.findViewById(R.id.tags_layout)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecipeViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_recipe, parent, false)
            return RecipeViewHolder(view)
        }

        override fun onBindViewHolder(holder: RecipeViewHolder, position: Int) {
            holder.tagsLayout.visibility = View.GONE
        }

        override fun getItemCount() = 2
    }
}