package com.example.classroutine

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val emailLayout = findViewById<TextInputLayout>(R.id.emailLayout)
        val passwordLayout = findViewById<TextInputLayout>(R.id.passwordLayout)
        val confirmLayout = findViewById<TextInputLayout>(R.id.confirmLayout)
        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val etConfirm = findViewById<TextInputEditText>(R.id.etConfirm)
        val btnContinue = findViewById<Button>(R.id.btnContinue)
        val btnBack = findViewById<Button>(R.id.btnBack)

        btnBack.setOnClickListener { finish() }

        btnContinue.setOnClickListener {
            emailLayout.error = null
            passwordLayout.error = null
            confirmLayout.error = null

            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()
            val confirm = etConfirm.text.toString()

            if (!email.contains("@") || !email.contains(".")) {
                emailLayout.error = "সঠিক email দিন"
                return@setOnClickListener
            }
            if (password.length < 6) {
                passwordLayout.error = "Password কমপক্ষে ৬ অক্ষরের হতে হবে"
                return@setOnClickListener
            }
            if (password != confirm) {
                confirmLayout.error = "দুইটা password মিলছে না"
                return@setOnClickListener
            }

            Toast.makeText(this, "ঠিক আছে! Email verification পরের ধাপে যোগ হবে।", Toast.LENGTH_LONG).show()
        }
    }
}
