package com.simats.smartservellm_frontend

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nextButton = findViewById<Button>(R.id.next_button)
        val skipButton = findViewById<TextView>(R.id.skip_button)

        nextButton.setOnClickListener {
            startActivity(Intent(this, Onboarding2Activity::class.java))
        }

        skipButton.setOnClickListener {
            startActivity(Intent(this, Onboarding2Activity::class.java))
        }
    }
}