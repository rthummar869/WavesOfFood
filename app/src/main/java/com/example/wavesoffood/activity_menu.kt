package com.example.wavesoffood

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class activity_menu : AppCompatActivity() {

    private lateinit var menuAdapter: MenuAdapter
    private val menuList = mutableListOf<MenuItem>()
    private lateinit var database: FirebaseDatabase
    private lateinit var btnViewCart: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        database = FirebaseDatabase.getInstance()
        val menuRecyclerView: RecyclerView = findViewById(R.id.menuRecyclerView)
        btnViewCart = findViewById(R.id.btnViewCart)
        val btnViewCartIcon: ImageButton = findViewById(R.id.btnViewCartIcon)

        // Setup RecyclerView with empty list initially
        menuAdapter = MenuAdapter(menuList) { menuItem ->
            CartManager.addItem(menuItem.name, menuItem.price, menuItem.image, menuItem.imageUrl)
            Toast.makeText(this, "${menuItem.name} added to cart", Toast.LENGTH_SHORT).show()
            
            // Show "View Cart" button when item is added
            btnViewCart.visibility = View.VISIBLE
        }
        menuRecyclerView.adapter = menuAdapter

        // Fetch Menu from Firebase
        fetchMenuData()

        // View Cart Button Click
        btnViewCart.setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
        }

        // View Cart Icon Click (Top Header)
        btnViewCartIcon.setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
        }

        // Check if cart already has items to show button
        if (CartManager.cartItems.isNotEmpty()) {
            btnViewCart.visibility = View.VISIBLE
        }

        // Bottom Navigation Buttons
        val btnHome: ImageButton = findViewById(R.id.btnHome)
        val btnCart: ImageButton = findViewById(R.id.btnCart)
        val btnSearch: ImageButton = findViewById(R.id.btnSearch)
        val btnMenu: ImageButton = findViewById(R.id.btnMenu)
        val btnProfile: ImageButton = findViewById(R.id.btnProfile)
        val btnNotification: ImageButton = findViewById(R.id.btnNotification)

        btnNotification.setOnClickListener {
            startActivity(Intent(this, NotificationActivity::class.java))
        }

        btnHome.setOnClickListener {
            startActivity(Intent(this, activity_promotion::class.java))
            finish()
        }

        btnCart.setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
            finish()
        }

        btnSearch.setOnClickListener {
            startActivity(Intent(this, SearchActivity::class.java))
            finish()
        }

        btnProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }
    }

    private fun fetchMenuData() {
        val menuRef = database.reference.child("menu")
        menuRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                menuList.clear()
                for (foodSnapshot in snapshot.children) {
                    val menuItem = foodSnapshot.getValue(MenuItem::class.java)
                    menuItem?.let { menuList.add(it) }
                }
                menuAdapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@activity_menu, "Failed to load menu", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
