package com.simats.smartservellm_frontend

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.simats.smartservellm_frontend.network.RetrofitClient
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val emailInput = findViewById<EditText>(R.id.email_input)
        val passwordInput = findViewById<EditText>(R.id.password_input)
        val forgotPasswordText = findViewById<TextView>(R.id.forgot_password_text)
        val signUpText = findViewById<TextView>(R.id.sign_up_text)
        val signInButton = findViewById<Button>(R.id.sign_in_button)

        forgotPasswordText.setOnClickListener {
            startActivity(Intent(this@LoginActivity, ResetPasswordActivity::class.java))
        }

        signUpText.setOnClickListener {
            startActivity(Intent(this@LoginActivity, SignupActivity::class.java))
        }

        signInButton.setOnClickListener {
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this@LoginActivity, "Please enter email and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Launch coroutine for API call
            lifecycleScope.launch {
                try {
                    val request = mapOf("email" to email, "password" to password)
                    val response = RetrofitClient.instance.login(request)

                    if (response.isSuccessful && response.body() != null) {
                        // Success
                        Toast.makeText(this@LoginActivity, "Login Successful", Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this@LoginActivity, DashboardActivity::class.java))
                        finish()
                    } else {
                        // Error parsing
                        val errorBody = response.errorBody()?.string()
                        val errorMessage = try {
                            val json = org.json.JSONObject(errorBody ?: "")
                            if (json.has("message")) json.getString("message") else json.getString("error")
                        } catch (e: Exception) {
                            "Login Failed: ${response.code()}"
                        }
                        Toast.makeText(this@LoginActivity, errorMessage, Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(this@LoginActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                    e.printStackTrace()
                }
            }
        }
    }
}