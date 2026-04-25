package com.example.wavesoffood

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class MainActivity2 : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()
        val sessionManager = SessionManager(this)

        val edtEmail: EditText = findViewById(R.id.edtEmail)
        val edtPassword: EditText = findViewById(R.id.edtPassword)
        val btnLogin: Button = findViewById(R.id.btnLogin)
        val txtRegister: TextView = findViewById(R.id.txtRegister)

        btnLogin.setOnClickListener {
            val email = edtEmail.text.toString()
            val password = edtPassword.text.toString()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                auth.signInWithEmailAndPassword(email, password).addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val user = auth.currentUser
                        if (user != null && user.isEmailVerified) {
                            
                            // Check if user is Admin or Regular User
                            database.reference.child("users").child(user.uid).get().addOnSuccessListener { snapshot ->
                                val name = snapshot.child("name").value.toString()
                                val isAdmin = snapshot.child("isAdmin").getValue(Boolean::class.java) ?: false
                                
                                sessionManager.setLogin(true, email, name)
                                Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show()

                                if (isAdmin) {
                                    // Direct to Admin Dashboard if Admin
                                    val intent = Intent(this, AdminActivity::class.java)
                                    startActivity(intent)
                                } else {
                                    // Direct to Location Page if Regular User
                                    val intent = Intent(this, activity_location::class.java)
                                    startActivity(intent)
                                }
                                finish()
                            }
                        } else {
                            Toast.makeText(this, "Please verify your email first.", Toast.LENGTH_LONG).show()
                        }
                    } else {
                        Toast.makeText(this, "Login Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                    }
                }
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }

        txtRegister.setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
        }
    }
}
