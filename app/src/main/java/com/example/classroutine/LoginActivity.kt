package com.example.classroutine

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val emailLayout = findViewById<TextInputLayout>(R.id.emailLayout)
        val passwordLayout = findViewById<TextInputLayout>(R.id.passwordLayout)
        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val btnContinue = findViewById<Button>(R.id.btnContinue)
        val btnBack = findViewById<Button>(R.id.btnBack)

        btnBack.setOnClickListener { finish() }

        btnContinue.setOnClickListener {
            emailLayout.error = null
            passwordLayout.error = null

            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            if (!email.contains("@") || !email.contains(".")) {
                emailLayout.error = "সঠিক email দিন"
                return@setOnClickListener
            }
            if (password.isEmpty()) {
                passwordLayout.error = "Password দিন"
                return@setOnClickListener
            }

            Toast.makeText(this, "ঠিক আছে! আসল লগইন পরের ধাপে যোগ হবে।", Toast.LENGTH_LONG).show()
        }
    }
}
