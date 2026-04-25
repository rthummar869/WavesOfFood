package com.example.wavesoffood

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class AdminMessagesActivity : AppCompatActivity() {

    private lateinit var database: FirebaseDatabase
    private lateinit var messageAdapter: ContactMessageAdapter
    private val messagesList = mutableListOf<Map<String, String>>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_messages)

        database = FirebaseDatabase.getInstance()

        val toolbar: Toolbar = findViewById(R.id.messagesToolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        val recyclerView: RecyclerView = findViewById(R.id.rvAdminMessages)
        messageAdapter = ContactMessageAdapter(messagesList)
        recyclerView.adapter = messageAdapter

        fetchUserMessages()
    }

    private fun fetchUserMessages() {
        val messagesRef = database.reference.child("ContactMessages")
        messagesRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                messagesList.clear()
                for (messageSnapshot in snapshot.children) {
                    val messageData = messageSnapshot.value as? Map<String, String>
                    if (messageData != null) {
                        messagesList.add(messageData)
                    }
                }
                messageAdapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@AdminMessagesActivity, "Error fetching messages", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
