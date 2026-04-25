/*
package com.example.wavesoffood

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class SignUpActivity : AppCompatActivity() {

    companion object {
        var registeredEmail: String? = null
        var registeredPassword: String? = null
        // Multiple users support (for mockup)
        val registeredUsers = mutableMapOf<String, String>()
        val userNames = mutableMapOf<String, String>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)

        val edtName: EditText = findViewById(R.id.edtName)
        val edtEmail: EditText = findViewById(R.id.edtEmail)
        val edtPassword: EditText = findViewById(R.id.edtPassword)
        val btnCreateAccount: Button = findViewById(R.id.btnCreateAccount)
        val btnGoogle: Button = findViewById(R.id.btnGoogle)
        val btnFacebook: Button = findViewById(R.id.btnFacebook)
        val txtAlreadyAccount: TextView = findViewById(R.id.txtAlreadyAccount)

        btnCreateAccount.setOnClickListener {
            val name = edtName.text.toString()
            val email = edtEmail.text.toString()
            val password = edtPassword.text.toString()

            if (name.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
                
                // Check if email already registered
                if (registeredUsers.containsKey(email)) {
                    Toast.makeText(this, "Email already registered! Please Login", Toast.LENGTH_SHORT).show()
                } else {
                    // Register user
                    registeredUsers[email] = password
                    userNames[email] = name
                    
                    registeredEmail = email
                    registeredPassword = password
                    
                    Toast.makeText(this, "Registered Successfully!", Toast.LENGTH_SHORT).show()

                    // Redirect to Login Page
                    val intent = Intent(this, MainActivity2::class.java)
                    startActivity(intent)
                    finish()
                }
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        btnGoogle.setOnClickListener {
            Toast.makeText(this, "Google Sign Up Clicked", Toast.LENGTH_SHORT).show()
        }

        btnFacebook.setOnClickListener {
            Toast.makeText(this, "Facebook Sign Up Clicked", Toast.LENGTH_SHORT).show()
        }

        txtAlreadyAccount.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)
        }
    }
}
*/