package com.example.wavesoffood

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class AdminProfileActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_profile)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        val backButton: ImageButton = findViewById(R.id.adminProfileBack)
        backButton.setOnClickListener { finish() }

        val txtName: TextView = findViewById(R.id.txtAdminName)
        val txtEmail: TextView = findViewById(R.id.txtAdminEmail)
        val txtPhone: TextView = findViewById(R.id.txtAdminPhone)
        val btnLogout: Button = findViewById(R.id.btnAdminLogout)

        val currentUser = auth.currentUser
        if (currentUser != null) {
            val userId = currentUser.uid
            
            // Fetching all data from Firebase for the logged-in admin
            database.reference.child("users").child(userId).get()
                .addOnSuccessListener { snapshot ->
                    if (snapshot.exists()) {
                        val name = snapshot.child("name").value.toString()
                        val email = snapshot.child("email").value.toString()
                        val phone = snapshot.child("phone").value?.toString() ?: "Not Available"

                        txtName.text = name
                        txtEmail.text = email
                        txtPhone.text = "Phone: $phone"
                    }
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Failed to load profile", Toast.LENGTH_SHORT).show()
                }
        }

        btnLogout.setOnClickListener {
            auth.signOut()
            SessionManager(this).logout()
            Toast.makeText(this, "Logged out from Admin", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, MainActivity2::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
