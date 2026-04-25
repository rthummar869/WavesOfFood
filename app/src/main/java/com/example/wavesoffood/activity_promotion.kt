package com.example.wavesoffood

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class activity_promotion : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_promotion)

        // Notification Button
        val btnNotification: ImageButton = findViewById(R.id.btnNotification)
        btnNotification.setOnClickListener {
            startActivity(Intent(this, NotificationActivity::class.java))
        }

        // View Cart Icon (Top Header)
        val btnViewCartIcon: ImageButton = findViewById(R.id.btnViewCartIcon)
        btnViewCartIcon.setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
        }

        // Popular Section Layouts (Clickable)
        val layoutPancake: View = findViewById(R.id.layoutPancake)
        val layoutSalad: View = findViewById(R.id.layoutSalad)
        val layoutNoodle: View = findViewById(R.id.layoutNoodle)

        // Item Click Listeners for Details Page
        layoutPancake.setOnClickListener {
            openDetails("Herbal Pancake", "$7", "https://media.istockphoto.com/id/938742222/photo/cheesy-pepperoni-pizza.jpg") 
        }

        layoutSalad.setOnClickListener {
            openDetails("Fruit Salad", "$5", "https://images.unsplash.com/photo-1528735602780-2552fd46c7af")
        }

        layoutNoodle.setOnClickListener {
            openDetails("Green Noodle", "$15", "https://images.unsplash.com/photo-1571091718767-18b5b1457add")
        }

        // Popular Section Add to Cart Buttons
        val btnAddPancake: Button = findViewById(R.id.btnAddPancake)
        val btnAddSalad: Button = findViewById(R.id.btnAddSalad)
        val btnAddNoodle: Button = findViewById(R.id.btnAddNoodle)

        btnAddPancake.setOnClickListener {
            CartManager.addItem("Herbal Pancake", "$7", R.drawable.food)
            Toast.makeText(this, "Herbal Pancake added to cart", Toast.LENGTH_SHORT).show()
        }

        btnAddSalad.setOnClickListener {
            CartManager.addItem("Fruit Salad", "$5", R.drawable.fruit)
            Toast.makeText(this, "Fruit Salad added to cart", Toast.LENGTH_SHORT).show()
        }

        btnAddNoodle.setOnClickListener {
            CartManager.addItem("Green Noodle", "$15", R.drawable.green)
            Toast.makeText(this, "Green Noodle added to cart", Toast.LENGTH_SHORT).show()
        }

        // Bottom Navigation Buttons
        val btnHome: ImageButton = findViewById(R.id.btnHome)
        val btnCart: ImageButton = findViewById(R.id.btnCart)
        val btnSearch: ImageButton = findViewById(R.id.btnSearch)
        val btnMenu: ImageButton = findViewById(R.id.btnMenu)
        val btnProfile: ImageButton = findViewById(R.id.btnProfile)

        btnCart.setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
        }

        btnSearch.setOnClickListener {
            startActivity(Intent(this, SearchActivity::class.java))
        }

        btnMenu.setOnClickListener {
            startActivity(Intent(this, activity_menu::class.java))
        }

        btnProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }

    private fun openDetails(name: String, price: String, imageUrl: String) {
        val intent = Intent(this, DetailsActivity::class.java)
        intent.putExtra("MenuItemName", name)
        intent.putExtra("MenuItemPrice", price)
        intent.putExtra("MenuItemImage", imageUrl)
        startActivity(intent)
    }
}
