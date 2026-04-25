package com.example.wavesoffood

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class SignUpActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        val edtName: EditText = findViewById(R.id.edtName)
        val edtEmail: EditText = findViewById(R.id.edtEmail)
        val edtPassword: EditText = findViewById(R.id.edtPassword)
        val btnCreateAccount: Button = findViewById(R.id.btnCreateAccount)
        val txtAlreadyAccount: TextView = findViewById(R.id.txtAlreadyAccount)

        btnCreateAccount.setOnClickListener {
            val name = edtName.text.toString()
            val email = edtEmail.text.toString()
            val password = edtPassword.text.toString()

            if (name.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
                auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val user = auth.currentUser
                        user?.sendEmailVerification()?.addOnCompleteListener { verifyTask ->
                            if (verifyTask.isSuccessful) {
                                // Save additional user info to Realtime Database
                                val userId = user.uid
                                val userMap = mapOf("name" to name, "email" to email)
                                database.reference.child("users").child(userId).setValue(userMap)

                                Toast.makeText(this, "Verification email sent to $email. Please verify and then login.", Toast.LENGTH_LONG).show()
                                startActivity(Intent(this, MainActivity2::class.java))
                                finish()
                            }
                        }
                    } else {
                        Toast.makeText(this, "Registration Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                    }
                }
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        txtAlreadyAccount.setOnClickListener {
            startActivity(Intent(this, MainActivity2::class.java))
        }
    }
}
