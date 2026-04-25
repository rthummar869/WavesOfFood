package com.example.wavesoffood

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class NotificationActivity : AppCompatActivity() {

    private lateinit var database: FirebaseDatabase
    private lateinit var auth: FirebaseAuth
    private lateinit var notificationRecyclerView: RecyclerView
    private lateinit var adapter: NotificationAdapter
    private val notificationList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notification)

        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance()

        val btnBack: ImageButton = findViewById(R.id.btnBackNotification)
        notificationRecyclerView = findViewById(R.id.notificationRecyclerView)
        val txtNoNotification: TextView = findViewById(R.id.txtNoNotification)

        btnBack.setOnClickListener {
            finish()
        }

        adapter = NotificationAdapter(notificationList)
        notificationRecyclerView.adapter = adapter

        fetchNotifications(txtNoNotification)
    }

    private fun fetchNotifications(txtNoNotification: TextView) {
        val userId = auth.currentUser?.uid ?: return
        val notificationRef = database.reference.child("notifications").child(userId)

        notificationRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                notificationList.clear()
                for (notifSnapshot in snapshot.children) {
                    val message = notifSnapshot.getValue(String::class.java)
                    if (message != null) {
                        notificationList.add(0, message) // Newest first
                    }
                }
                
                if (notificationList.isEmpty()) {
                    txtNoNotification.visibility = View.VISIBLE
                    notificationRecyclerView.visibility = View.GONE
                } else {
                    txtNoNotification.visibility = View.GONE
                    notificationRecyclerView.visibility = View.VISIBLE
                }
                
                adapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@NotificationActivity, "Error loading notifications", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
