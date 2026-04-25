package com.example.wavesoffood

import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.FirebaseDatabase

class ContactActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact)

        val btnBack: ImageButton = findViewById(R.id.btnBackContact)
        val edtName: TextInputEditText = findViewById(R.id.edtContactName)
        val edtEmail: TextInputEditText = findViewById(R.id.edtContactEmail)
        val edtSubject: TextInputEditText = findViewById(R.id.edtContactSubject)
        val edtMessage: TextInputEditText = findViewById(R.id.edtContactMessage)
        val btnSubmit: Button = findViewById(R.id.btnSubmitContact)

        btnBack.setOnClickListener {
            finish()
        }

        btnSubmit.setOnClickListener {
            val name = edtName.text.toString().trim()
            val email = edtEmail.text.toString().trim()
            val subject = edtSubject.text.toString().trim()
            val message = edtMessage.text.toString().trim()

            if (name.isEmpty() || email.isEmpty() || subject.isEmpty() || message.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Save to Firebase
            val database = FirebaseDatabase.getInstance().getReference("ContactMessages")
            val messageId = database.push().key

            val contactData = HashMap<String, String>()
            contactData["name"] = name
            contactData["email"] = email
            contactData["subject"] = subject
            contactData["message"] = message

            if (messageId != null) {
                database.child(messageId).setValue(contactData)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Message sent successfully!", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, "Failed to send message", Toast.LENGTH_SHORT).show()
                    }
            }
        }
    }
}
