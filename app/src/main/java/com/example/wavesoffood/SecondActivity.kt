package com.example.wavesoffood

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView

class SecondActivity : AppCompatActivity() {

    private lateinit var cartAdapter: CartAdapter
    private lateinit var txtTotalAmount: TextView
    private lateinit var txtEmptyCart: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        // Initialize Views
        txtTotalAmount = findViewById(R.id.txtTotalAmount)
        txtEmptyCart = findViewById(R.id.txtEmptyCart)
        val cartRecyclerView: RecyclerView = findViewById(R.id.cartRecyclerView)
        val btnProceed: Button = findViewById(R.id.btnProceed)

        // Setup Professional RecyclerView Adapter
        cartAdapter = CartAdapter(CartManager.cartItems) {
            updateUI() 
        }
        cartRecyclerView.adapter = cartAdapter

        // Initial UI update
        updateUI()

        // Proceed to Checkout logic
        btnProceed.setOnClickListener {
            if (CartManager.cartItems.isNotEmpty()) {
                val intent = Intent(this, CheckoutActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Your cart is empty", Toast.LENGTH_SHORT).show()
            }
        }

        // Bottom Navigation Actions
        val btnHome: ImageButton = findViewById(R.id.btnHome)
        val btnCart: ImageButton = findViewById(R.id.btnCart)
        val btnSearch: ImageButton = findViewById(R.id.btnSearch)
        val btnMenu: ImageButton = findViewById(R.id.btnMenu)
        val btnProfile: ImageButton = findViewById(R.id.btnProfile)

        btnHome.setOnClickListener {
            startActivity(Intent(this, activity_promotion::class.java))
            finish()
        }

        btnCart.setOnClickListener {
            // Already on Cart
        }

        btnSearch.setOnClickListener {
            startActivity(Intent(this, SearchActivity::class.java))
            finish()
        }

        btnMenu.setOnClickListener {
            startActivity(Intent(this, activity_menu::class.java))
            finish()
        }

        btnProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }
    }

    private fun updateUI() {
        if (CartManager.cartItems.isEmpty()) {
            txtEmptyCart.visibility = View.VISIBLE
        } else {
            txtEmptyCart.visibility = View.GONE
        }
        txtTotalAmount.text = "$${CartManager.getTotal()}"
    }
}
