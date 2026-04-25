package com.example.wavesoffood

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.FirebaseDatabase

class AddItemActivity : AppCompatActivity() {

    private lateinit var database: FirebaseDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_item)

        database = FirebaseDatabase.getInstance()

        val toolbar: Toolbar = findViewById(R.id.addItemToolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        val edtName: TextInputEditText = findViewById(R.id.addItemName)
        val edtPrice: TextInputEditText = findViewById(R.id.addItemPrice)
        val edtImageUrl: TextInputEditText = findViewById(R.id.addItemImageUrl)
        val btnSubmit: Button = findViewById(R.id.btnSubmitItem)

        btnSubmit.setOnClickListener {
            val name = edtName.text.toString().trim()
            val price = edtPrice.text.toString().trim()
            val imageUrl = edtImageUrl.text.toString().trim()

            if (name.isNotEmpty() && price.isNotEmpty() && imageUrl.isNotEmpty()) {
                addItemToDatabase(name, price, imageUrl)
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun addItemToDatabase(name: String, price: String, imageUrl: String) {
        val menuRef = database.reference.child("menu")
        val productId = menuRef.push().key ?: return
        
        // Corrected mapping: Use "imageUrl" instead of "image" to match MenuItem class
        val productData = mapOf(
            "id" to productId,
            "name" to name,
            "price" to "$$price",
            "imageUrl" to imageUrl
        )
        
        menuRef.child(productId).setValue(productData)
            .addOnSuccessListener {
                Toast.makeText(this, "Item Added Successfully", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Failed to Add Item: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }
}
