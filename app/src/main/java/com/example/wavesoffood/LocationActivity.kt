package com.example.wavesoffood

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class LocationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_location)

        val spinnerLocation: Spinner = findViewById(R.id.spinnerLocation)
        val btnContinue: Button = findViewById(R.id.btnContinue)

        // Locations list
        val locations = arrayOf("Rajkot", "Ahmedabad", "Surat", "Mumbai", "Delhi", "Jaipur")

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, locations)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerLocation.adapter = adapter

        btnContinue.setOnClickListener {
            val selectedLocation = spinnerLocation.selectedItem.toString()
            
            // Google Maps માં લોકેશન બતાવવા માટે Intent
            val gmmIntentUri = Uri.parse("geo:0,0?q=$selectedLocation")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")
            
            // નકશો ખોલવા પ્રયત્ન કરો
            try {
                startActivity(mapIntent)
            } catch (e: Exception) {
                Toast.makeText(this, "Maps app not found", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
