package com.simats.smartservellm_frontend

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ResetPasswordActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reset_password)

        val sendInstructionsButton = findViewById<Button>(R.id.send_instructions_button)

        sendInstructionsButton.setOnClickListener {
            startActivity(Intent(this, VerificationActivity::class.java))
        }
    }
}