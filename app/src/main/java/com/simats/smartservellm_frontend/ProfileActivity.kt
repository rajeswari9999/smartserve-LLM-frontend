package com.simats.smartservellm_frontend

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val editProfile = findViewById<TextView>(R.id.edit_profile_button)
        val preferences = findViewById<TextView>(R.id.preferences_button)
        val helpSupport = findViewById<TextView>(R.id.help_support_button)
        val signOutButton = findViewById<TextView>(R.id.sign_out_button)

        editProfile.setOnClickListener {
            startActivity(Intent(this, EditProfileActivity::class.java))
        }

        preferences.setOnClickListener {
            startActivity(Intent(this, PreferencesActivity::class.java))
        }

        helpSupport.setOnClickListener {
            startActivity(Intent(this, HelpSupportActivity::class.java))
        }

        signOutButton.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigationView.selectedItemId = R.id.navigation_profile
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
                R.id.navigation_history -> {
                    startActivity(Intent(this, ActivityHistoryActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}