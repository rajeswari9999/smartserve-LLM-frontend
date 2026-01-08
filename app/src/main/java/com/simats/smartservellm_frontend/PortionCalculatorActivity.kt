package com.simats.smartservellm_frontend

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PortionCalculatorActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_portion_calculator)

        val originalServingsInput = findViewById<EditText>(R.id.original_servings_input)
        val desiredServingsInput = findViewById<EditText>(R.id.desired_servings_input)
        val scalingFactorValue = findViewById<TextView>(R.id.scaling_factor_value)
        val calculateAmountsButton = findViewById<Button>(R.id.calculate_amounts_button)

        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                calculateScalingFactor(originalServingsInput, desiredServingsInput, scalingFactorValue)
            }

            override fun afterTextChanged(s: Editable?) {}
        }

        originalServingsInput.addTextChangedListener(textWatcher)
        desiredServingsInput.addTextChangedListener(textWatcher)

        // Initial calculation
        calculateScalingFactor(originalServingsInput, desiredServingsInput, scalingFactorValue)

        calculateAmountsButton.setOnClickListener {
            startActivity(Intent(this, AdjustedAmountsActivity::class.java))
        }
    }

    private fun calculateScalingFactor(
        originalServingsInput: EditText,
        desiredServingsInput: EditText,
        scalingFactorValue: TextView
    ) {
        val originalServings = originalServingsInput.text.toString().toDoubleOrNull() ?: 1.0
        val desiredServings = desiredServingsInput.text.toString().toDoubleOrNull() ?: 1.0

        if (originalServings > 0) {
            val scalingFactor = desiredServings / originalServings
            scalingFactorValue.text = String.format("%.2f x", scalingFactor)
        } else {
            scalingFactorValue.text = "N/A"
        }
    }
}