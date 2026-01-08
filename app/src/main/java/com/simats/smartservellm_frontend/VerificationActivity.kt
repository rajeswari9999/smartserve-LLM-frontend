package com.simats.smartservellm_frontend

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class VerificationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verification)

        val verifyAccountButton = findViewById<Button>(R.id.verify_account_button)

        verifyAccountButton.setOnClickListener {
            startActivity(Intent(this, CheckEmailActivity::class.java))
        }
    }
}