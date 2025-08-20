package com.example.cleanerpro.ui.privsec

import android.os.Bundle
import android.text.InputType
import android.util.Log
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.cleanerpro.databinding.ActivityAppLockBinding

/**
 * Simple PIN-based app lock. If a PIN is not set, user will be prompted to create one.
 */
class AppLockActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAppLockBinding
    private var isSettingUp = false
    private var firstPinEntry: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAppLockBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val shared = getSharedPreferences("app_lock", MODE_PRIVATE)
        val existingPin = shared.getString("pin", null)

        if (existingPin == null) {
            // Setup new PIN
            isSettingUp = true
            binding.txtAppLockPrompt.text = "Create PIN"
        } else {
            binding.txtAppLockPrompt.text = "Enter PIN"
        }

        binding.btnAppLockSubmit.setOnClickListener {
            val inputPin = binding.editPin.text.toString()
            if (inputPin.length < 4) {
                Toast.makeText(this, "PIN must be at least 4 digits", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (isSettingUp) {
                if (firstPinEntry == null) {
                    firstPinEntry = inputPin
                    binding.editPin.setText("")
                    binding.txtAppLockPrompt.text = "Confirm PIN"
                } else {
                    if (firstPinEntry == inputPin) {
                        shared.edit().putString("pin", inputPin).apply()
                        Toast.makeText(this, "PIN set successfully", Toast.LENGTH_SHORT).show()
                        finish()
                    } else {
                        Toast.makeText(this, "PINs do not match", Toast.LENGTH_SHORT).show()
                        binding.editPin.setText("")
                    }
                }
            } else {
                if (existingPin == inputPin) {
                    Toast.makeText(this, "Unlocked", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "Incorrect PIN", Toast.LENGTH_SHORT).show()
                    binding.editPin.setText("")
                }
            }
        }
    }
}