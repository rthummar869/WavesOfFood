package com.example.wavesoffood

import android.content.Intent
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class activity_location : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_location)

        val spinnerLocation: Spinner = findViewById(R.id.spinnerLocation)
        val webViewMap: WebView = findViewById(R.id.webViewMap)
        val btnContinue: Button = findViewById(R.id.btnContinue)

        // WebView Settings
        webViewMap.settings.javaScriptEnabled = true
        webViewMap.webViewClient = WebViewClient()

        val locations = arrayOf("Rajkot", "Ahmedabad", "Surat", "Mumbai", "Delhi", "Jaipur")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, locations)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerLocation.adapter = adapter

        // જ્યારે સ્પિનર માં લોકેશન બદલાય ત્યારે મેપ અપડેટ થશે
        spinnerLocation.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: android.view.View?, position: Int, id: Long) {
                val selectedLocation = locations[position]
                val mapUrl = "https://www.google.com/maps/search/?api=1&query=$selectedLocation"
                webViewMap.loadUrl(mapUrl)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        btnContinue.setOnClickListener {
            Toast.makeText(this, "Location Set Successfully", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, activity_promotion::class.java)
            startActivity(intent)
            finish()
        }
    }
}
