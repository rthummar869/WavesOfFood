package com.example.wavesoffood

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.FirebaseDatabase

class AddOfferActivity : AppCompatActivity() {

    private lateinit var database: FirebaseDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_offer)

        database = FirebaseDatabase.getInstance()

        val toolbar: Toolbar = findViewById(R.id.addOfferToolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        val edtOfferName: TextInputEditText = findViewById(R.id.edtOfferName)
        val edtOfferDesc: TextInputEditText = findViewById(R.id.edtOfferDesc)
        val edtOfferImageUrl: TextInputEditText = findViewById(R.id.edtOfferImageUrl)
        val btnSubmitOffer: Button = findViewById(R.id.btnSubmitOffer)

        btnSubmitOffer.setOnClickListener {
            val name = edtOfferName.text.toString().trim()
            val desc = edtOfferDesc.text.toString().trim()
            val imageUrl = edtOfferImageUrl.text.toString().trim()

            if (name.isNotEmpty() && desc.isNotEmpty() && imageUrl.isNotEmpty()) {
                addOfferToDatabase(name, desc, imageUrl)
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun addOfferToDatabase(name: String, desc: String, imageUrl: String) {
        val offerRef = database.reference.child("offers")
        val offerId = offerRef.push().key ?: return
        
        val offerData = mapOf(
            "id" to offerId,
            "name" to name,
            "description" to desc,
            "imageUrl" to imageUrl
        )
        
        offerRef.child(offerId).setValue(offerData)
            .addOnSuccessListener {
                Toast.makeText(this, "Festival Offer Posted Successfully", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Failed to Post Offer: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }
}
