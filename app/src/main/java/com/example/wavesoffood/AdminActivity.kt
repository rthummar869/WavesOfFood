package com.example.wavesoffood

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView
import com.google.firebase.auth.FirebaseAuth

class AdminActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin)

        auth = FirebaseAuth.getInstance()
        val sessionManager = SessionManager(this)

        val cardAddProduct: MaterialCardView = findViewById(R.id.cardAddProduct)
        val cardManageMenu: MaterialCardView = findViewById(R.id.cardManageMenu)
        val cardOrders: MaterialCardView = findViewById(R.id.cardOrders)
        val cardMessages: MaterialCardView = findViewById(R.id.cardMessages)
        val cardTrash: MaterialCardView = findViewById(R.id.cardTrash)
        val cardOffers: MaterialCardView = findViewById(R.id.cardOffers)
        val btnLogout: ImageView = findViewById(R.id.btnAdminLogout)

        cardAddProduct.setOnClickListener {
            startActivity(Intent(this, AddItemActivity::class.java))
        }

        cardManageMenu.setOnClickListener {
            startActivity(Intent(this, ManageMenuActivity::class.java))
        }

        cardOrders.setOnClickListener {
            startActivity(Intent(this, AdminOrdersActivity::class.java))
        }

        cardOffers.setOnClickListener {
            startActivity(Intent(this, AddOfferActivity::class.java))
        }

        cardMessages.setOnClickListener {
            startActivity(Intent(this, AdminMessagesActivity::class.java))
        }
        
        cardTrash.setOnClickListener {
            startActivity(Intent(this, TrashActivity::class.java))
        }

        // Logout functionality for Admin
        btnLogout.setOnClickListener {
            auth.signOut()
            sessionManager.logout()
            Toast.makeText(this, "Admin Logged Out", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, MainActivity2::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        findViewById<androidx.appcompat.widget.Toolbar>(R.id.adminToolbar).setNavigationOnClickListener {
            finish()
        }
    }
}
