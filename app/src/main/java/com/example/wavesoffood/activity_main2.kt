/*
package com.example.wavesoffood

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

// This class is a duplicate of MainActivity2 defined in MainActivity2.kt
// Commenting it out to fix the "Redeclaration" error.

class MainActivity2 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        val sessionManager = SessionManager(this)

        val edtEmail: EditText = findViewById(R.id.edtEmail)
        val edtPassword: EditText = findViewById(R.id.edtPassword)
        val btnLogin: Button = findViewById(R.id.btnLogin)
        val btnGoogle: Button = findViewById(R.id.btnGoogle)
        val btnFacebook: Button = findViewById(R.id.btnFacebook)
        val txtRegister: TextView = findViewById(R.id.txtRegister)

        btnLogin.setOnClickListener {
            val email = edtEmail.text.toString()
            val password = edtPassword.text.toString()

            // SignUpActivity માંથી રજિસ્ટર્ડ ડેટા સાથે સરખામણી
            if (email.isNotEmpty() && password.isNotEmpty() &&
                email == SignUpActivity.registeredEmail && password == SignUpActivity.registeredPassword) {
                
                // Save Session
                sessionManager.setLogin(true, email)

                Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show()
                // લોગીન પછી સીધું લોકેશન પેજ પર મોકલવું
                val intent = Intent(this, activity_location::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Invalid Email or Password", Toast.LENGTH_SHORT).show()
            }
        }

        btnGoogle.setOnClickListener {
            Toast.makeText(this, "Google Login Clicked", Toast.LENGTH_SHORT).show()
        }

        btnFacebook.setOnClickListener {
            Toast.makeText(this, "Facebook Login Clicked", Toast.LENGTH_SHORT).show()
        }

        txtRegister.setOnClickListener {
            val intent = Intent(this, SignUpActivity::class.java)
            startActivity(intent)
        }
    }
}
*/