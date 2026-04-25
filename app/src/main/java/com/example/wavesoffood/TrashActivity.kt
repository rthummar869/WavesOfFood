package com.example.wavesoffood

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class TrashActivity : AppCompatActivity() {

    private lateinit var database: FirebaseDatabase
    private lateinit var orderAdapter: OrderAdapter
    private val trashList = mutableListOf<Map<String, Any>>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_trash)

        database = FirebaseDatabase.getInstance()

        val toolbar: Toolbar = findViewById(R.id.trashToolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        val recyclerView: RecyclerView = findViewById(R.id.rvTrashOrders)
        // isAdmin = false because we don't want Approve/Reject buttons in Trash
        orderAdapter = OrderAdapter(trashList, isAdmin = false)
        recyclerView.adapter = orderAdapter

        fetchTrashOrders()
    }

    private fun fetchTrashOrders() {
        val trashRef = database.reference.child("trash")
        trashRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                trashList.clear()
                for (orderSnapshot in snapshot.children) {
                    val orderData = orderSnapshot.value as? Map<String, Any>
                    if (orderData != null) {
                        trashList.add(orderData)
                    }
                }
                trashList.sortByDescending { it["timestamp"] as? Long ?: 0L }
                orderAdapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@TrashActivity, "Error loading trash", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
