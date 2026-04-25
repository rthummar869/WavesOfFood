package com.example.wavesoffood

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnNext: Button = findViewById(R.id.btnNext)
        btnNext.setOnClickListener {
            // Register page પર જવા માટે Intent બદલ્યું
            val intent = Intent(this, SignUpActivity::class.java)
            startActivity(intent)
        }
    }
}
