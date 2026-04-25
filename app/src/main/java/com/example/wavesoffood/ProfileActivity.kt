package com.example.wavesoffood

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class ProfileActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var database: FirebaseDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()
        val sessionManager = SessionManager(this)
        
        val txtProfileName: TextView = findViewById(R.id.txtProfileName)
        val txtProfileEmail: TextView = findViewById(R.id.txtProfileEmail)
        val btnLogout: Button = findViewById(R.id.btnLogout)
        val btnContactUs: Button = findViewById(R.id.btnContactUs)
        val btnMyOrders: Button = findViewById(R.id.btnMyOrders)
        val btnAdminDashboard: Button = findViewById(R.id.btnAdminDashboard)
        val btnBack: ImageButton = findViewById(R.id.btnBackProfile)

        // Back button functionality
        btnBack.setOnClickListener {
            finish()
        }

        // Admin Dashboard button default hide raheshe
        btnAdminDashboard.visibility = View.GONE

        // Check if user is logged in
        val currentUser = auth.currentUser
        if (currentUser == null) {
            val intent = Intent(this, MainActivity2::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
            return
        }

        // User info display
        val userEmail = sessionManager.getUserEmail() ?: currentUser.email
        val userName = sessionManager.getUserName()

        if (userEmail != null) {
            txtProfileEmail.text = userEmail
        }
        
        if (userName != null) {
            txtProfileName.text = "Welcome, $userName!"
        } else {
            database.reference.child("users").child(currentUser.uid).child("name").get().addOnSuccessListener {
                if (it.exists()) {
                    txtProfileName.text = "Welcome, ${it.value}!"
                }
            }
        }

        // Database mathi check karse ke user Admin che ke nahi
        database.reference.child("users").child(currentUser.uid).child("isAdmin")
            .get().addOnSuccessListener { snapshot ->
                val isAdmin = snapshot.getValue(Boolean::class.java) ?: false
                if (isAdmin) {
                    btnAdminDashboard.visibility = View.VISIBLE
                }
            }

        btnMyOrders.setOnClickListener {
            startActivity(Intent(this, UserOrdersActivity::class.java))
        }

        btnAdminDashboard.setOnClickListener {
            val intent = Intent(this, AdminActivity::class.java)
            startActivity(intent)
        }

        btnContactUs.setOnClickListener {
            startActivity(Intent(this, ContactActivity::class.java))
        }

        btnLogout.setOnClickListener {
            auth.signOut()
            sessionManager.logout()
            Toast.makeText(this, "Logged Out Successfully", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, MainActivity2::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // Bottom Navigation Buttons
        findViewById<ImageButton>(R.id.btnHome).setOnClickListener {
            startActivity(Intent(this, activity_promotion::class.java))
            finish()
        }
        findViewById<ImageButton>(R.id.btnCart).setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
            finish()
        }
        findViewById<ImageButton>(R.id.btnSearch).setOnClickListener {
            startActivity(Intent(this, SearchActivity::class.java))
            finish()
        }
        findViewById<ImageButton>(R.id.btnMenu).setOnClickListener {
            startActivity(Intent(this, activity_menu::class.java))
            finish()
        }
    }
}
