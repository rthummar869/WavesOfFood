package com.example.wavesoffood

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.bumptech.glide.Glide

class DetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        val toolbar: Toolbar = findViewById(R.id.detailsToolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        val foodName = intent.getStringExtra("MenuItemName")
        val foodPrice = intent.getStringExtra("MenuItemPrice")
        val foodImage = intent.getStringExtra("MenuItemImage")

        val nameTextView: TextView = findViewById(R.id.detailName)
        val priceTextView: TextView = findViewById(R.id.detailPrice)
        val imageView: ImageView = findViewById(R.id.detailImage)
        val btnAddToCart: Button = findViewById(R.id.btnAddToCartDetail)

        nameTextView.text = foodName
        priceTextView.text = foodPrice

        // Improved Image Loading logic for Details page
        if (foodImage != null && foodImage.isNotEmpty()) {
            Glide.with(this)
                .load(foodImage)
                .placeholder(R.drawable.logo)
                .error(R.drawable.logo)
                .into(imageView)
        } else {
            // If it's a local resource, it might be passed differently or we can use a default
            imageView.setImageResource(R.drawable.logo)
        }

        btnAddToCart.setOnClickListener {
            if (foodName != null && foodPrice != null) {
                // Pass both parameters to CartManager
                CartManager.addItem(foodName, foodPrice, 0, foodImage)
                Toast.makeText(this, "$foodName added to cart", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
